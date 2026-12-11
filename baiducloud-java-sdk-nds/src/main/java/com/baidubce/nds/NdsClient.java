package com.baidubce.nds;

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

import com.baidubce.nds.models.CreateAnalysisPathRequest;
import com.baidubce.nds.models.CreateAnalysisPathResponse;
import com.baidubce.nds.models.CreateDiagnoseRequest;
import com.baidubce.nds.models.CreateDiagnoseResponse;
import com.baidubce.nds.models.CreateMirrorSessionRequest;
import com.baidubce.nds.models.CreateMirrorSessionResponse;
import com.baidubce.nds.models.CreateRuleGroupRequest;
import com.baidubce.nds.models.CreateRuleGroupResponse;
import com.baidubce.nds.models.CreateRuleRequest;
import com.baidubce.nds.models.CreateRuleResponse;
import com.baidubce.nds.models.DeleteAnalysisPathRequest;
import com.baidubce.nds.models.DeleteAnalysisReportRequest;
import com.baidubce.nds.models.DeleteRuleGroupRequest;
import com.baidubce.nds.models.DeleteRuleRequest;
import com.baidubce.nds.models.DeleteTrafficImageSessionRequest;
import com.baidubce.nds.models.GetAnalysisReportRequest;
import com.baidubce.nds.models.GetAnalysisReportResponse;
import com.baidubce.nds.models.GetDiagnosisDetailRequest;
import com.baidubce.nds.models.GetDiagnosisDetailResponse;
import com.baidubce.nds.models.ListDiagnosisRequest;
import com.baidubce.nds.models.ListDiagnosisResponse;
import com.baidubce.nds.models.ListHistoryDiagnosisRequest;
import com.baidubce.nds.models.ListHistoryDiagnosisResponse;
import com.baidubce.nds.models.ListMirrorSessionsRequest;
import com.baidubce.nds.models.ListMirrorSessionsResponse;
import com.baidubce.nds.models.ListRuleGroupsRequest;
import com.baidubce.nds.models.ListRuleGroupsResponse;
import com.baidubce.nds.models.StartAnalysisRequest;
import com.baidubce.nds.models.StartAnalysisResponse;
import com.baidubce.nds.models.StartMirrorSessionRequest;
import com.baidubce.nds.models.StopMirrorSessionRequest;
import com.baidubce.nds.models.UpdateRuleGroupRequest;
import com.baidubce.nds.models.UpdateRuleRequest;
import com.baidubce.nds.models.UpdateTrafficImageSessionRequest;

public class NdsClient extends AbstractBceClient {

    private static final String[] HEADERS_TO_SIGN = {"host", "x-bce-date"};

    private static final String VERSION_V1 = "v1";
    private static final String CONSTANT_ANALYSIS_PATH = "analysisPath";
    private static final String CONSTANT_REPORT = "report";
    private static final String CONSTANT_TRAFFIC = "traffic";
    private static final String CONSTANT_MIRROR = "mirror";
    private static final String CONSTANT_RULE_GROUP = "ruleGroup";
    private static final String CONSTANT_V1 = "v1";
    private static final String CONSTANT_DIAGNOSIS = "diagnosis";
    private static final String CONSTANT_RULE = "rule";
    private static final String CONSTANT_SESSION = "session";
    private static final String CONSTANT_RESOURCE_INSTANCE = "resourceInstance";
    private static final String CONSTANT_HISTORY_DIAGNOSIS = "historyDiagnosis";
    private static final String CONSTANT_ANALYSE = "analyse";

    /**
    * Responsible for handling httpResponses from all service calls.
    */
    private static final HttpResponseHandler[] CLIENT_HANDLERS =
            new HttpResponseHandler[]{new BceMetadataResponseHandler(), new BceErrorResponseHandler(), new BceJsonResponseHandler()};

    public NdsClient() {
        this(new BceClientConfiguration());
    }

    /**
    * Constructs a new InstanceClient to invoke service methods on eip instance.
    *
    * @param clientConfiguration The BCE client configuration options.
    */
    public NdsClient(BceClientConfiguration clientConfiguration) {
        super(clientConfiguration, CLIENT_HANDLERS);
    }

