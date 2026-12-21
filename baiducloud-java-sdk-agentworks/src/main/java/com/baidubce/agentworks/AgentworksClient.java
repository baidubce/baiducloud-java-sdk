package com.baidubce.agentworks;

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

import com.baidubce.agentworks.models.CancelTurnRequest;
import com.baidubce.agentworks.models.CancelTurnResponse;
import com.baidubce.agentworks.models.CheckModelConnectivityRequest;
import com.baidubce.agentworks.models.CheckModelConnectivityResponse;
import com.baidubce.agentworks.models.CreateAgentRequest;
import com.baidubce.agentworks.models.CreateAgentResponse;
import com.baidubce.agentworks.models.CreateMcpRequest;
import com.baidubce.agentworks.models.CreateMcpResponse;
import com.baidubce.agentworks.models.CreateModelServiceRequest;
import com.baidubce.agentworks.models.CreateModelServiceResponse;
import com.baidubce.agentworks.models.CreateSessionRequest;
import com.baidubce.agentworks.models.CreateSessionResponse;
import com.baidubce.agentworks.models.DeleteAgentRequest;
import com.baidubce.agentworks.models.DeleteAgentResponse;
import com.baidubce.agentworks.models.DeleteConversationRequest;
import com.baidubce.agentworks.models.DeleteConversationResponse;
import com.baidubce.agentworks.models.DeleteFileRequest;
import com.baidubce.agentworks.models.DeleteFileResponse;
import com.baidubce.agentworks.models.DeleteMcpRequest;
import com.baidubce.agentworks.models.DeleteMcpResponse;
import com.baidubce.agentworks.models.DeleteModelServiceRequest;
import com.baidubce.agentworks.models.DeleteModelServiceResponse;
import com.baidubce.agentworks.models.DownloadFileRequest;
import com.baidubce.agentworks.models.QueryASingleChatRecordRequest;
import com.baidubce.agentworks.models.QueryASingleChatRecordResponse;
import com.baidubce.agentworks.models.QueryASingleSessionRequest;
import com.baidubce.agentworks.models.QueryASingleSessionResponse;
import com.baidubce.agentworks.models.QueryAgentDetailsRequest;
import com.baidubce.agentworks.models.QueryAgentDetailsResponse;
import com.baidubce.agentworks.models.QueryAgentListRequest;
import com.baidubce.agentworks.models.QueryAgentListResponse;
import com.baidubce.agentworks.models.QueryChatHistoryListRequest;
import com.baidubce.agentworks.models.QueryChatHistoryListResponse;
import com.baidubce.agentworks.models.QueryFileListRequest;
import com.baidubce.agentworks.models.QueryFileListResponse;
import com.baidubce.agentworks.models.QueryMcpDetailsRequest;
import com.baidubce.agentworks.models.QueryMcpDetailsResponse;
import com.baidubce.agentworks.models.QueryMcpListRequest;
import com.baidubce.agentworks.models.QueryMcpListResponse;
import com.baidubce.agentworks.models.QueryMcpToolListRequest;
import com.baidubce.agentworks.models.QueryMcpToolListResponse;
import com.baidubce.agentworks.models.QueryModelListRequest;
import com.baidubce.agentworks.models.QueryModelListResponse;
import com.baidubce.agentworks.models.QuerySessionListRequest;
import com.baidubce.agentworks.models.QuerySessionListResponse;
import com.baidubce.agentworks.models.SubscribeSessionEventsRequest;
import com.baidubce.agentworks.models.SubscribeSessionEventsResponse;
import com.baidubce.agentworks.models.SynchronizeMessageSendingRequest;
import com.baidubce.agentworks.models.SynchronizeMessageSendingResponse;
import com.baidubce.agentworks.models.UpdateAgentRequest;
import com.baidubce.agentworks.models.UpdateAgentResponse;
import com.baidubce.agentworks.models.UpdateMcpRequest;
import com.baidubce.agentworks.models.UpdateMcpResponse;
import com.baidubce.agentworks.models.UpdateModelServiceRequest;
import com.baidubce.agentworks.models.UpdateModelServiceResponse;
import com.baidubce.agentworks.models.UploadFileRequest;
import com.baidubce.agentworks.models.UploadFileResponse;

public class AgentworksClient extends AbstractBceClient {

    private static final String[] HEADERS_TO_SIGN = {"host", "x-bce-date"};

