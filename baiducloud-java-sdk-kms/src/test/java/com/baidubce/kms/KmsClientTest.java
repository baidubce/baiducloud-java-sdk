package com.baidubce.kms;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.BceServiceException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.http.DefaultRetryPolicy;
import com.baidubce.kms.models.*;
import com.baidubce.util.JsonUtils;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Collections;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

/** Exercises the public SDK and its HTTP handlers using only loopback and synthetic values. */
public class KmsClientTest {
    private static final String KEY = "{\"keyId\":\"k\"}";
    private static final String META = "{\"keyMetadata\":{\"keyId\":\"k\",\"keyState\":\"enabled\"}}";
    private static final String SECRET = "{\"SecretId\":\"s\"}";
    private static final String SAVED = "{\"Success\":true,\"SecretId\":\"s\"}";
    private static final ObjectMapper JSON = new ObjectMapper();

    private HttpServer server;
    private KmsClient client;
    private volatile int status = 200;
    private volatile String reply = "";
    private volatile String method;
    private volatile String uri;
    private volatile String contentType;
    private volatile boolean signed;
    private volatile JsonNode body;

    @Before
    public void setUp() throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", this::handle);
        server.start();
        BceClientConfiguration config = new BceClientConfiguration();
        config.setEndpoint("http://127.0.0.1:" + server.getAddress().getPort());
        config.setCredentials(new DefaultBceCredentials("fixture", "synthetic"));
        config.setRetryPolicy(new DefaultRetryPolicy(0, 0));
        config.setSocketTimeoutInMillis(5000);
        client = new KmsClient(config);
    }

    private void handle(HttpExchange exchange) throws IOException {
        try {
            method = exchange.getRequestMethod();
            uri = exchange.getRequestURI().toString();
            contentType = exchange.getRequestHeaders().getFirst("Content-Type");
            String auth = exchange.getRequestHeaders().getFirst("Authorization");
            signed = auth != null && auth.startsWith("bce-auth-v1/fixture/");
            body = JSON.readTree(exchange.getRequestBody());
            byte[] bytes = reply.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.getResponseHeaders().set("x-bce-request-id", "header-id");
            exchange.sendResponseHeaders(status, bytes.length == 0 ? -1 : bytes.length);
            if (bytes.length > 0) {
                exchange.getResponseBody().write(bytes);
            }
        } finally {
            exchange.close();
        }
    }

    @After
    public void tearDown() {
        if (client != null) {
            client.shutdown();
        }
        if (server != null) {
            server.stop(0);
        }
    }

    private void assertPost(String expectedUri, String expectedBody) {
        assertEquals("POST", method);
        assertEquals(expectedUri, uri);
        assertTrue(signed);
        assertTrue(contentType.startsWith("application/json"));
        assertEquals(JsonUtils.jsonNodeOf(expectedBody), body);
    }

    @Test
    public void createKey() {
        reply = META;
        CreateKeyResponse response = client.createKey(new CreateKeyRequest().setKeySpec("AES_256")
                .setOrigin("BAIDU_KMS").setProtectedBy("HSM").setKeyUsage("ENCRYPT_DECRYPT"));
        assertPost("/?action=CreateKey", "{\"keySpec\":\"AES_256\",\"origin\":\"BAIDU_KMS\","
                + "\"protectedBy\":\"HSM\",\"keyUsage\":\"ENCRYPT_DECRYPT\"}");
        assertEquals("k", response.getKeyMetadata().getKeyId());
    }

    @Test
    public void describeKey() {
        reply = "{\"keyMetadata\":{\"keyId\":\"k\",\"keyState\":\"pendingDeletion\","
                + "\"deletionDate\":\"tomorrow\",\"rotateCycle\":30},\"newField\":false}";
        KeyMetadata key = client.describeKey(new DescribeKeyRequest().setKeyId("k")).getKeyMetadata();
        assertPost("/?action=DescribeKey", KEY);
        assertEquals("pendingDeletion", key.getKeyState());
        assertEquals("tomorrow", key.getDeletionDate());
        assertEquals(Integer.valueOf(30), key.getRotateCycle());
    }

    @Test
    public void disableKey() {
        client.disableKey(new DisableKeyRequest().setKeyId("k"));
        assertPost("/?action=DisableKey", KEY);
    }

    @Test
    public void enableKey() {
        client.enableKey(new EnableKeyRequest().setKeyId("k"));
        assertPost("/?action=EnableKey", KEY);
    }

    @Test
    public void enableRotation() {
        reply = "{\"success\":1}";
        EnableRotationResponse response = client.enableRotation(new EnableRotationRequest().setKeyId("k")
                .setRotateCycle(0));
        assertPost("/?action=EnableRotation", "{\"keyId\":\"k\",\"rotateCycle\":0}");
        assertEquals(Integer.valueOf(1), response.getSuccess());
    }

    @Test
    public void scheduleKeyDeletion() {
        reply = "{\"keyId\":\"k\",\"deletionDate\":\"2027-01-02T00:00:00Z\"}";
        ScheduleKeyDeletionResponse response = client.scheduleKeyDeletion(
                new ScheduleKeyDeletionRequest().setKeyId("k").setPendingWindowInDays(7));
        assertPost("/?action=ScheduleKeyDeletion", "{\"keyId\":\"k\",\"pendingWindowInDays\":7}");
        assertEquals("2027-01-02T00:00:00Z", response.getDeletionDate());
    }

    @Test
    public void cancelKeyDeletion() {
        client.cancelKeyDeletion(new CancelKeyDeletionRequest().setKeyId("k"));
        assertPost("/?action=CancelKeyDeletion", KEY);
    }

    @Test
    public void encrypt() {
        reply = "{\"keyId\":\"k\",\"ciphertext\":\"Y3Q=\"}";
        EncryptResponse response = client.encrypt(new EncryptRequest().setKeyId("k")
                .setPlaintext("dGVzdA==").setAlgorithmMode("GCM"));
        assertPost("/?action=Encrypt", "{\"keyId\":\"k\",\"plaintext\":\"dGVzdA==\",\"algorithmMode\":\"GCM\"}");
        assertEquals("Y3Q=", response.getCiphertext());
    }

    @Test
    public void decrypt() {
        reply = "{\"keyId\":\"k\",\"plaintext\":\"dGVzdA==\"}";
        DecryptResponse response = client.decrypt(new DecryptRequest().setKeyId("k").setCiphertext("Y3Q="));
        assertPost("/?action=Decrypt", "{\"keyId\":\"k\",\"ciphertext\":\"Y3Q=\"}");
        assertEquals("dGVzdA==", response.getPlaintext());
        assertFalse(response.toString().contains(response.getPlaintext()));
    }

    @Test
    public void generateDataKey() {
        reply = "{\"keyId\":\"k\",\"plaintext\":\"dGVzdA==\",\"ciphertext\":\"Y3Q=\"}";
        GenerateDataKeyResponse response = client.generateDataKey(
                new GenerateDataKeyRequest().setKeyId("k").setNumberOfBytes(16));
        assertPost("/?action=GenerateDataKey", "{\"keyId\":\"k\",\"numberOfBytes\":16}");
        assertEquals("dGVzdA==", response.getPlaintext());
        assertEquals("Y3Q=", response.getCiphertext());
        assertFalse(response.toString().contains(response.getPlaintext()));
    }

    @Test
    public void calculateDigest() {
        reply = "{\"keyId\":\"k\",\"digest\":\"ZA==\",\"hashContextIn\":\"ctx\"}";
        CalculateDigestResponse response = client.calculateDigest(new CalculateDigestRequest().setKeyId("k")
                .setMessage("dGVzdA==").setAlgorithm("SM3").setMessageNum(1).setMessageSum(1));
        assertPost("/?action=CalculateDigest", "{\"keyId\":\"k\",\"message\":\"dGVzdA==\","
                + "\"algorithm\":\"SM3\",\"messageNum\":1,\"messageSum\":1}");
        assertEquals("ZA==", response.getDigest());
        assertEquals("ctx", response.getHashContextIn());
    }

    @Test
    public void sign() {
        reply = "{\"signature\":\"c2ln\",\"keyVersion\":\"1\"}";
        SignResponse response = client.sign(new SignRequest().setKeyId("k").setMessage("dGVzdA==")
                .setAlgorithm("RSA_PKCS1_SHA_256").setMessageType("RAW"));
        assertPost("/?action=Sign", "{\"keyId\":\"k\",\"message\":\"dGVzdA==\","
                + "\"algorithm\":\"RSA_PKCS1_SHA_256\",\"messageType\":\"RAW\"}");
        assertEquals("c2ln", response.getSignature());
        assertEquals("1", response.getKeyVersion());
    }

    @Test
    public void verify() {
        reply = "{\"signatureValid\":false,\"keyVersion\":\"1\"}";
        VerifyResponse response = client.verify(new VerifyRequest().setKeyId("k").setMessage("dGVzdA==")
                .setAlgorithm("RSA_PKCS1_SHA_256").setSignature("c2ln"));
        assertPost("/?action=Verify", "{\"keyId\":\"k\",\"message\":\"dGVzdA==\","
                + "\"algorithm\":\"RSA_PKCS1_SHA_256\",\"signature\":\"c2ln\"}");
        assertEquals(Boolean.FALSE, response.getSignatureValid());
    }

    @Test
    public void getParametersForImport() {
        reply = "{\"importToken\":\"test-token\",\"publicKey\":\"test-public-key\"}";
        GetParametersForImportResponse response = client.getParametersForImport(
                new GetParametersForImportRequest().setKeyId("k").setWrappingKeySpec("RSA_2048")
                        .setWrappingAlgorithm("RSAES_PKCS1_V1_5"));
        assertPost("/?action=GetParametersForImport", "{\"keyId\":\"k\",\"wrappingKeySpec\":\"RSA_2048\","
                + "\"wrappingAlgorithm\":\"RSAES_PKCS1_V1_5\"}");
        assertEquals("test-token", response.getImportToken());
        assertEquals("test-public-key", response.getPublicKey());
    }

    @Test
    public void importKey() {
        client.importKey(new ImportKeyRequest().setKeyId("k").setImportToken("demo").setEncryptedKey("Y3Q="));
        assertPost("/?action=ImportKey", "{\"keyId\":\"k\",\"importToken\":\"demo\",\"encryptedKey\":\"Y3Q=\"}");
    }

    @Test
    public void importAsymmetricKey() {
        client.importAsymmetricKey(new ImportAsymmetricKeyRequest().setKeyId("k").setImportToken("demo")
                .setEncryptedKeyEncryptionKey("Y3Q=")
                .setEncryptedRsaKey(new EncryptedRsaKey().setPublicKeyDer("demo").setEncryptedDp("dp")));
        assertPost("/?action=ImportAsymmetricKey", "{\"keyId\":\"k\",\"importToken\":\"demo\","
                + "\"encryptedKeyEncryptionKey\":\"Y3Q=\",\"encryptedRsaKey\":"
                + "{\"publicKeyDer\":\"demo\",\"encryptedDp\":\"dp\"}}");
    }

    @Test
    public void importSm2MaterialAsNestedObject() {
        client.importAsymmetricKey(new ImportAsymmetricKeyRequest().setKeyId("k")
                .setEncryptedSm2Key(new EncryptedSm2Key().setPublicKeyDer("demo").setEncryptedPrivateKey("blob")));
        assertPost("/?action=ImportAsymmetricKey", "{\"keyId\":\"k\",\"encryptedSm2Key\":"
                + "{\"publicKeyDer\":\"demo\",\"encryptedPrivateKey\":\"blob\"}}");
    }

    @Test
    public void listSecrets() {
        reply = "{\"pageNumber\":1,\"pageSize\":1,\"totalCount\":2,"
                + "\"secretsList\":[{\"SecretId\":\"s\",\"RotateEnabled\":false}]}";
        SecretFilter filter = new SecretFilter().setKeywordType("SecretType")
                .setKeyword(Collections.singletonList("Generic"));
        ListSecretsResponse response = client.listSecrets(new ListSecretsRequest().setPageNo(1).setPageSize(1)
                .setFilters(Collections.singletonList(filter)));
        assertPost("/ssm?action=ListSecrets", "{\"pageNo\":1,\"pageSize\":1,"
                + "\"filters\":[{\"keywordType\":\"SecretType\",\"keyword\":[\"Generic\"]}]}");
        assertEquals(Integer.valueOf(1), response.getPageNumber());
        assertEquals(Integer.valueOf(1), response.getPageSize());
        assertEquals(Integer.valueOf(2), response.getTotalCount());
        assertEquals("s", response.getSecretsList().get(0).getSecretId());
        assertEquals(Boolean.FALSE, response.getSecretsList().get(0).getRotateEnabled());
    }

    @Test
    public void createSecret() {
        reply = SAVED;
        CreateSecretResponse response = client.createSecret(new CreateSecretRequest()
                .setSecreteName("/kms/general/test").setSecretType("Generic").setSecretData("sample")
                .setRotateEnable(false));
        assertPost("/ssm?action=CreateSecret", "{\"SecreteName\":\"/kms/general/test\","
                + "\"SecretType\":\"Generic\",\"SecretData\":\"sample\",\"RotateEnable\":false}");
        assertEquals("s", response.getSecretId());
        assertEquals(Boolean.TRUE, response.getSuccess());
    }

    @Test
    public void structuredSecretsAreEncodedInsideSecretData() {
        AccountModel account = new AccountModel().setAccount("test").setPassword("sample-password");
        CreateSecretRequest request = new CreateSecretRequest().withRdsSecretData(
                new RdsSecretData().setAccounts(Collections.singletonList(account)));
        JsonNode data = JsonUtils.jsonNodeOf(request.toJsonString());
        assertEquals(1, data.size());
        assertEquals("sample-password", JsonUtils.jsonNodeOf(data.get("SecretData").asText())
                .get("Accounts").get(0).get("Password").asText());
        assertFalse(account.toString().contains("sample-password"));
        SecretBccModel bcc = new SecretBccModel().setUserName("test").setPrivateKey("example-key");
        request.withBccSecretData(bcc);
        assertEquals("example-key", JsonUtils.jsonNodeOf(request.getSecretData()).get("PrivateKey").asText());
        assertFalse(bcc.toString().contains("example-key"));
    }

    @Test
    public void getSecretInfo() {
        reply = "{\"SecretId\":\"s\",\"GenericSecretList\":[{\"version\":\"v1\",\"status\":\"Current\"}]}";
        GetSecretInfoResponse response = client.getSecretInfo(new GetSecretInfoRequest().setSecretId("s"));
        assertPost("/ssm?action=GetSecretInfo", SECRET);
        assertEquals("s", response.getSecretId());
        assertEquals("v1", response.getGenericSecretList().get(0).getVersion());
        assertEquals("Current", response.getGenericSecretList().get(0).getStatus());
    }

    @Test
    public void getSecretValue() {
        reply = "{\"SecretId\":\"s\",\"SecretVersion\":\"v1\",\"SecretGenericData\":\"test-value\"}";
        GetSecretValueResponse response = client.getSecretValue(
                new GetSecretValueRequest().setSecretId("s").setSecretVersion("v1"));
        assertPost("/ssm?action=GetSecretValue", "{\"SecretId\":\"s\",\"SecretVersion\":\"v1\"}");
        assertEquals("test-value", response.getSecretGenericData());
        assertFalse(response.toString().contains("test-value"));
    }

    @Test
    public void decodeBccObjectOrArrayAndRdsAccounts() {
        String item = "{\"UserName\":\"test\",\"Password\":\"synthetic\"}";
        for (String bcc : new String[]{item, "[" + item + "]"}) {
            reply = "{\"SecretBccData\":" + bcc + "}";
            GetSecretValueResponse response = client.getSecretValue(new GetSecretValueRequest().setSecretId("s"));
            assertEquals("test", response.getSecretBccData().get(0).getUserName());
        }
        reply = "{\"SecretRdsData\":[{\"Account\":\"test\",\"Password\":\"synthetic\"}]}";
        SecretRdsModel account = client.getSecretValue(new GetSecretValueRequest().setSecretId("s"))
                .getSecretRdsData().get(0);
        assertEquals("synthetic", account.getPassword());
        assertFalse(account.toString().contains("synthetic"));
    }

    @Test
    public void putSecretValue() {
        reply = SAVED;
        PutSecretValueResponse response = client.putSecretValue(
                new PutSecretValueRequest().setSecretId("s").setSecretVersion("v2").setSecretData("sample"));
        assertPost("/ssm?action=PutSecretValue", "{\"SecretId\":\"s\",\"SecretVersion\":\"v2\","
                + "\"SecretData\":\"sample\"}");
        assertEquals(Boolean.TRUE, response.getSuccess());
        assertEquals("s", response.getSecretId());
    }

    @Test
    public void useHeaderRequestIdWhenAbsentFromErrorBody() {
        status = 400;
        reply = "{\"code\":\"NoRecord\",\"message\":\"missing\"}";
        BceServiceException error = assertThrows(BceServiceException.class,
                () -> client.getSecretInfo(new GetSecretInfoRequest().setSecretId("s")));
        assertEquals(400, error.getStatusCode());
        assertEquals("NoRecord", error.getErrorCode());
        assertEquals("header-id", error.getRequestId());
    }

    @Test
    public void preserveBodyRequestId() {
        status = 404;
        reply = "{\"code\":\"NoSuchMasterKey\",\"message\":\"missing\",\"requestId\":\"body-id\"}";
        BceServiceException error = assertThrows(BceServiceException.class,
                () -> client.describeKey(new DescribeKeyRequest().setKeyId("k")));
        assertEquals(404, error.getStatusCode());
        assertEquals("NoSuchMasterKey", error.getErrorCode());
        assertEquals("body-id", error.getRequestId());
    }

    @Test
    public void rejectTruncatedJson() {
        reply = "{\"keyMetadata\":";
        assertThrows(BceClientException.class, () -> client.describeKey(new DescribeKeyRequest().setKeyId("k")));
    }
}
