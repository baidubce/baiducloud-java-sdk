package com.baidubce.kms;

import com.baidubce.AbstractBceClient;
import com.baidubce.BceClientConfiguration;
import com.baidubce.BceServiceException;
import com.baidubce.auth.SignOptions;
import com.baidubce.common.BaseBceResponse;
import com.baidubce.http.BceHttpResponse;
import com.baidubce.http.Headers;
import com.baidubce.http.HttpMethodName;
import com.baidubce.http.handler.BceErrorResponseHandler;
import com.baidubce.http.handler.BceJsonResponseHandler;
import com.baidubce.http.handler.BceMetadataResponseHandler;
import com.baidubce.http.handler.HttpResponseHandler;
import com.baidubce.internal.InternalRequest;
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
import com.baidubce.model.AbstractBceRequest;
import com.baidubce.model.AbstractBceResponse;
import com.baidubce.util.RequestBodyUtils;

import java.util.Arrays;
import java.util.HashSet;

/** Client for KMS key management and secret management operations. */
public class KmsClient extends AbstractBceClient {
    private static final String SSM = "ssm";
    private static final HttpResponseHandler[] CLIENT_HANDLERS = {
            new BceMetadataResponseHandler(), new KmsErrorResponseHandler(), new BceJsonResponseHandler()
    };

    public KmsClient() {
        this(new BceClientConfiguration());
    }

    public KmsClient(BceClientConfiguration clientConfiguration) {
        super(clientConfiguration, CLIENT_HANDLERS);
    }

    /** 计算消息摘要。 */
    public CalculateDigestResponse calculateDigest(CalculateDigestRequest request) {
        return invoke(request, "CalculateDigest", CalculateDigestResponse.class);
    }

    /** 取消主密钥的删除计划。 */
    public void cancelKeyDeletion(CancelKeyDeletionRequest request) {
        invoke(request, "CancelKeyDeletion", BaseBceResponse.class);
    }

    /** 创建主密钥。 */
    public CreateKeyResponse createKey(CreateKeyRequest request) {
        return invoke(request, "CreateKey", CreateKeyResponse.class);
    }

    /** 创建凭据。 */
    public CreateSecretResponse createSecret(CreateSecretRequest request) {
        return invoke(request, "CreateSecret", CreateSecretResponse.class, SSM);
    }

    /** 解密密文。请勿记录返回的明文。 */
    public DecryptResponse decrypt(DecryptRequest request) {
        return invoke(request, "Decrypt", DecryptResponse.class);
    }

    /** 查询主密钥的元数据和当前状态。 */
    public DescribeKeyResponse describeKey(DescribeKeyRequest request) {
        return invoke(request, "DescribeKey", DescribeKeyResponse.class);
    }

    /** 禁用主密钥。 */
    public void disableKey(DisableKeyRequest request) {
        invoke(request, "DisableKey", BaseBceResponse.class);
    }

    /** 启用主密钥。 */
    public void enableKey(EnableKeyRequest request) {
        invoke(request, "EnableKey", BaseBceResponse.class);
    }

    /** 设置主密钥轮转周期。周期为零时关闭轮转。 */
    public EnableRotationResponse enableRotation(EnableRotationRequest request) {
        return invoke(request, "EnableRotation", EnableRotationResponse.class);
    }

    /** 使用主密钥加密数据。 */
    public EncryptResponse encrypt(EncryptRequest request) {
        return invoke(request, "Encrypt", EncryptResponse.class);
    }

    /** 生成数据密钥。请勿记录返回的明文密钥。 */
    public GenerateDataKeyResponse generateDataKey(GenerateDataKeyRequest request) {
        return invoke(request, "GenerateDataKey", GenerateDataKeyResponse.class);
    }

    /** 获取密钥材料导入所需的包装公钥和令牌。 */
    public GetParametersForImportResponse getParametersForImport(GetParametersForImportRequest request) {
        return invoke(request, "GetParametersForImport", GetParametersForImportResponse.class);
    }

    /** 查询凭据的元数据和版本信息。 */
    public GetSecretInfoResponse getSecretInfo(GetSecretInfoRequest request) {
        return invoke(request, "GetSecretInfo", GetSecretInfoResponse.class, SSM);
    }

    /** 读取指定版本的凭据。请勿记录返回的凭据内容。 */
    public GetSecretValueResponse getSecretValue(GetSecretValueRequest request) {
        return invoke(request, "GetSecretValue", GetSecretValueResponse.class, SSM);
    }

    /** 导入加密的非对称密钥材料。 */
    public void importAsymmetricKey(ImportAsymmetricKeyRequest request) {
        invoke(request, "ImportAsymmetricKey", BaseBceResponse.class);
    }

    /** 导入加密的对称密钥材料。 */
    public void importKey(ImportKeyRequest request) {
        invoke(request, "ImportKey", BaseBceResponse.class);
    }

    /** 按过滤条件分页查询凭据。 */
    public ListSecretsResponse listSecrets(ListSecretsRequest request) {
        return invoke(request, "ListSecrets", ListSecretsResponse.class, SSM);
    }

    /** 写入新版本的通用凭据。 */
    public PutSecretValueResponse putSecretValue(PutSecretValueRequest request) {
        return invoke(request, "PutSecretValue", PutSecretValueResponse.class, SSM);
    }

    /** 设置主密钥的计划删除时间。 */
    public ScheduleKeyDeletionResponse scheduleKeyDeletion(ScheduleKeyDeletionRequest request) {
        return invoke(request, "ScheduleKeyDeletion", ScheduleKeyDeletionResponse.class);
    }

    /** 对消息或摘要进行签名。 */
    public SignResponse sign(SignRequest request) {
        return invoke(request, "Sign", SignResponse.class);
    }

    /** 验证签名。通过返回值中的 signatureValid 判断签名是否有效。 */
    public VerifyResponse verify(VerifyRequest request) {
        return invoke(request, "Verify", VerifyResponse.class);
    }

    private <T extends AbstractBceResponse> T invoke(AbstractBceRequest request, String action,
                                                      Class<T> responseType, String... path) {
        SignOptions options = new SignOptions();
        options.setHeadersToSign(new HashSet<String>(Arrays.asList("host", "x-bce-date")));
        InternalRequest internal = super.createRequest(request, HttpMethodName.POST, options, path);
        internal.addParameter("action", action);
        RequestBodyUtils.fillPayloadAsJson(internal, request);
        return invokeHttpClient(internal, responseType);
    }

    // Some SSM errors carry the request ID only in the HTTP header.
    private static final class KmsErrorResponseHandler extends BceErrorResponseHandler {
        @Override
        public boolean handle(BceHttpResponse httpResponse, AbstractBceResponse response) throws Exception {
            try {
                return super.handle(httpResponse, response);
            } catch (BceServiceException e) {
                if (e.getRequestId() == null || e.getRequestId().isEmpty()) {
                    e.setRequestId(httpResponse.getHeader(Headers.BCE_REQUEST_ID));
                }
                throw e;
            }
        }
    }
}
