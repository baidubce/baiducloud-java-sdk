package com.baidubce.cfc;

import com.baidubce.AbstractBceClient;
import com.baidubce.http.handler.HttpResponseHandler;
import com.baidubce.http.handler.BceErrorResponseHandler;
import com.baidubce.http.handler.BceJsonResponseHandler;
import com.baidubce.http.handler.BceMetadataResponseHandler;
import com.baidubce.http.handler.BceStreamResponseHandler;
import com.baidubce.BceClientConfiguration;
import com.baidubce.internal.InternalRequest;
import com.baidubce.http.HttpMethodName;
import com.baidubce.model.AbstractBceRequest;
import com.baidubce.auth.SignOptions;
import com.baidubce.util.RequestBodyUtils;
import java.util.Arrays;
import java.util.HashSet;
import com.baidubce.common.BaseBceRequest;
import com.baidubce.common.BaseBceResponse;

import com.baidubce.cfc.models.CreateAliasRequest;
import com.baidubce.cfc.models.CreateEventSourceMappingRequest;
import com.baidubce.cfc.models.DeleteEventSourceMappingRequest;
import com.baidubce.cfc.models.EventSourceMapping;
import com.baidubce.cfc.models.GetEventSourceMappingRequest;
import com.baidubce.cfc.models.ListEventSourceMappingsRequest;
import com.baidubce.cfc.models.ListEventSourceMappingsResponse;
import com.baidubce.cfc.models.UpdateEventSourceMappingRequest;
import com.baidubce.cfc.models.CreateAliasResponse;
import com.baidubce.cfc.models.CreateFunctionRequest;
import com.baidubce.cfc.models.CreateTriggerRequest;
import com.baidubce.cfc.models.CreateTriggerResponse;
import com.baidubce.cfc.models.CreateFlowRequest;
import com.baidubce.cfc.models.CreateFlowResponse;
import com.baidubce.cfc.models.DeleteAliasRequest;
import com.baidubce.cfc.models.DeleteFunctionRequest;
import com.baidubce.cfc.models.DeleteReservedConcurrencyRequest;
import com.baidubce.cfc.models.DeleteTriggerRequest;
import com.baidubce.cfc.models.DeleteWorkflowRequest;
import com.baidubce.cfc.models.DescribeExecutionRequest;
import com.baidubce.cfc.models.DescribeExecutionResponse;
import com.baidubce.cfc.models.DescribeFlowRequest;
import com.baidubce.cfc.models.DescribeFlowResponse;
import com.baidubce.cfc.models.InvocationsRequest;
import com.baidubce.cfc.models.InvocationsResponse;
import com.baidubce.cfc.models.FunctionConfiguration;
import com.baidubce.cfc.models.GetAliasRequest;
import com.baidubce.cfc.models.GetAliasResponse;
import com.baidubce.cfc.models.GetFunctionConfigurationRequest;
import com.baidubce.cfc.models.GetFunctionRequest;
import com.baidubce.cfc.models.GetFunctionResponse;
import com.baidubce.cfc.models.ListAliasesRequest;
import com.baidubce.cfc.models.ListAliasesResponse;
import com.baidubce.cfc.models.ListExecutionsRequest;
import com.baidubce.cfc.models.ListExecutionsResponse;
import com.baidubce.cfc.models.ListFunctionsRequest;
import com.baidubce.cfc.models.ListFunctionsResponse;
import com.baidubce.cfc.models.ListTriggersRequest;
import com.baidubce.cfc.models.ListTriggersResponse;
import com.baidubce.cfc.models.ListVersionsByFunctionRequest;
import com.baidubce.cfc.models.ListVersionsByFunctionResponse;
import com.baidubce.cfc.models.PublishVersionRequest;
import com.baidubce.cfc.models.PublishVersionResponse;
import com.baidubce.cfc.models.GetExecutionHistoryRequest;
import com.baidubce.cfc.models.GetExecutionHistoryResponse;
import com.baidubce.cfc.models.SetReservedConcurrencyRequest;
import com.baidubce.cfc.models.StartExecutionRequest;
import com.baidubce.cfc.models.StartExecutionResponse;
import com.baidubce.cfc.models.StopExecutionRequest;
import com.baidubce.cfc.models.StopExecutionResponse;
import com.baidubce.cfc.models.UpdateAliasRequest;
import com.baidubce.cfc.models.UpdateAliasResponse;
import com.baidubce.cfc.models.UpdateFunctionCodeRequest;
import com.baidubce.cfc.models.UpdateFunctionConfigRequest;
import com.baidubce.cfc.models.UpdateTriggerRequest;
import com.baidubce.cfc.models.UpdateTriggerResponse;
import com.baidubce.cfc.models.UpdateFlowRequest;
import com.baidubce.cfc.models.UpdateFlowResponse;
import com.baidubce.cfc.models.ListFlowResponse;