    private static final String CONSTANT_V1 = "v1";
    private static final String CONSTANT_AGENTS = "agents";
    private static final String CONSTANT_MCPS = "mcps";
    private static final String CONSTANT_UPDATE = "update";
    private static final String CONSTANT_SESSIONS = "sessions";
    private static final String CONSTANT_TURN = "turn";
    private static final String CONSTANT_CANCEL = "cancel";
    private static final String CONSTANT_MESSAGES = "messages";
    private static final String CONSTANT_GET = "get";
    private static final String CONSTANT_CHECK_MODEL_CONNECTIVITY = "checkModelConnectivity";
    private static final String CONSTANT_LIST = "list";
    private static final String CONSTANT_CREATE = "create";
    private static final String CONSTANT_EVENTS = "events";
    private static final String CONSTANT_DELETE_MODEL_SERVICE = "deleteModelService";
    private static final String CONSTANT_MESSAGE = "message";
    private static final String CONSTANT_CREATE_MODEL_SERVICE = "createModelService";
    private static final String CONSTANT_FILES = "files";
    private static final String CONSTANT_DELETE = "delete";
    private static final String CONSTANT_UPLOAD = "upload";
    private static final String CONSTANT_DOWNLOAD = "download";
    private static final String CONSTANT_UPDATE_MODEL_SERVICE = "updateModelService";
    private static final String CONSTANT_TOOLS = "tools";
    private static final String CONSTANT_MODELS = "models";

    /**
    * Responsible for handling httpResponses from all service calls.
    */
    private static final HttpResponseHandler[] CLIENT_HANDLERS =
            new HttpResponseHandler[]{new BceMetadataResponseHandler(), new BceErrorResponseHandler(), new BceJsonResponseHandler()};

    public AgentworksClient() {
        this(new BceClientConfiguration());
    }

    /**
    * Constructs a new InstanceClient to invoke service methods on eip instance.
    *
    * @param clientConfiguration The BCE client configuration options.
    */
    public AgentworksClient(BceClientConfiguration clientConfiguration) {
        super(clientConfiguration, CLIENT_HANDLERS);
    }

