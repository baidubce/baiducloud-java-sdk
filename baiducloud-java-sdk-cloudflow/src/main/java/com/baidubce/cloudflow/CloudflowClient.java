package com.baidubce.cloudflow;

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
import com.baidubce.common.BaseBceRequest;

import com.baidubce.cloudflow.models.CreateMigrationFromListRequest;
import com.baidubce.cloudflow.models.CreateMigrationFromListResponse;
import com.baidubce.cloudflow.models.CreateMigrationTaskRequest;
import com.baidubce.cloudflow.models.CreateMigrationTaskResponse;
import com.baidubce.cloudflow.models.DeleteMigrationTaskRequest;
import com.baidubce.cloudflow.models.DeleteMigrationTaskResponse;
import com.baidubce.cloudflow.models.GetMigrationResultRequest;
import com.baidubce.cloudflow.models.GetMigrationResultResponse;
import com.baidubce.cloudflow.models.GetMigrationTaskRequest;
import com.baidubce.cloudflow.models.GetMigrationTaskResponse;
import com.baidubce.cloudflow.models.ListAgentsResponse;
import com.baidubce.cloudflow.models.ListMigrationTasksSimpleResponse;
import com.baidubce.cloudflow.models.PauseMigrationTaskRequest;
import com.baidubce.cloudflow.models.PauseMigrationTaskResponse;
import com.baidubce.cloudflow.models.ResumeMigrationTaskRequest;
import com.baidubce.cloudflow.models.ResumeMigrationTaskResponse;
import com.baidubce.cloudflow.models.RetryMigrationTaskRequest;
import com.baidubce.cloudflow.models.RetryMigrationTaskResponse;

public class CloudflowClient extends AbstractBceClient {

    private static final String[] HEADERS_TO_SIGN = {"host", "x-bce-date"};

    private static final String CONSTANT_V1 = "v1";

    /**
    * Responsible for handling httpResponses from all service calls.
    */
    private static final HttpResponseHandler[] CLIENT_HANDLERS =
            new HttpResponseHandler[]{new BceMetadataResponseHandler(), new BceErrorResponseHandler(), new BceJsonResponseHandler()};

    public CloudflowClient() {
        this(new BceClientConfiguration());
    }

    /**
    * Constructs a new InstanceClient to invoke service methods on eip instance.
    *
    * @param clientConfiguration The BCE client configuration options.
    */
    public CloudflowClient(BceClientConfiguration clientConfiguration) {
        super(clientConfiguration, CLIENT_HANDLERS);
    }

    /**
     * createMigrationFromList
     * 
     * @param request 入参结构体
     * @return CreateMigrationFromListResponse
     */
    public CreateMigrationFromListResponse createMigrationFromList(CreateMigrationFromListRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1);
        internalRequest.addParameter("migrationFromList", null);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateMigrationFromListResponse.class);
    }

    /**
     * createMigrationTask
     * 
     * @param request 入参结构体
     * @return CreateMigrationTaskResponse
     */
    public CreateMigrationTaskResponse createMigrationTask(CreateMigrationTaskRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1);
        internalRequest.addParameter("migration", null);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateMigrationTaskResponse.class);
    }

    /**
     * deleteMigrationTask
     * 
     * @param request 入参结构体
     * @return DeleteMigrationTaskResponse
     */
    public DeleteMigrationTaskResponse deleteMigrationTask(DeleteMigrationTaskRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.DELETE, CONSTANT_V1);
        internalRequest.addParameter("migration", null);
        if (request.getTaskID() != null) {
            internalRequest.addParameter("taskID", request.getTaskID());
        }
        return invokeHttpClient(internalRequest, DeleteMigrationTaskResponse.class);
    }

    /**
     * getMigrationResult
     * 
     * @param request 入参结构体
     * @return GetMigrationResultResponse
     */
    public GetMigrationResultResponse getMigrationResult(GetMigrationResultRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, CONSTANT_V1);
        internalRequest.addParameter("resultMigration", null);
        if (request.getTaskID() != null) {
            internalRequest.addParameter("taskID", request.getTaskID());
        }
        return invokeHttpClient(internalRequest, GetMigrationResultResponse.class);
    }

    /**
     * getMigrationTask
     * 
     * @param request 入参结构体
     * @return GetMigrationTaskResponse
     */
    public GetMigrationTaskResponse getMigrationTask(GetMigrationTaskRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, CONSTANT_V1);
        internalRequest.addParameter("migration", null);
        if (request.getTaskID() != null) {
            internalRequest.addParameter("taskID", request.getTaskID());
        }
        return invokeHttpClient(internalRequest, GetMigrationTaskResponse.class);
    }

    /**
     * listAgents
     * 
     * @return ListAgentsResponse
     */
    public ListAgentsResponse listAgents() {
        InternalRequest internalRequest = this.createRequest(new BaseBceRequest(), HttpMethodName.GET, CONSTANT_V1);
        internalRequest.addParameter("agentList", null);
        return invokeHttpClient(internalRequest, ListAgentsResponse.class);
    }

    /**
     * listMigrationTasksSimple
     * 
     * @return ListMigrationTasksSimpleResponse
     */
    public ListMigrationTasksSimpleResponse listMigrationTasksSimple() {
        InternalRequest internalRequest = this.createRequest(new BaseBceRequest(), HttpMethodName.GET, CONSTANT_V1);
        internalRequest.addParameter("migrationList", null);
        return invokeHttpClient(internalRequest, ListMigrationTasksSimpleResponse.class);
    }

    /**
     * pauseMigrationTask
     * 
     * @param request 入参结构体
     * @return PauseMigrationTaskResponse
     */
    public PauseMigrationTaskResponse pauseMigrationTask(PauseMigrationTaskRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1);
        internalRequest.addParameter("pauseMigration", null);
        if (request.getTaskID() != null) {
            internalRequest.addParameter("taskID", request.getTaskID());
        }
        return invokeHttpClient(internalRequest, PauseMigrationTaskResponse.class);
    }

    /**
     * resumeMigrationTask
     * 
     * @param request 入参结构体
     * @return ResumeMigrationTaskResponse
     */
    public ResumeMigrationTaskResponse resumeMigrationTask(ResumeMigrationTaskRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1);
        internalRequest.addParameter("resumeMigration", null);
        if (request.getTaskID() != null) {
            internalRequest.addParameter("taskID", request.getTaskID());
        }
        return invokeHttpClient(internalRequest, ResumeMigrationTaskResponse.class);
    }

    /**
     * retryMigrationTask
     * 
     * @param request 入参结构体
     * @return RetryMigrationTaskResponse
     */
    public RetryMigrationTaskResponse retryMigrationTask(RetryMigrationTaskRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1);
        internalRequest.addParameter("retryMigration", null);
        if (request.getTaskID() != null) {
            internalRequest.addParameter("taskID", request.getTaskID());
        }
        return invokeHttpClient(internalRequest, RetryMigrationTaskResponse.class);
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