public class CfcClient extends AbstractBceClient {

    private static final String[] HEADERS_TO_SIGN = {"host", "x-bce-date"};

    private static final String CONSTANT_V1 = "v1";
    private static final String CONSTANT_RELATION = "relation";
    private static final String CONSTANT_FUNCTIONS = "functions";
    private static final String CONSTANT_CONFIGURATION = "configuration";
    private static final String CONSTANT_EXECUTION = "execution";
    private static final String CONSTANT_START = "start";
    private static final String CONSTANT_ALIASES = "aliases";
    private static final String CONSTANT_FLOW = "flow";
    private static final String CONSTANT_FLOWS = "flows";
    private static final String CONSTANT_CONCURRENCY = "concurrency";
    private static final String CONSTANT_VERSIONS = "versions";
    private static final String CONSTANT_STOP = "stop";
    private static final String CONSTANT_EXECUTIONS = "executions";
    private static final String CONSTANT_CODE = "code";
    private static final String CONSTANT_HISTORY = "history";
    private static final String CONSTANT_INVOCATIONS = "invocations";

    /**
    * Responsible for handling httpResponses from all service calls.
    */
    private static final HttpResponseHandler[] CLIENT_HANDLERS =
            new HttpResponseHandler[]{new BceMetadataResponseHandler(), new BceErrorResponseHandler(), new BceJsonResponseHandler()};

    public CfcClient() {
        this(new BceClientConfiguration());
    }

    /**
    * Constructs a new InstanceClient to invoke service methods on eip instance.
    *
    * @param clientConfiguration The BCE client configuration options.
    */
    public CfcClient(BceClientConfiguration clientConfiguration) {
        super(clientConfiguration, CLIENT_HANDLERS);
    }