    /**
     * cancelTurn
     * 
     * @param request 入参结构体
     * @return CancelTurnResponse
     */
    public CancelTurnResponse cancelTurn(CancelTurnRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_SESSIONS, CONSTANT_TURN, CONSTANT_CANCEL);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CancelTurnResponse.class);
    }

    /**
     * checkModelConnectivity
     * 
     * @param request 入参结构体
     * @return CheckModelConnectivityResponse
     */
    public CheckModelConnectivityResponse checkModelConnectivity(CheckModelConnectivityRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_CHECK_MODEL_CONNECTIVITY);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CheckModelConnectivityResponse.class);
    }

    /**
     * createAgent
     * 
     * @param request 入参结构体
     * @return CreateAgentResponse
     */
    public CreateAgentResponse createAgent(CreateAgentRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_CREATE);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateAgentResponse.class);
    }

    /**
     * createMcp
     * 
     * @param request 入参结构体
     * @return CreateMcpResponse
     */
    public CreateMcpResponse createMcp(CreateMcpRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_MCPS, CONSTANT_CREATE);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateMcpResponse.class);
    }

    /**
     * createModelService
     * 
     * @param request 入参结构体
     * @return CreateModelServiceResponse
     */
    public CreateModelServiceResponse createModelService(CreateModelServiceRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_CREATE_MODEL_SERVICE);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateModelServiceResponse.class);
    }

    /**
     * createSession
     * 
     * @param request 入参结构体
     * @return CreateSessionResponse
     */
    public CreateSessionResponse createSession(CreateSessionRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_SESSIONS);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateSessionResponse.class);
    }

    /**
     * deleteAgent
     * 
     * @param request 入参结构体
     * @return DeleteAgentResponse
     */
    public DeleteAgentResponse deleteAgent(DeleteAgentRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_DELETE);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DeleteAgentResponse.class);
    }

    /**
     * deleteConversation
     * 
     * @param request 入参结构体
     * @return DeleteConversationResponse
     */
    public DeleteConversationResponse deleteConversation(DeleteConversationRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_SESSIONS, CONSTANT_DELETE);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DeleteConversationResponse.class);
    }

    /**
     * deleteFile
     * 
     * @param request 入参结构体
     * @return DeleteFileResponse
     */
    public DeleteFileResponse deleteFile(DeleteFileRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_FILES, CONSTANT_DELETE);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DeleteFileResponse.class);
    }

    /**
     * deleteMcp
     * 
     * @param request 入参结构体
     * @return DeleteMcpResponse
     */
    public DeleteMcpResponse deleteMcp(DeleteMcpRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_MCPS, CONSTANT_DELETE);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DeleteMcpResponse.class);
    }

    /**
     * deleteModelService
     * 
     * @param request 入参结构体
     * @return DeleteModelServiceResponse
     */
    public DeleteModelServiceResponse deleteModelService(DeleteModelServiceRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_DELETE_MODEL_SERVICE);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DeleteModelServiceResponse.class);
    }

    /**
     * downloadFile
     * 
     * @param request 入参结构体
     */
    public void downloadFile(DownloadFileRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_FILES, CONSTANT_DOWNLOAD);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * queryASingleChatRecord
     * 
     * @param request 入参结构体
     * @return QueryASingleChatRecordResponse
     */
    public QueryASingleChatRecordResponse queryASingleChatRecord(QueryASingleChatRecordRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_SESSIONS, CONSTANT_MESSAGES, CONSTANT_GET);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, QueryASingleChatRecordResponse.class);
    }

    /**
     * queryASingleSession
     * 
     * @param request 入参结构体
     * @return QueryASingleSessionResponse
     */
    public QueryASingleSessionResponse queryASingleSession(QueryASingleSessionRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_SESSIONS, CONSTANT_GET);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, QueryASingleSessionResponse.class);
    }

    /**
     * queryAgentDetails
     * 
     * @param request 入参结构体
     * @return QueryAgentDetailsResponse
     */
    public QueryAgentDetailsResponse queryAgentDetails(QueryAgentDetailsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_GET);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, QueryAgentDetailsResponse.class);
    }

    /**
     * queryAgentList
     * 
     * @param request 入参结构体
     * @return QueryAgentListResponse
     */
    public QueryAgentListResponse queryAgentList(QueryAgentListRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_LIST);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, QueryAgentListResponse.class);
    }

    /**
     * queryChatHistoryList
     * 
     * @param request 入参结构体
     * @return QueryChatHistoryListResponse
     */
    public QueryChatHistoryListResponse queryChatHistoryList(QueryChatHistoryListRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_SESSIONS, CONSTANT_MESSAGES, CONSTANT_LIST);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, QueryChatHistoryListResponse.class);
    }

    /**
     * queryFileList
     * 
     * @param request 入参结构体
     * @return QueryFileListResponse
     */
    public QueryFileListResponse queryFileList(QueryFileListRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_FILES, CONSTANT_LIST);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, QueryFileListResponse.class);
    }

    /**
     * queryMcpDetails
     * 
     * @param request 入参结构体
     * @return QueryMcpDetailsResponse
     */
    public QueryMcpDetailsResponse queryMcpDetails(QueryMcpDetailsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_MCPS, CONSTANT_GET);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, QueryMcpDetailsResponse.class);
    }

    /**
     * queryMcpList
     * 
     * @param request 入参结构体
     * @return QueryMcpListResponse
     */
    public QueryMcpListResponse queryMcpList(QueryMcpListRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_MCPS, CONSTANT_LIST);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, QueryMcpListResponse.class);
    }

    /**
     * queryMcpToolList
     * 
     * @param request 入参结构体
     * @return QueryMcpToolListResponse
     */
    public QueryMcpToolListResponse queryMcpToolList(QueryMcpToolListRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_MCPS, CONSTANT_TOOLS, CONSTANT_LIST);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, QueryMcpToolListResponse.class);
    }

    /**
     * queryModelList
     * 
     * @param request 入参结构体
     * @return QueryModelListResponse
     */
    public QueryModelListResponse queryModelList(QueryModelListRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_MODELS, CONSTANT_LIST);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, QueryModelListResponse.class);
    }

    /**
     * querySessionList
     * 
     * @param request 入参结构体
     * @return QuerySessionListResponse
     */
    public QuerySessionListResponse querySessionList(QuerySessionListRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_SESSIONS, CONSTANT_LIST);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, QuerySessionListResponse.class);
    }

    /**
     * subscribeSessionEvents
     * 
     * @param request 入参结构体
     * @return SubscribeSessionEventsResponse
     */
    public SubscribeSessionEventsResponse subscribeSessionEvents(SubscribeSessionEventsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_SESSIONS, CONSTANT_EVENTS);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, SubscribeSessionEventsResponse.class);
    }

    /**
     * synchronizeMessageSending
     * 
     * @param request 入参结构体
     * @return SynchronizeMessageSendingResponse
     */
    public SynchronizeMessageSendingResponse synchronizeMessageSending(SynchronizeMessageSendingRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_SESSIONS, CONSTANT_MESSAGE);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, SynchronizeMessageSendingResponse.class);
    }

    /**
     * updateAgent
     * 
     * @param request 入参结构体
     * @return UpdateAgentResponse
     */
    public UpdateAgentResponse updateAgent(UpdateAgentRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_UPDATE);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, UpdateAgentResponse.class);
    }

    /**
     * updateMcp
     * 
     * @param request 入参结构体
     * @return UpdateMcpResponse
     */
    public UpdateMcpResponse updateMcp(UpdateMcpRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_MCPS, CONSTANT_UPDATE);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, UpdateMcpResponse.class);
    }

    /**
     * updateModelService
     * 
     * @param request 入参结构体
     * @return UpdateModelServiceResponse
     */
    public UpdateModelServiceResponse updateModelService(UpdateModelServiceRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_UPDATE_MODEL_SERVICE);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, UpdateModelServiceResponse.class);
    }

    /**
     * uploadFile
     * 
     * @param request 入参结构体
     * @return UploadFileResponse
     */
    public UploadFileResponse uploadFile(UploadFileRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_AGENTS, CONSTANT_FILES, CONSTANT_UPLOAD);
        if (request.get_file() != null) {
            RequestBodyUtils.fillPayloadAsStream(internalRequest, request.get_file());
        }
        return invokeHttpClient(internalRequest, UploadFileResponse.class);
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
