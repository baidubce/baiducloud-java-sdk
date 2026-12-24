package com.baidubce.kms;

import com.baidubce.AbstractBceClient;
import com.baidubce.http.handler.HttpResponseHandler;
import com.baidubce.http.handler.BceErrorResponseHandler;
import com.baidubce.http.handler.BceJsonResponseHandler;
import com.baidubce.http.handler.BceMetadataResponseHandler;
import com.baidubce.BceClientConfiguration;
import com.baidubce.internal.InternalRequest;
import com.baidubce.http.HttpMethodName;
import com.baidubce.model.AbstractBceRequest;
import com.baidubce.auth.SignOptions;
import com.baidubce.util.RequestBodyUtils;
import java.util.Arrays;
import java.util.HashSet;
import com.baidubce.common.BaseBceResponse;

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

public class KmsClient extends AbstractBceClient {

    private static final String[] HEADERS_TO_SIGN = {"host", "x-bce-date"};

    private static final String CONSTANT_SSM = "ssm";

    /**
    * Responsible for handling httpResponses from all service calls.
    */
    private static final HttpResponseHandler[] CLIENT_HANDLERS =
            new HttpResponseHandler[]{new BceMetadataResponseHandler(), new BceErrorResponseHandler(), new BceJsonResponseHandler()};

    public KmsClient() {
        this(new BceClientConfiguration());
    }

    /**
    * Constructs a new InstanceClient to invoke service methods on eip instance.
    *
    * @param clientConfiguration The BCE client configuration options.
    */
    public KmsClient(BceClientConfiguration clientConfiguration) {
        super(clientConfiguration, CLIENT_HANDLERS);
    }

