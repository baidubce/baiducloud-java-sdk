package com.baidubce.kms;

import com.baidubce.kms.models.CalculateDigestRequest;
import com.baidubce.kms.models.CalculateDigestResponse;
import com.baidubce.kms.models.CancelKeyDeletionRequest;
import com.baidubce.kms.models.CreateKeyRequest;
import com.baidubce.kms.models.CreateKeyResponse;
import com.baidubce.kms.models.CreateSecretRequest;
import com.baidubce.kms.models.CreateSecretResponse;
import com.baidubce.kms.models.DecryptRequest;
import com.baidubce.kms.models.DecryptResponse;
import com.baidubce.kms.models.DescribeKeyRequest;
import com.baidubce.kms.models.DescribeKeyResponse;
import com.baidubce.kms.models.DisableKeyRequest;
import com.baidubce.kms.models.EnableKeyRequest;
import com.baidubce.kms.models.EnableRotationRequest;
import com.baidubce.kms.models.EnableRotationResponse;
import com.baidubce.kms.models.EncryptRequest;
import com.baidubce.kms.models.EncryptResponse;
import com.baidubce.kms.models.GenerateDataKeyRequest;
import com.baidubce.kms.models.GenerateDataKeyResponse;
import com.baidubce.kms.models.GetParametersForImportRequest;
import com.baidubce.kms.models.GetParametersForImportResponse;
import com.baidubce.kms.models.GetSecretInfoRequest;
import com.baidubce.kms.models.GetSecretInfoResponse;
import com.baidubce.kms.models.GetSecretValueRequest;
import com.baidubce.kms.models.GetSecretValueResponse;
import com.baidubce.kms.models.ImportAsymmetricKeyRequest;
import com.baidubce.kms.models.ImportKeyRequest;
import com.baidubce.kms.models.ListSecretsRequest;
import com.baidubce.kms.models.ListSecretsResponse;
import com.baidubce.kms.models.PutSecretValueRequest;
import com.baidubce.kms.models.PutSecretValueResponse;
import com.baidubce.kms.models.ScheduleKeyDeletionRequest;
import com.baidubce.kms.models.ScheduleKeyDeletionResponse;
import com.baidubce.kms.models.SignRequest;
import com.baidubce.kms.models.SignResponse;
import com.baidubce.kms.models.VerifyRequest;
import com.baidubce.kms.models.VerifyResponse;
import org.junit.Test;
import org.junit.Before;
import com.baidubce.BceClientConfiguration;
import com.baidubce.auth.DefaultBceCredentials;
import java.util.ArrayList;

/**
 * API tests for KmsClient
 */
public class KmsClientTest {

    private static final String AK = "";
    private static final String SK = "";
    private KmsClient kmsClient;

    @Before
    public void setUp() {
        BceClientConfiguration config = new BceClientConfiguration();

        // ==== AK/SK 鉴权 ====
        config.setCredentials(new DefaultBceCredentials(AK, SK));

        kmsClient = new KmsClient(config);
    }