    /**
     * createAnalysisPath
     * 
     * @param request 入参结构体
     * @return CreateAnalysisPathResponse
     */
    public CreateAnalysisPathResponse createAnalysisPath(CreateAnalysisPathRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, VERSION_V1, CONSTANT_ANALYSIS_PATH);
        if (request.getClientToken() != null) {
            internalRequest.addParameter("clientToken", request.getClientToken());
        }
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateAnalysisPathResponse.class);
    }

    /**
     * createDiagnose
     * 
     * @param request 入参结构体
     * @return CreateDiagnoseResponse
     */
    public CreateDiagnoseResponse createDiagnose(CreateDiagnoseRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_DIAGNOSIS);
        if (request.getClientToken() != null) {
            internalRequest.addParameter("clientToken", request.getClientToken());
        }
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateDiagnoseResponse.class);
    }

    /**
     * createMirrorSession
     * 
     * @param request 入参结构体
     * @return CreateMirrorSessionResponse
     */
    public CreateMirrorSessionResponse createMirrorSession(CreateMirrorSessionRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, VERSION_V1, CONSTANT_TRAFFIC, CONSTANT_MIRROR, CONSTANT_SESSION);
        if (request.getClientToken() != null) {
            internalRequest.addParameter("clientToken", request.getClientToken());
        }
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateMirrorSessionResponse.class);
    }

    /**
     * createRule
     * 
     * @param request 入参结构体
     * @return CreateRuleResponse
     */
    public CreateRuleResponse createRule(CreateRuleRequest request) {
        InternalRequest internalRequest =
                this.createRequest(request, HttpMethodName.POST, VERSION_V1, CONSTANT_TRAFFIC, CONSTANT_MIRROR, request.getTrafficMirrorRuleGroupId(), CONSTANT_RULE);
        if (request.getClientToken() != null) {
            internalRequest.addParameter("clientToken", request.getClientToken());
        }
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateRuleResponse.class);
    }

    /**
     * createRuleGroup
     * 
     * @param request 入参结构体
     * @return CreateRuleGroupResponse
     */
    public CreateRuleGroupResponse createRuleGroup(CreateRuleGroupRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, VERSION_V1, CONSTANT_TRAFFIC, CONSTANT_MIRROR, CONSTANT_RULE_GROUP);
        if (request.getClientToken() != null) {
            internalRequest.addParameter("clientToken", request.getClientToken());
        }
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateRuleGroupResponse.class);
    }

    /**
     * deleteAnalysisPath
     * 
     * @param request 入参结构体
     */
    public void deleteAnalysisPath(DeleteAnalysisPathRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.DELETE, VERSION_V1, CONSTANT_ANALYSIS_PATH, request.getPathId());
        if (request.getClientToken() != null) {
            internalRequest.addParameter("clientToken", request.getClientToken());
        }
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * deleteAnalysisReport
     * 
     * @param request 入参结构体
     */
    public void deleteAnalysisReport(DeleteAnalysisReportRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.DELETE, VERSION_V1, CONSTANT_ANALYSIS_PATH, CONSTANT_REPORT, request.getReportId());
        if (request.getClientToken() != null) {
            internalRequest.addParameter("clientToken", request.getClientToken());
        }
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * deleteRule
     * 
     * @param request 入参结构体
     */
    public void deleteRule(DeleteRuleRequest request) {
        InternalRequest internalRequest =
                this.createRequest(request, HttpMethodName.DELETE, VERSION_V1, CONSTANT_TRAFFIC, CONSTANT_MIRROR, CONSTANT_RULE, request.getTrafficMirrorRuleId());
        if (request.getClientToken() != null) {
            internalRequest.addParameter("clientToken", request.getClientToken());
        }
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * deleteRuleGroup
     * 
     * @param request 入参结构体
     */
    public void deleteRuleGroup(DeleteRuleGroupRequest request) {
        InternalRequest internalRequest =
                this.createRequest(request, HttpMethodName.DELETE, VERSION_V1, CONSTANT_TRAFFIC, CONSTANT_MIRROR, CONSTANT_RULE_GROUP, request.getTrafficMirrorRuleGroupId());
        if (request.getClientToken() != null) {
            internalRequest.addParameter("clientToken", request.getClientToken());
        }
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * deleteTrafficImageSession
     * 
     * @param request 入参结构体
     */
    public void deleteTrafficImageSession(DeleteTrafficImageSessionRequest request) {
        InternalRequest internalRequest =
                this.createRequest(request, HttpMethodName.DELETE, VERSION_V1, CONSTANT_TRAFFIC, CONSTANT_MIRROR, CONSTANT_SESSION, request.getTrafficMirrorSessionId());
        if (request.getClientToken() != null) {
            internalRequest.addParameter("clientToken", request.getClientToken());
        }
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * getAnalysisReport
     * 
     * @param request 入参结构体
     * @return GetAnalysisReportResponse
     */
    public GetAnalysisReportResponse getAnalysisReport(GetAnalysisReportRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, VERSION_V1, CONSTANT_ANALYSIS_PATH, CONSTANT_REPORT, request.getReportId());
        return invokeHttpClient(internalRequest, GetAnalysisReportResponse.class);
    }

    /**
     * getDiagnosisDetail
     * 
     * @param request 入参结构体
     * @return GetDiagnosisDetailResponse
     */
    public GetDiagnosisDetailResponse getDiagnosisDetail(GetDiagnosisDetailRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, CONSTANT_V1, CONSTANT_DIAGNOSIS, request.getDiagnosisInstanceId());
        return invokeHttpClient(internalRequest, GetDiagnosisDetailResponse.class);
    }

    /**
     * listDiagnosis
     * 
     * @param request 入参结构体
     * @return ListDiagnosisResponse
     */
    public ListDiagnosisResponse listDiagnosis(ListDiagnosisRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, CONSTANT_V1, CONSTANT_DIAGNOSIS);
        if (request.getMarker() != null) {
            internalRequest.addParameter("marker", request.getMarker());
        }
        if (request.getMaxKeys() != null) {
            internalRequest.addParameter("maxKeys", String.valueOf(request.getMaxKeys()));
        }
        if (request.getResourceType() != null) {
            internalRequest.addParameter("resourceType", request.getResourceType());
        }
        if (request.getDiagnosisInstanceStatus() != null) {
            internalRequest.addParameter("diagnosisInstanceStatus", request.getDiagnosisInstanceStatus());
        }
        return invokeHttpClient(internalRequest, ListDiagnosisResponse.class);
    }

    /**
     * listHistoryDiagnosis
     * 
     * @param request 入参结构体
     * @return ListHistoryDiagnosisResponse
     */
    public ListHistoryDiagnosisResponse listHistoryDiagnosis(ListHistoryDiagnosisRequest request) {
        InternalRequest internalRequest =
                this.createRequest(
                        request,
                        HttpMethodName.GET,
                        CONSTANT_V1,
                        CONSTANT_DIAGNOSIS,
                        CONSTANT_RESOURCE_INSTANCE,
                        request.getResourceInstanceId(),
                        CONSTANT_HISTORY_DIAGNOSIS);
        if (request.getMarker() != null) {
            internalRequest.addParameter("marker", request.getMarker());
        }
        if (request.getMaxKeys() != null) {
            internalRequest.addParameter("maxKeys", String.valueOf(request.getMaxKeys()));
        }
        return invokeHttpClient(internalRequest, ListHistoryDiagnosisResponse.class);
    }

    /**
     * listMirrorSessions
     * 
     * @param request 入参结构体
     * @return ListMirrorSessionsResponse
     */
    public ListMirrorSessionsResponse listMirrorSessions(ListMirrorSessionsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, VERSION_V1, CONSTANT_TRAFFIC, CONSTANT_MIRROR, CONSTANT_SESSION);
        if (request.getSourceType() != null) {
            internalRequest.addParameter("sourceType", request.getSourceType());
        }
        if (request.getMarker() != null) {
            internalRequest.addParameter("marker", request.getMarker());
        }
        if (request.getMaxKeys() != null) {
            internalRequest.addParameter("maxKeys", String.valueOf(request.getMaxKeys()));
        }
        return invokeHttpClient(internalRequest, ListMirrorSessionsResponse.class);
    }

    /**
     * listRuleGroups
     * 
     * @param request 入参结构体
     * @return ListRuleGroupsResponse
     */
    public ListRuleGroupsResponse listRuleGroups(ListRuleGroupsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, VERSION_V1, CONSTANT_TRAFFIC, CONSTANT_MIRROR, CONSTANT_RULE_GROUP);
        if (request.getMarker() != null) {
            internalRequest.addParameter("marker", request.getMarker());
        }
        if (request.getMaxKeys() != null) {
            internalRequest.addParameter("maxKeys", String.valueOf(request.getMaxKeys()));
        }
        return invokeHttpClient(internalRequest, ListRuleGroupsResponse.class);
    }

    /**
     * startAnalysis
     * 
     * @param request 入参结构体
     * @return StartAnalysisResponse
     */
    public StartAnalysisResponse startAnalysis(StartAnalysisRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, VERSION_V1, CONSTANT_ANALYSIS_PATH, request.getPathId(), CONSTANT_ANALYSE);
        if (request.getClientToken() != null) {
            internalRequest.addParameter("clientToken", request.getClientToken());
        }
        return invokeHttpClient(internalRequest, StartAnalysisResponse.class);
    }

    /**
     * startMirrorSession
     * 
     * @param request 入参结构体
     */
    public void startMirrorSession(StartMirrorSessionRequest request) {
        InternalRequest internalRequest =
                this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_TRAFFIC, CONSTANT_MIRROR, CONSTANT_SESSION, request.getTrafficMirrorSessionId());
        internalRequest.addParameter(request.getAction(), null);
        if (request.getClientToken() != null) {
            internalRequest.addParameter("clientToken", request.getClientToken());
        }
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * stopMirrorSession
     * 
     * @param request 入参结构体
     */
    public void stopMirrorSession(StopMirrorSessionRequest request) {
        InternalRequest internalRequest =
                this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_TRAFFIC, CONSTANT_MIRROR, CONSTANT_SESSION, request.getTrafficMirrorSessionId());
        internalRequest.addParameter(request.getAction(), null);
        if (request.getClientToken() != null) {
            internalRequest.addParameter("clientToken", request.getClientToken());
        }
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * updateRule
     * 
     * @param request 入参结构体
     */
    public void updateRule(UpdateRuleRequest request) {
        InternalRequest internalRequest =
                this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_TRAFFIC, CONSTANT_MIRROR, CONSTANT_RULE, request.getTrafficMirrorRuleId());
        internalRequest.addParameter(request.getAction(), null);
        if (request.getClientToken() != null) {
            internalRequest.addParameter("clientToken", request.getClientToken());
        }
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * updateRuleGroup
     * 
     * @param request 入参结构体
     */
    public void updateRuleGroup(UpdateRuleGroupRequest request) {
        InternalRequest internalRequest =
                this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_TRAFFIC, CONSTANT_MIRROR, CONSTANT_RULE_GROUP, request.getTrafficMirrorRuleGroupId());
        internalRequest.addParameter(request.getAction(), null);
        if (request.getClientToken() != null) {
            internalRequest.addParameter("clientToken", request.getClientToken());
        }
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * updateTrafficImageSession
     * 
     * @param request 入参结构体
     */
    public void updateTrafficImageSession(UpdateTrafficImageSessionRequest request) {
        InternalRequest internalRequest =
                this.createRequest(request, HttpMethodName.PUT, VERSION_V1, CONSTANT_TRAFFIC, CONSTANT_MIRROR, CONSTANT_SESSION, request.getTrafficMirrorSessionId());
        internalRequest.addParameter(request.getAction(), null);
        if (request.getClientToken() != null) {
            internalRequest.addParameter("clientToken", request.getClientToken());
        }
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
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