    /**
     * calculateDigest
     * 
     * @param request 入参结构体
     * @return CalculateDigestResponse
     */
    public CalculateDigestResponse calculateDigest(CalculateDigestRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, null);
        internalRequest.addParameter("action", "CalculateDigest");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CalculateDigestResponse.class);
    }

    /**
     * cancelKeyDeletion
     * 
     * @param request 入参结构体
     */
    public void cancelKeyDeletion(CancelKeyDeletionRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, null);
        internalRequest.addParameter("action", "CancelKeyDeletion");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * createKey
     * 
     * @param request 入参结构体
     * @return CreateKeyResponse
     */
    public CreateKeyResponse createKey(CreateKeyRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, null);
        internalRequest.addParameter("action", "CreateKey");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateKeyResponse.class);
    }

    /**
     * createSecret
     * 
     * @param request 入参结构体
     * @return CreateSecretResponse
     */
    public CreateSecretResponse createSecret(CreateSecretRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_SSM);
        internalRequest.addParameter("action", "CreateSecret");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateSecretResponse.class);
    }

    /**
     * decrypt
     * 
     * @param request 入参结构体
     * @return DecryptResponse
     */
    public DecryptResponse decrypt(DecryptRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, null);
        internalRequest.addParameter("action", "Decrypt");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DecryptResponse.class);
    }

    /**
     * describeKey
     * 
     * @param request 入参结构体
     * @return DescribeKeyResponse
     */
    public DescribeKeyResponse describeKey(DescribeKeyRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, null);
        internalRequest.addParameter("action", "DescribeKey");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeKeyResponse.class);
    }

    /**
     * disableKey
     * 
     * @param request 入参结构体
     */
    public void disableKey(DisableKeyRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, null);
        internalRequest.addParameter("action", "DisableKey");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * enableKey
     * 
     * @param request 入参结构体
     */
    public void enableKey(EnableKeyRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, null);
        internalRequest.addParameter("action", "EnableKey");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * enableRotation
     * 
     * @param request 入参结构体
     * @return EnableRotationResponse
     */
    public EnableRotationResponse enableRotation(EnableRotationRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, null);
        internalRequest.addParameter("action", "EnableRotation");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, EnableRotationResponse.class);
    }

    /**
     * encrypt
     * 
     * @param request 入参结构体
     * @return EncryptResponse
     */
    public EncryptResponse encrypt(EncryptRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, null);
        internalRequest.addParameter("action", "Encrypt");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, EncryptResponse.class);
    }

    /**
     * generateDataKey
     * 
     * @param request 入参结构体
     * @return GenerateDataKeyResponse
     */
    public GenerateDataKeyResponse generateDataKey(GenerateDataKeyRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, null);
        internalRequest.addParameter("action", "GenerateDataKey");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, GenerateDataKeyResponse.class);
    }

    /**
     * getParametersForImport
     * 
     * @param request 入参结构体
     * @return GetParametersForImportResponse
     */
    public GetParametersForImportResponse getParametersForImport(GetParametersForImportRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, null);
        internalRequest.addParameter("action", "GetParametersForImport");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, GetParametersForImportResponse.class);
    }

    /**
     * getSecretInfo
     * 
     * @param request 入参结构体
     * @return GetSecretInfoResponse
     */
    public GetSecretInfoResponse getSecretInfo(GetSecretInfoRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_SSM);
        internalRequest.addParameter("action", "GetSecretInfo");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, GetSecretInfoResponse.class);
    }

    /**
     * getSecretValue
     * 
     * @param request 入参结构体
     * @return GetSecretValueResponse
     */
    public GetSecretValueResponse getSecretValue(GetSecretValueRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_SSM);
        internalRequest.addParameter("action", "GetSecretValue");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, GetSecretValueResponse.class);
    }

    /**
     * importAsymmetricKey
     * 
     * @param request 入参结构体
     */
    public void importAsymmetricKey(ImportAsymmetricKeyRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, null);
        internalRequest.addParameter("action", "ImportAsymmetricKey");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * importKey
     * 
     * @param request 入参结构体
     */
    public void importKey(ImportKeyRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, null);
        internalRequest.addParameter("action", "ImportKey");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * listSecrets
     * 
     * @param request 入参结构体
     * @return ListSecretsResponse
     */
    public ListSecretsResponse listSecrets(ListSecretsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_SSM);
        internalRequest.addParameter("action", "ListSecrets");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, ListSecretsResponse.class);
    }

    /**
     * putSecretValue
     * 
     * @param request 入参结构体
     * @return PutSecretValueResponse
     */
    public PutSecretValueResponse putSecretValue(PutSecretValueRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_SSM);
        internalRequest.addParameter("action", "PutSecretValue");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, PutSecretValueResponse.class);
    }

    /**
     * scheduleKeyDeletion
     * 
     * @param request 入参结构体
     * @return ScheduleKeyDeletionResponse
     */
    public ScheduleKeyDeletionResponse scheduleKeyDeletion(ScheduleKeyDeletionRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, null);
        internalRequest.addParameter("action", "ScheduleKeyDeletion");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, ScheduleKeyDeletionResponse.class);
    }

    /**
     * sign
     * 
     * @param request 入参结构体
     * @return SignResponse
     */
    public SignResponse sign(SignRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, null);
        internalRequest.addParameter("action", "Sign");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, SignResponse.class);
    }

    /**
     * verify
     * 
     * @param request 入参结构体
     * @return VerifyResponse
     */
    public VerifyResponse verify(VerifyRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, null);
        internalRequest.addParameter("action", "Verify");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, VerifyResponse.class);
    }

    /**
    * Creates and initializes a new request object for the specified resource.
    *
    * @param bceRequest    The original BCE request created by the user.
    * @param httpMethod    The HTTP method to use when sending the request.
    * @param pathVariables The optional variables used in the URI path.
    * @return A new request object populated with endpoint, resource path and specific
    *         parameters to send.
    */
    protected InternalRequest createRequest(AbstractBceRequest bceRequest, HttpMethodName httpMethod, String... pathVariables) {
        return super.createRequest(bceRequest, httpMethod, createSignOptions(), pathVariables);
    }

    /**
    * 创建签名选项
    *
    * @return 配置了服务所需签名头的 SignOptions
    */
    private SignOptions createSignOptions() {
        SignOptions signOptions = new SignOptions();
        signOptions.setHeadersToSign(new HashSet<String>(Arrays.asList(HEADERS_TO_SIGN)));
        return signOptions;
    }
}