    /**
     * createAlias
     * 
     * @param request 入参结构体
     * @return CreateAliasResponse
     */
    public CreateAliasResponse createAlias(CreateAliasRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_FUNCTIONS, request.getFunctionName(), CONSTANT_ALIASES);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateAliasResponse.class);
    }

    /**
     * createFunction
     * 
     * @param request 入参结构体
     * @return function configuration
     */
    public FunctionConfiguration createFunction(CreateFunctionRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_FUNCTIONS);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, FunctionConfiguration.class);
    }

    /**
     * createTrigger
     * 
     * @param request 入参结构体
     * @return CreateTriggerResponse
     */
    public CreateTriggerResponse createTrigger(CreateTriggerRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_RELATION);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateTriggerResponse.class);
    }


    /** Creates an event source mapping. */
    public EventSourceMapping createEventSourceMapping(CreateEventSourceMappingRequest request) {
        InternalRequest internalRequest = this.createRequest(
                request, HttpMethodName.POST, CONSTANT_V1, "event-source-mappings");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, EventSourceMapping.class);
    }

    /** Gets an event source mapping by UUID. */
    public EventSourceMapping getEventSourceMapping(GetEventSourceMappingRequest request) {
        InternalRequest internalRequest = this.createRequest(
                request, HttpMethodName.GET, CONSTANT_V1, "event-source-mappings", request.getUuid());
        return invokeHttpClient(internalRequest, EventSourceMapping.class);
    }

    /** Lists event source mappings, optionally filtered by function. */
    public ListEventSourceMappingsResponse listEventSourceMappings(ListEventSourceMappingsRequest request) {
        InternalRequest internalRequest = this.createRequest(
                request, HttpMethodName.GET, CONSTANT_V1, "event-source-mappings");
        if (request.getFunctionName() != null) {
            internalRequest.addParameter("FunctionName", request.getFunctionName());
        }
        if (request.getMarker() != null) {
            internalRequest.addParameter("Marker", request.getMarker());
        }
        if (request.getMaxItems() != null) {
            internalRequest.addParameter("MaxItems", request.getMaxItems().toString());
        }
        return invokeHttpClient(internalRequest, ListEventSourceMappingsResponse.class);
    }

    /** Updates an event source mapping by UUID. */
    public EventSourceMapping updateEventSourceMapping(UpdateEventSourceMappingRequest request) {
        InternalRequest internalRequest = this.createRequest(
                request, HttpMethodName.PUT, CONSTANT_V1, "event-source-mappings", request.getUuid());
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, EventSourceMapping.class);
    }

    /** Deletes an event source mapping by UUID. */
    public void deleteEventSourceMapping(DeleteEventSourceMappingRequest request) {
        InternalRequest internalRequest = this.createRequest(
                request, HttpMethodName.DELETE, CONSTANT_V1, "event-source-mappings", request.getUuid());
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * createFlow
     * 
     * @param request 入参结构体
     * @return CreateFlowResponse
     */
    public CreateFlowResponse createFlow(CreateFlowRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_FLOW);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateFlowResponse.class);
    }

    /**
     * deleteAlias
     * 
     * @param request 入参结构体
     */
    public void deleteAlias(DeleteAliasRequest request) {
        InternalRequest internalRequest =
                this.createRequest(request, HttpMethodName.DELETE, CONSTANT_V1, CONSTANT_FUNCTIONS, request.getFunctionName(), CONSTANT_ALIASES, request.getAliasName());
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * deleteFunction
     * 
     * @param request 入参结构体
     */
    public void deleteFunction(DeleteFunctionRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.DELETE, CONSTANT_V1, CONSTANT_FUNCTIONS, request.getFunctionName());
        if (request.getQualifier() != null) {
            internalRequest.addParameter("Qualifier", request.getQualifier());
        }
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * deleteReservedConcurrency
     * 
     * @param request 入参结构体
     */
    public void deleteReservedConcurrency(DeleteReservedConcurrencyRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.DELETE, CONSTANT_V1, CONSTANT_FUNCTIONS, request.getFunctionName(), CONSTANT_CONCURRENCY);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * deleteTrigger
     * 
     * @param request 入参结构体
     */
    public void deleteTrigger(DeleteTriggerRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.DELETE, CONSTANT_V1, CONSTANT_RELATION);
        if (request.getTarget() != null) {
            internalRequest.addParameter("Target", request.getTarget());
        }
        if (request.getSource() != null) {
            internalRequest.addParameter("Source", request.getSource());
        }
        if (request.getRelationId() != null) {
            internalRequest.addParameter("RelationId", request.getRelationId());
        }
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * deleteWorkflow
     * 
     * @param request 入参结构体
     */
    public void deleteWorkflow(DeleteWorkflowRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.DELETE, CONSTANT_V1, CONSTANT_FLOW);
        if (request.getFlowName() != null) {
            internalRequest.addParameter("flowName", request.getFlowName());
        }
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * describeExecution
     * 
     * @param request 入参结构体
     * @return DescribeExecutionResponse
     */
    public DescribeExecutionResponse describeExecution(DescribeExecutionRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, CONSTANT_V1, CONSTANT_EXECUTION);
        if (request.getFlowName() != null) {
            internalRequest.addParameter("flowName", request.getFlowName());
        }
        if (request.getExecutionName() != null) {
            internalRequest.addParameter("executionName", request.getExecutionName());
        }
        return invokeHttpClient(internalRequest, DescribeExecutionResponse.class);
    }

    /**
     * describeFlow
     * 
     * @param request 入参结构体
     * @return DescribeFlowResponse
     */
    public DescribeFlowResponse describeFlow(DescribeFlowRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, CONSTANT_V1, CONSTANT_FLOW);
        if (request.getFlowName() != null) {
            internalRequest.addParameter("flowName", request.getFlowName());
        }
        return invokeHttpClient(internalRequest, DescribeFlowResponse.class);
    }

    /**
     * invocations
     * 
     * @param request 入参结构体
     * @return raw invocation response; the caller must close it after consuming the content stream
     */
    public InvocationsResponse invocations(InvocationsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_FUNCTIONS, request.getFunctionName(), CONSTANT_INVOCATIONS);
        if (request.getInvocationType() != null) {
            internalRequest.addParameter("InvocationType", request.getInvocationType());
        }
        if (request.getLogType() != null) {
            internalRequest.addParameter("LogType", request.getLogType());
        }
        if (request.getQualifier() != null) {
            internalRequest.addParameter("Qualifier", request.getQualifier());
        }
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        HttpResponseHandler[] streamHandlers = new HttpResponseHandler[]{new BceMetadataResponseHandler(),
                new BceErrorResponseHandler(), new BceStreamResponseHandler()};
        return invokeHttpClient(internalRequest, InvocationsResponse.class, streamHandlers);
    }

    /**
     * getAlias
     * 
     * @param request 入参结构体
     * @return GetAliasResponse
     */
    public GetAliasResponse getAlias(GetAliasRequest request) {
        InternalRequest internalRequest =
                this.createRequest(request, HttpMethodName.GET, CONSTANT_V1, CONSTANT_FUNCTIONS, request.getFunctionName(), CONSTANT_ALIASES, request.getAliasName());
        return invokeHttpClient(internalRequest, GetAliasResponse.class);
    }

    /**
     * getFunction
     * 
     * @param request 入参结构体
     * @return function code location and configuration
     */
    public GetFunctionResponse getFunction(GetFunctionRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, CONSTANT_V1, CONSTANT_FUNCTIONS, request.getFunctionName());
        if (request.getQualifier() != null) {
            internalRequest.addParameter("Qualifier", request.getQualifier());
        }
        return invokeHttpClient(internalRequest, GetFunctionResponse.class);
    }

    /**
     * getFunctionConfiguration
     * 
     * @param request 入参结构体
     * @return function configuration
     */
    public FunctionConfiguration getFunctionConfiguration(GetFunctionConfigurationRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, CONSTANT_V1, CONSTANT_FUNCTIONS, request.getFunctionName(), CONSTANT_CONFIGURATION);
        if (request.getQualifier() != null) {
            internalRequest.addParameter("Qualifier", request.getQualifier());
        }
        return invokeHttpClient(internalRequest, FunctionConfiguration.class);
    }

    /**
     * listAliases
     * 
     * @param request 入参结构体
     * @return ListAliasesResponse
     */
    public ListAliasesResponse listAliases(ListAliasesRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, CONSTANT_V1, CONSTANT_FUNCTIONS, request.getFunctionName(), CONSTANT_ALIASES);
        if (request.getFunctionVersion() != null) {
            internalRequest.addParameter("FunctionVersion", request.getFunctionVersion());
        }
        if (request.getMarker() != null) {
            internalRequest.addParameter("Marker", String.valueOf(request.getMarker()));
        }
        if (request.getMaxItems() != null) {
            internalRequest.addParameter("MaxItems", String.valueOf(request.getMaxItems()));
        }
        return invokeHttpClient(internalRequest, ListAliasesResponse.class);
    }

    /**
     * listExecutions
     * 
     * @param request 入参结构体
     * @return ListExecutionsResponse
     */
    public ListExecutionsResponse listExecutions(ListExecutionsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, CONSTANT_V1, CONSTANT_EXECUTIONS);
        if (request.getFlowName() != null) {
            internalRequest.addParameter("flowName", request.getFlowName());
        }
        return invokeHttpClient(internalRequest, ListExecutionsResponse.class);
    }

    /**
     * listFunctions
     * 
     * @param request 入参结构体
     * @return ListFunctionsResponse
     */
    public ListFunctionsResponse listFunctions(ListFunctionsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, CONSTANT_V1, CONSTANT_FUNCTIONS);
        if (request.getFunctionVersion() != null) {
            internalRequest.addParameter("FunctionVersion", request.getFunctionVersion());
        }
        if (request.getMarker() != null) {
            internalRequest.addParameter("Marker", String.valueOf(request.getMarker()));
        }
        if (request.getMaxItems() != null) {
            internalRequest.addParameter("MaxItems", String.valueOf(request.getMaxItems()));
        }
        return invokeHttpClient(internalRequest, ListFunctionsResponse.class);
    }

    /**
     * listTriggers
     * 
     * @param request 入参结构体
     * @return ListTriggersResponse
     */
    public ListTriggersResponse listTriggers(ListTriggersRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, CONSTANT_V1, CONSTANT_RELATION);
        if (request.getFunctionBrn() != null) {
            internalRequest.addParameter("FunctionBrn", request.getFunctionBrn());
        }
        return invokeHttpClient(internalRequest, ListTriggersResponse.class);
    }

    /**
     * listVersionsByFunction
     * 
     * @param request 入参结构体
     * @return ListVersionsByFunctionResponse
     */
    public ListVersionsByFunctionResponse listVersionsByFunction(ListVersionsByFunctionRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, CONSTANT_V1, CONSTANT_FUNCTIONS, request.getFunctionName(), CONSTANT_VERSIONS);
        if (request.getMarker() != null) {
            internalRequest.addParameter("Marker", String.valueOf(request.getMarker()));
        }
        if (request.getMaxItems() != null) {
            internalRequest.addParameter("MaxItems", String.valueOf(request.getMaxItems()));
        }
        return invokeHttpClient(internalRequest, ListVersionsByFunctionResponse.class);
    }

    /**
     * publishVersion
     * 
     * @param request 入参结构体
     * @return PublishVersionResponse
     */
    public PublishVersionResponse publishVersion(PublishVersionRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_FUNCTIONS, request.getFunctionName(), CONSTANT_VERSIONS);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, PublishVersionResponse.class);
    }

    /**
     * getExecutionHistory
     * 
     * @param request 入参结构体
     * @return GetExecutionHistoryResponse
     */
    public GetExecutionHistoryResponse getExecutionHistory(GetExecutionHistoryRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.GET, CONSTANT_V1, CONSTANT_EXECUTION, CONSTANT_HISTORY);
        if (request.getFlowName() != null) {
            internalRequest.addParameter("flowName", request.getFlowName());
        }
        if (request.getExecutionName() != null) {
            internalRequest.addParameter("executionName", request.getExecutionName());
        }
        if (request.getLimit() != null) {
            internalRequest.addParameter("limit", String.valueOf(request.getLimit()));
        }
        return invokeHttpClient(internalRequest, GetExecutionHistoryResponse.class);
    }

    /**
     * setReservedConcurrency
     * 
     * @param request 入参结构体
     */
    public void setReservedConcurrency(SetReservedConcurrencyRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, CONSTANT_V1, CONSTANT_FUNCTIONS, request.getFunctionName(), CONSTANT_CONCURRENCY);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        invokeHttpClient(internalRequest, BaseBceResponse.class);
    }

    /**
     * startExecution
     * 
     * @param request 入参结构体
     * @return StartExecutionResponse
     */
    public StartExecutionResponse startExecution(StartExecutionRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_EXECUTION, CONSTANT_START);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, StartExecutionResponse.class);
    }

    /**
     * stopExecution
     * 
     * @param request 入参结构体
     * @return StopExecutionResponse
     */
    public StopExecutionResponse stopExecution(StopExecutionRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_EXECUTION, CONSTANT_STOP);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, StopExecutionResponse.class);
    }

    /**
     * updateAlias
     * 
     * @param request 入参结构体
     * @return UpdateAliasResponse
     */
    public UpdateAliasResponse updateAlias(UpdateAliasRequest request) {
        InternalRequest internalRequest =
                this.createRequest(request, HttpMethodName.PUT, CONSTANT_V1, CONSTANT_FUNCTIONS, request.getFunctionName(), CONSTANT_ALIASES, request.getAliasName());
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, UpdateAliasResponse.class);
    }

    /**
     * updateFunctionCode
     * 
     * @param request 入参结构体
     * @return function configuration
     */
    public FunctionConfiguration updateFunctionCode(UpdateFunctionCodeRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, CONSTANT_V1, CONSTANT_FUNCTIONS, request.getFunctionName(), CONSTANT_CODE);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, FunctionConfiguration.class);
    }

    /**
     * updateFunctionConfig
     * 
     * @param request 入参结构体
     * @return function configuration
     */
    public FunctionConfiguration updateFunctionConfig(UpdateFunctionConfigRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, CONSTANT_V1, CONSTANT_FUNCTIONS, request.getFunctionName(), CONSTANT_CONFIGURATION);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, FunctionConfiguration.class);
    }

    /**
     * updateTrigger
     * 
     * @param request 入参结构体
     * @return UpdateTriggerResponse
     */
    public UpdateTriggerResponse updateTrigger(UpdateTriggerRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, CONSTANT_V1, CONSTANT_RELATION);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, UpdateTriggerResponse.class);
    }

    /**
     * updateFlow
     * 
     * @param request 入参结构体
     * @return UpdateFlowResponse
     */
    public UpdateFlowResponse updateFlow(UpdateFlowRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.PUT, CONSTANT_V1, CONSTANT_FLOW);
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, UpdateFlowResponse.class);
    }

    /**
     * listFlow
     * 
     * @return ListFlowResponse
     */
    public ListFlowResponse listFlow() {
        InternalRequest internalRequest = this.createRequest(new BaseBceRequest(), HttpMethodName.GET, CONSTANT_V1, CONSTANT_FLOWS);
        return invokeHttpClient(internalRequest, ListFlowResponse.class);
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
