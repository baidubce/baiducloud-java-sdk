package com.baidubce.waf;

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

import com.baidubce.waf.models.CustomRuleListRequest;
import com.baidubce.waf.models.CustomRuleListResponse;
import com.baidubce.waf.models.DomainListRequest;
import com.baidubce.waf.models.DomainListResponse;
import com.baidubce.waf.models.InstanceListRequest;
import com.baidubce.waf.models.InstanceListResponse;
import com.baidubce.waf.models.WhiteRuleListRequest;
import com.baidubce.waf.models.WhiteRuleListResponse;

public class WafClient extends AbstractBceClient {

    private static final String[] HEADERS_TO_SIGN = {"host", "x-bce-date"};

    private static final String VERSION_V1 = "v1";
    private static final String CONSTANT_WAF = "waf";
    private static final String CONSTANT_CUSTOM_RULES = "customRules";
    private static final String CONSTANT_LIST = "list";
    private static final String CONSTANT_DOMAIN = "domain";
    private static final String CONSTANT_INSTANCE = "instance";
    private static final String CONSTANT_WHITE_RULES = "whiteRules";

    /**
    * Responsible for handling httpResponses from all service calls.
    */
    private static final HttpResponseHandler[] CLIENT_HANDLERS =
            new HttpResponseHandler[]{new BceMetadataResponseHandler(), new BceErrorResponseHandler(), new BceJsonResponseHandler()};

    public WafClient() {
        this(new BceClientConfiguration());
    }

    /**
    * Constructs a new InstanceClient to invoke service methods on eip instance.
    *
    * @param clientConfiguration The BCE client configuration options.
    */
    public WafClient(BceClientConfiguration clientConfiguration) {
        super(clientConfiguration, CLIENT_HANDLERS);
    }

    /**
     * customRuleList
     * 
     * @param request 入参结构体
     * @return CustomRuleListResponse
     */
    public CustomRuleListResponse customRuleList(CustomRuleListRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, VERSION_V1, CONSTANT_WAF, CONSTANT_CUSTOM_RULES, CONSTANT_LIST);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CustomRuleListResponse.class);
    }

    /**
     * domainList
     * 
     * @param request 入参结构体
     * @return DomainListResponse
     */
    public DomainListResponse domainList(DomainListRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, VERSION_V1, CONSTANT_WAF, CONSTANT_DOMAIN, CONSTANT_LIST);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DomainListResponse.class);
    }

    /**
     * instanceList
     * 
     * @param request 入参结构体
     * @return InstanceListResponse
     */
    public InstanceListResponse instanceList(InstanceListRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, VERSION_V1, CONSTANT_WAF, CONSTANT_INSTANCE, CONSTANT_LIST);
        if (request.getDomain() != null) {
            internalRequest.addParameter("domain", request.getDomain());
        }
        if (request.getPageNo() != null) {
            internalRequest.addParameter("pageNo", request.getPageNo());
        }
        if (request.getPageSize() != null) {
            internalRequest.addParameter("pageSize", request.getPageSize());
        }
        if (request.getStatus() != null) {
            internalRequest.addParameter("status", String.valueOf(request.getStatus()));
        }
        if (request.getInstanceName() != null) {
            internalRequest.addParameter("instanceName", request.getInstanceName());
        }
        if (request.getInstanceId() != null) {
            internalRequest.addParameter("instanceId", request.getInstanceId());
        }
        if (request.getWafType() != null) {
            internalRequest.addParameter("wafType", request.getWafType());
        }
        return invokeHttpClient(internalRequest, InstanceListResponse.class);
    }

    /**
     * whiteRuleList
     * 
     * @param request 入参结构体
     * @return WhiteRuleListResponse
     */
    public WhiteRuleListResponse whiteRuleList(WhiteRuleListRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, VERSION_V1, CONSTANT_WAF, CONSTANT_WHITE_RULES, CONSTANT_LIST);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, WhiteRuleListResponse.class);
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