    /**
     * calculateDigest
     *
     */
    @Test
    public void calculateDigestTest() {
        CalculateDigestRequest calculateDigestRequest = new CalculateDigestRequest();
        calculateDigestRequest.setKeyId("");
        calculateDigestRequest.setMessage("");
        calculateDigestRequest.setAlgorithm("");
        calculateDigestRequest.setMessageNum(0);
        calculateDigestRequest.setMessageSum(0);
        calculateDigestRequest.setHashContextIn("");
        CalculateDigestResponse response = kmsClient.calculateDigest(calculateDigestRequest);
        System.out.println(response);
    }
    /**
     * cancelKeyDeletion
     *
     */
    @Test
    public void cancelKeyDeletionTest() {
        CancelKeyDeletionRequest cancelKeyDeletionRequest = new CancelKeyDeletionRequest();
        cancelKeyDeletionRequest.setKeyId("");
        kmsClient.cancelKeyDeletion(cancelKeyDeletionRequest);
    }
    /**
     * createKey
     *
     */
    @Test
    public void createKeyTest() {
        CreateKeyRequest createKeyRequest = new CreateKeyRequest();
        createKeyRequest.setKeySpec("");
        createKeyRequest.setProtectedBy("");
        createKeyRequest.setOrigin("");
        createKeyRequest.setDescription("");
        createKeyRequest.setKeyUsage("");
        createKeyRequest.setRotateCycle(0);
        CreateKeyResponse response = kmsClient.createKey(createKeyRequest);
        System.out.println(response);
    }
    /**
     * createSecret
     *
     */
    @Test
    public void createSecretTest() {
        CreateSecretRequest createSecretRequest = new CreateSecretRequest();
        createSecretRequest.setSecreteName("");
        createSecretRequest.setSecretType("");
        createSecretRequest.setSecretData("");
        createSecretRequest.setKmsKeyId("");
        createSecretRequest.setRdsInstanceId("");
        createSecretRequest.setBccInstanceId("");
        createSecretRequest.setDescription("");
        createSecretRequest.setRotateEnable(false);
        createSecretRequest.setRotateInterval(0);
        createSecretRequest.setSecretVersion("");
        createSecretRequest.setAccounts(new ArrayList<>());
        createSecretRequest.setAccountsAccount("");
        createSecretRequest.setAccountsPassword("");
        createSecretRequest.setUserName("");
        createSecretRequest.setPassword("");
        createSecretRequest.setPrivateKey("");
        createSecretRequest.setPublicKey("");
        CreateSecretResponse response = kmsClient.createSecret(createSecretRequest);
        System.out.println(response);
    }
    /**
     * decrypt
     *
     */
    @Test
    public void decryptTest() {
        DecryptRequest decryptRequest = new DecryptRequest();
        decryptRequest.setKeyId("");
        decryptRequest.setCiphertext("");
        decryptRequest.setAlgorithmMode("");
        DecryptResponse response = kmsClient.decrypt(decryptRequest);
        System.out.println(response);
    }
    /**
     * describeKey
     *
     */
    @Test
    public void describeKeyTest() {
        DescribeKeyRequest describeKeyRequest = new DescribeKeyRequest();
        describeKeyRequest.setKeyId("");
        DescribeKeyResponse response = kmsClient.describeKey(describeKeyRequest);
        System.out.println(response);
    }
    /**
     * disableKey
     *
     */
    @Test
    public void disableKeyTest() {
        DisableKeyRequest disableKeyRequest = new DisableKeyRequest();
        disableKeyRequest.setKeyId("");
        kmsClient.disableKey(disableKeyRequest);
    }
    /**
     * enableKey
     *
     */
    @Test
    public void enableKeyTest() {
        EnableKeyRequest enableKeyRequest = new EnableKeyRequest();
        enableKeyRequest.setKeyId("");
        kmsClient.enableKey(enableKeyRequest);
    }
    /**
     * enableRotation
     *
     */
    @Test
    public void enableRotationTest() {
        EnableRotationRequest enableRotationRequest = new EnableRotationRequest();
        enableRotationRequest.setKeyId("");
        enableRotationRequest.setRotateCycle(0);
        EnableRotationResponse response = kmsClient.enableRotation(enableRotationRequest);
        System.out.println(response);
    }
    /**
     * encrypt
     *
     */
    @Test
    public void encryptTest() {
        EncryptRequest encryptRequest = new EncryptRequest();
        encryptRequest.setKeyId("");
        encryptRequest.setPlaintext("");
        encryptRequest.setAlgorithmMode("");
        EncryptResponse response = kmsClient.encrypt(encryptRequest);
        System.out.println(response);
    }
    /**
     * generateDataKey
     *
     */
    @Test
    public void generateDataKeyTest() {
        GenerateDataKeyRequest generateDataKeyRequest = new GenerateDataKeyRequest();
        generateDataKeyRequest.setKeyId("");
        generateDataKeyRequest.setKeySpec("");
        generateDataKeyRequest.setNumberOfBytes(0);
        GenerateDataKeyResponse response = kmsClient.generateDataKey(generateDataKeyRequest);
        System.out.println(response);
    }
    /**
     * getParametersForImport
     *
     */
    @Test
    public void getParametersForImportTest() {
        GetParametersForImportRequest getParametersForImportRequest = new GetParametersForImportRequest();
        getParametersForImportRequest.setKeyId("");
        getParametersForImportRequest.setWrappingAlgorithm("");
        getParametersForImportRequest.setWrappingKeySpec("");
        getParametersForImportRequest.setPublicKeyEncoding("");
        GetParametersForImportResponse response = kmsClient.getParametersForImport(getParametersForImportRequest);
        System.out.println(response);
    }
    /**
     * getSecretInfo
     *
     */
    @Test
    public void getSecretInfoTest() {
        GetSecretInfoRequest getSecretInfoRequest = new GetSecretInfoRequest();
        getSecretInfoRequest.setSecretId("");
        GetSecretInfoResponse response = kmsClient.getSecretInfo(getSecretInfoRequest);
        System.out.println(response);
    }
    /**
     * getSecretValue
     *
     */
    @Test
    public void getSecretValueTest() {
        GetSecretValueRequest getSecretValueRequest = new GetSecretValueRequest();
        getSecretValueRequest.setSecretId("");
        getSecretValueRequest.setSecretVersion("");
        getSecretValueRequest.setSecretStage("");
        GetSecretValueResponse response = kmsClient.getSecretValue(getSecretValueRequest);
        System.out.println(response);
    }
    /**
     * importAsymmetricKey
     *
     */
    @Test
    public void importAsymmetricKeyTest() {
        ImportAsymmetricKeyRequest importAsymmetricKeyRequest = new ImportAsymmetricKeyRequest();
        importAsymmetricKeyRequest.setKeyId("");
        importAsymmetricKeyRequest.setImportToken("");
        importAsymmetricKeyRequest.setEncryptedKeyEncryptionKey("");
        importAsymmetricKeyRequest.setAsymmetricKeySpec("");
        importAsymmetricKeyRequest.setAsymmetricKeyUsage("");
        importAsymmetricKeyRequest.setEncryptedRsaKey(null);
        importAsymmetricKeyRequest.setEncryptedRsaKeyPublicKeyDer("");
        importAsymmetricKeyRequest.setEncryptedRsaKeyEncryptedD("");
        importAsymmetricKeyRequest.setEncryptedRsaKeyEncryptedP("");
        importAsymmetricKeyRequest.setEncryptedRsaKeyEncryptedQ("");
        importAsymmetricKeyRequest.setEncryptedRsaKeyEncryptedDp("");
        importAsymmetricKeyRequest.setEncryptedRsaKeyEncryptedDq("");
        importAsymmetricKeyRequest.setEncryptedRsaKeyEncryptedQinv("");
        importAsymmetricKeyRequest.setEncryptedSm2Key(null);
        importAsymmetricKeyRequest.setEncryptedSm2KeyPublicKeyDer("");
        importAsymmetricKeyRequest.setEncryptedSm2KeyEncryptedPrivateKey("");
        kmsClient.importAsymmetricKey(importAsymmetricKeyRequest);
    }
    /**
     * importKey
     *
     */
    @Test
    public void importKeyTest() {
        ImportKeyRequest importKeyRequest = new ImportKeyRequest();
        importKeyRequest.setKeyId("");
        importKeyRequest.setImportToken("");
        importKeyRequest.setEncryptedKey("");
        importKeyRequest.setKeySpec("");
        importKeyRequest.setKeyUsage("");
        kmsClient.importKey(importKeyRequest);
    }
    /**
     * listSecrets
     *
     */
    @Test
    public void listSecretsTest() {
        ListSecretsRequest listSecretsRequest = new ListSecretsRequest();
        listSecretsRequest.setPageNo(0);
        listSecretsRequest.setPageSize(0);
        listSecretsRequest.setFilters(new ArrayList<>());
        listSecretsRequest.setFiltersKeywordType("");
        listSecretsRequest.setFiltersKeyword(new ArrayList<>());
        ListSecretsResponse response = kmsClient.listSecrets(listSecretsRequest);
        System.out.println(response);
    }
    /**
     * putSecretValue
     *
     */
    @Test
    public void putSecretValueTest() {
        PutSecretValueRequest putSecretValueRequest = new PutSecretValueRequest();
        putSecretValueRequest.setSecretId("");
        putSecretValueRequest.setSecretVersion("");
        putSecretValueRequest.setSecretData("");
        PutSecretValueResponse response = kmsClient.putSecretValue(putSecretValueRequest);
        System.out.println(response);
    }
    /**
     * scheduleKeyDeletion
     *
     */
    @Test
    public void scheduleKeyDeletionTest() {
        ScheduleKeyDeletionRequest scheduleKeyDeletionRequest = new ScheduleKeyDeletionRequest();
        scheduleKeyDeletionRequest.setKeyId("");
        scheduleKeyDeletionRequest.setPendingWindowInDays(0);
        ScheduleKeyDeletionResponse response = kmsClient.scheduleKeyDeletion(scheduleKeyDeletionRequest);
        System.out.println(response);
    }
    /**
     * sign
     *
     */
    @Test
    public void signTest() {
        SignRequest signRequest = new SignRequest();
        signRequest.setKeyId("");
        signRequest.setAlgorithm("");
        signRequest.setMessage("");
        signRequest.setKeyVersion("");
        signRequest.setMessageType("");
        SignResponse response = kmsClient.sign(signRequest);
        System.out.println(response);
    }
    /**
     * verify
     *
     */
    @Test
    public void verifyTest() {
        VerifyRequest verifyRequest = new VerifyRequest();
        verifyRequest.setKeyId("");
        verifyRequest.setAlgorithm("");
        verifyRequest.setSignature("");
        verifyRequest.setMessage("");
        verifyRequest.setKeyVersion("");
        verifyRequest.setMessageType("");
        VerifyResponse response = kmsClient.verify(verifyRequest);
        System.out.println(response);
    }
}
