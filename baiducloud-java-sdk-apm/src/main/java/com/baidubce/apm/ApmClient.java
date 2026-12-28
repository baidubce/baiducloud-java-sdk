package com.baidubce.apm;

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

import com.baidubce.apm.models.AddAnnotationQueueItemsRequest;
import com.baidubce.apm.models.AddAnnotationQueueItemsResponse;
import com.baidubce.apm.models.ApmCreateAlarmPolicyRequest;
import com.baidubce.apm.models.ApmCreateAlarmPolicyResponse;
import com.baidubce.apm.models.ApmDeleteAlarmPolicyRequest;
import com.baidubce.apm.models.ApmDeleteAlarmPolicyResponse;
import com.baidubce.apm.models.ApmDescribeAlarmMetricsRequest;
import com.baidubce.apm.models.ApmDescribeAlarmMetricsResponse;
import com.baidubce.apm.models.ApmDescribeAlarmPoliciesRequest;
import com.baidubce.apm.models.ApmDescribeAlarmPoliciesResponse;
import com.baidubce.apm.models.ApmDescribeAlarmPolicyRequest;
import com.baidubce.apm.models.ApmDescribeAlarmPolicyResponse;
import com.baidubce.apm.models.ApmDescribeAlarmRequest;
import com.baidubce.apm.models.ApmDescribeAlarmResponse;
import com.baidubce.apm.models.ApmDescribeAlarmsRequest;
import com.baidubce.apm.models.ApmDescribeAlarmsResponse;
import com.baidubce.apm.models.ApmExportAlarmPoliciesRequest;
import com.baidubce.apm.models.ApmExportAlarmPoliciesResponse;
import com.baidubce.apm.models.ApmUpdateAlarmPolicyActionRequest;
import com.baidubce.apm.models.ApmUpdateAlarmPolicyActionResponse;
import com.baidubce.apm.models.ApmUpdateAlarmPolicyRequest;
import com.baidubce.apm.models.ApmUpdateAlarmPolicyResponse;
import com.baidubce.apm.models.ApmUpdateAlarmPolicyStateRequest;
import com.baidubce.apm.models.ApmUpdateAlarmPolicyStateResponse;
import com.baidubce.apm.models.BindServiceTagRequest;
import com.baidubce.apm.models.BindServiceTagResponse;
import com.baidubce.apm.models.CompareExperimentResultsRequest;
import com.baidubce.apm.models.CompareExperimentResultsResponse;
import com.baidubce.apm.models.CopyDatasetRecordsRequest;
import com.baidubce.apm.models.CopyDatasetRecordsResponse;
import com.baidubce.apm.models.CreateAgentApiRequest;
import com.baidubce.apm.models.CreateAgentApiResponse;
import com.baidubce.apm.models.CreateAnnotationQueueRequest;
import com.baidubce.apm.models.CreateAnnotationQueueResponse;
import com.baidubce.apm.models.CreateDatasetRecordsRequest;
import com.baidubce.apm.models.CreateDatasetRecordsResponse;
import com.baidubce.apm.models.CreateDatasetRequest;
import com.baidubce.apm.models.CreateDatasetResponse;
import com.baidubce.apm.models.CreateEvaluationLLMApiRequest;
import com.baidubce.apm.models.CreateEvaluationLLMApiResponse;
import com.baidubce.apm.models.CreateEvaluationRunRequest;
import com.baidubce.apm.models.CreateEvaluationRunResponse;
import com.baidubce.apm.models.CreateEvaluationStrategyRequest;
import com.baidubce.apm.models.CreateEvaluationStrategyResponse;
import com.baidubce.apm.models.CreateEvaluatorRequest;
import com.baidubce.apm.models.CreateEvaluatorResponse;
import com.baidubce.apm.models.CreateExperimentRunRequest;
import com.baidubce.apm.models.CreateExperimentRunResponse;
import com.baidubce.apm.models.CreateExperimentStrategyRequest;
import com.baidubce.apm.models.CreateExperimentStrategyResponse;
import com.baidubce.apm.models.CreateScoreConfigRequest;
import com.baidubce.apm.models.CreateScoreConfigResponse;
import com.baidubce.apm.models.CreateSkillRequest;
import com.baidubce.apm.models.CreateSkillResponse;
import com.baidubce.apm.models.DeleteAgentApiRequest;
import com.baidubce.apm.models.DeleteAgentApiResponse;
import com.baidubce.apm.models.DeleteAnnotationQueueItemsRequest;
import com.baidubce.apm.models.DeleteAnnotationQueueItemsResponse;
import com.baidubce.apm.models.DeleteAnnotationQueueRequest;
import com.baidubce.apm.models.DeleteAnnotationQueueResponse;
import com.baidubce.apm.models.DeleteDatasetRecordsRequest;
import com.baidubce.apm.models.DeleteDatasetRecordsResponse;
import com.baidubce.apm.models.DeleteDatasetRequest;
import com.baidubce.apm.models.DeleteDatasetResponse;
import com.baidubce.apm.models.DeleteEvaluationLLMApiRequest;
import com.baidubce.apm.models.DeleteEvaluationLLMApiResponse;
import com.baidubce.apm.models.DeleteEvaluationStrategyRequest;
import com.baidubce.apm.models.DeleteEvaluationStrategyResponse;
import com.baidubce.apm.models.DeleteEvaluatorRequest;
import com.baidubce.apm.models.DeleteEvaluatorResponse;
import com.baidubce.apm.models.DeleteExperimentRunsRequest;
import com.baidubce.apm.models.DeleteExperimentRunsResponse;
import com.baidubce.apm.models.DeleteExperimentStrategyRequest;
import com.baidubce.apm.models.DeleteExperimentStrategyResponse;
import com.baidubce.apm.models.DeletePipelinesRequest;
import com.baidubce.apm.models.DeletePipelinesResponse;
import com.baidubce.apm.models.DeleteServicesRequest;
import com.baidubce.apm.models.DeleteServicesResponse;
import com.baidubce.apm.models.DeleteSkillRequest;
import com.baidubce.apm.models.DeleteSkillResponse;
import com.baidubce.apm.models.DescribeAgentApiRequest;
import com.baidubce.apm.models.DescribeAgentApiResponse;
import com.baidubce.apm.models.DescribeAgentApisRequest;
import com.baidubce.apm.models.DescribeAgentApisResponse;
import com.baidubce.apm.models.DescribeAgentMetricDataRequest;
import com.baidubce.apm.models.DescribeAgentMetricDataResponse;
import com.baidubce.apm.models.DescribeAnnotationQueueAnnotatorsRequest;
import com.baidubce.apm.models.DescribeAnnotationQueueAnnotatorsResponse;
import com.baidubce.apm.models.DescribeAnnotationQueueItemsRequest;
import com.baidubce.apm.models.DescribeAnnotationQueueItemsResponse;
import com.baidubce.apm.models.DescribeAnnotationQueueRequest;
import com.baidubce.apm.models.DescribeAnnotationQueueResponse;
import com.baidubce.apm.models.DescribeAnnotationQueuesRequest;
import com.baidubce.apm.models.DescribeAnnotationQueuesResponse;
import com.baidubce.apm.models.DescribeAnnotationRequest;
import com.baidubce.apm.models.DescribeAnnotationResponse;
import com.baidubce.apm.models.DescribeDatasetRecordsRequest;
import com.baidubce.apm.models.DescribeDatasetRecordsResponse;
import com.baidubce.apm.models.DescribeDatasetRequest;
import com.baidubce.apm.models.DescribeDatasetResponse;
import com.baidubce.apm.models.DescribeDatasetsRequest;
import com.baidubce.apm.models.DescribeDatasetsResponse;
import com.baidubce.apm.models.DescribeDatasourceSchemasResponse;
import com.baidubce.apm.models.DescribeDbStatementRequest;
import com.baidubce.apm.models.DescribeDbStatementResponse;
import com.baidubce.apm.models.DescribeDefaultConfigResponse;
import com.baidubce.apm.models.DescribeDimensionValuesRequest;
import com.baidubce.apm.models.DescribeDimensionValuesResponse;
import com.baidubce.apm.models.DescribeEnvResponse;
import com.baidubce.apm.models.DescribeEvaluationLLMApiRequest;
import com.baidubce.apm.models.DescribeEvaluationLLMApiResponse;
import com.baidubce.apm.models.DescribeEvaluationLLMApisRequest;
import com.baidubce.apm.models.DescribeEvaluationLLMApisResponse;
import com.baidubce.apm.models.DescribeEvaluationResultGroupsRequest;
import com.baidubce.apm.models.DescribeEvaluationResultGroupsResponse;
import com.baidubce.apm.models.DescribeEvaluationResultRequest;
import com.baidubce.apm.models.DescribeEvaluationResultResponse;
import com.baidubce.apm.models.DescribeEvaluationResultsRequest;
import com.baidubce.apm.models.DescribeEvaluationResultsResponse;
import com.baidubce.apm.models.DescribeEvaluationRunOverviewRequest;
import com.baidubce.apm.models.DescribeEvaluationRunOverviewResponse;
import com.baidubce.apm.models.DescribeEvaluationRunRequest;
import com.baidubce.apm.models.DescribeEvaluationRunResponse;
import com.baidubce.apm.models.DescribeEvaluationRunsRequest;
import com.baidubce.apm.models.DescribeEvaluationRunsResponse;
import com.baidubce.apm.models.DescribeEvaluationStrategiesRequest;
import com.baidubce.apm.models.DescribeEvaluationStrategiesResponse;
import com.baidubce.apm.models.DescribeEvaluationStrategyRequest;
import com.baidubce.apm.models.DescribeEvaluationStrategyResponse;
import com.baidubce.apm.models.DescribeEvaluatorRequest;
import com.baidubce.apm.models.DescribeEvaluatorResponse;
import com.baidubce.apm.models.DescribeEvaluatorTagsRequest;
import com.baidubce.apm.models.DescribeEvaluatorTagsResponse;
import com.baidubce.apm.models.DescribeEvaluatorsRequest;
import com.baidubce.apm.models.DescribeEvaluatorsResponse;
import com.baidubce.apm.models.DescribeExceptionsRequest;
import com.baidubce.apm.models.DescribeExceptionsResponse;
import com.baidubce.apm.models.DescribeExperimentResultsRequest;
import com.baidubce.apm.models.DescribeExperimentResultsResponse;
import com.baidubce.apm.models.DescribeExperimentResultsStatisticsRequest;
import com.baidubce.apm.models.DescribeExperimentResultsStatisticsResponse;
import com.baidubce.apm.models.DescribeExperimentRunRequest;
import com.baidubce.apm.models.DescribeExperimentRunResponse;
import com.baidubce.apm.models.DescribeExperimentRunsRequest;
import com.baidubce.apm.models.DescribeExperimentRunsResponse;
import com.baidubce.apm.models.DescribeExperimentStrategiesRequest;
import com.baidubce.apm.models.DescribeExperimentStrategiesResponse;
import com.baidubce.apm.models.DescribeExperimentStrategyRequest;
import com.baidubce.apm.models.DescribeExperimentStrategyResponse;
import com.baidubce.apm.models.DescribeExperimentStrategyStatisticsRequest;
import com.baidubce.apm.models.DescribeExperimentStrategyStatisticsResponse;
import com.baidubce.apm.models.DescribeLLMDimensionValuesRequest;
import com.baidubce.apm.models.DescribeLLMDimensionValuesResponse;
import com.baidubce.apm.models.DescribeLLMMetricDataRequest;
import com.baidubce.apm.models.DescribeLLMMetricDataResponse;
import com.baidubce.apm.models.DescribeLLMServicesRequest;
import com.baidubce.apm.models.DescribeLLMServicesResponse;
import com.baidubce.apm.models.DescribeLLMSessionRequest;
import com.baidubce.apm.models.DescribeLLMSessionResponse;
import com.baidubce.apm.models.DescribeLLMSessionTracesRequest;
import com.baidubce.apm.models.DescribeLLMSessionTracesResponse;
import com.baidubce.apm.models.DescribeLLMSessionsRequest;
import com.baidubce.apm.models.DescribeLLMSessionsResponse;
import com.baidubce.apm.models.DescribeLLMSessionsStatisticsRequest;
import com.baidubce.apm.models.DescribeLLMSessionsStatisticsResponse;
import com.baidubce.apm.models.DescribeLLMSpansRequest;
import com.baidubce.apm.models.DescribeLLMSpansResponse;
import com.baidubce.apm.models.DescribeLLMTraceRequest;
import com.baidubce.apm.models.DescribeLLMTraceResponse;
import com.baidubce.apm.models.DescribeLLMTracesRequest;
import com.baidubce.apm.models.DescribeLLMTracesResponse;
import com.baidubce.apm.models.DescribeLLMTracesStatisticsRequest;
import com.baidubce.apm.models.DescribeLLMTracesStatisticsResponse;
import com.baidubce.apm.models.DescribeLLMUsersRequest;
import com.baidubce.apm.models.DescribeLLMUsersResponse;
import com.baidubce.apm.models.DescribeMetricDataRequest;
import com.baidubce.apm.models.DescribeMetricDataResponse;
import com.baidubce.apm.models.DescribePipelineRequest;
import com.baidubce.apm.models.DescribePipelineResponse;
import com.baidubce.apm.models.DescribePipelineStatRequest;
import com.baidubce.apm.models.DescribePipelineStatResponse;
import com.baidubce.apm.models.DescribePipelinesRequest;
import com.baidubce.apm.models.DescribePipelinesResponse;
import com.baidubce.apm.models.DescribeRetentionLimitResponse;
import com.baidubce.apm.models.DescribeScoreConfigRequest;
import com.baidubce.apm.models.DescribeScoreConfigResponse;
import com.baidubce.apm.models.DescribeScoreConfigsRequest;
import com.baidubce.apm.models.DescribeScoreConfigsResponse;
import com.baidubce.apm.models.DescribeServiceConfigRequest;
import com.baidubce.apm.models.DescribeServiceConfigResponse;
import com.baidubce.apm.models.DescribeServicesMetricsRequest;
import com.baidubce.apm.models.DescribeServicesMetricsResponse;
import com.baidubce.apm.models.DescribeServicesNamesRequest;
import com.baidubce.apm.models.DescribeServicesNamesResponse;
import com.baidubce.apm.models.DescribeSkillRequest;
import com.baidubce.apm.models.DescribeSkillResponse;
import com.baidubce.apm.models.DescribeSkillsRequest;
import com.baidubce.apm.models.DescribeSkillsResponse;
import com.baidubce.apm.models.DescribeSpanFieldValuesRequest;
import com.baidubce.apm.models.DescribeSpanFieldValuesResponse;
import com.baidubce.apm.models.DescribeSpansRequest;
import com.baidubce.apm.models.DescribeSpansResponse;
import com.baidubce.apm.models.DescribeTopologyRequest;
import com.baidubce.apm.models.DescribeTopologyResponse;
import com.baidubce.apm.models.DescribeTraceMetricDataRequest;
import com.baidubce.apm.models.DescribeTraceMetricDataResponse;
import com.baidubce.apm.models.DescribeTraceRequest;
import com.baidubce.apm.models.DescribeTraceResponse;
import com.baidubce.apm.models.DescribeTrajectoriesRequest;
import com.baidubce.apm.models.DescribeTrajectoriesResponse;
import com.baidubce.apm.models.DescribeTrajectoryPipelineResponse;
import com.baidubce.apm.models.DescribeTrajectoryRequest;
import com.baidubce.apm.models.DescribeTrajectoryResponse;
import com.baidubce.apm.models.ExportAnnotationQueueItemsRequest;
import com.baidubce.apm.models.ExportAnnotationQueueItemsResponse;
import com.baidubce.apm.models.ExportCompareExperimentResultsRequest;
import com.baidubce.apm.models.ExportCompareExperimentResultsResponse;
import com.baidubce.apm.models.ExportDatasetRecordsRequest;
import com.baidubce.apm.models.ExportDatasetRecordsResponse;
import com.baidubce.apm.models.ExportExperimentResultsRequest;
import com.baidubce.apm.models.ExportExperimentResultsResponse;
import com.baidubce.apm.models.ExportTrajectoriesRequest;
import com.baidubce.apm.models.ExportTrajectoriesResponse;
import com.baidubce.apm.models.PreviewDatasetRecordsRequest;
import com.baidubce.apm.models.PreviewDatasetRecordsResponse;
import com.baidubce.apm.models.SaveAnnotationRequest;
import com.baidubce.apm.models.SaveAnnotationResponse;
import com.baidubce.apm.models.UpdateAgentApiRequest;
import com.baidubce.apm.models.UpdateAgentApiResponse;
import com.baidubce.apm.models.UpdateAnnotationQueueRequest;
import com.baidubce.apm.models.UpdateAnnotationQueueResponse;
import com.baidubce.apm.models.UpdateDatasetRecordsRequest;
import com.baidubce.apm.models.UpdateDatasetRecordsResponse;
import com.baidubce.apm.models.UpdateDatasetRequest;
import com.baidubce.apm.models.UpdateDatasetResponse;
import com.baidubce.apm.models.UpdateEvaluationLLMApiRequest;
import com.baidubce.apm.models.UpdateEvaluationLLMApiResponse;
import com.baidubce.apm.models.UpdateEvaluationRunStatusRequest;
import com.baidubce.apm.models.UpdateEvaluationRunStatusResponse;
import com.baidubce.apm.models.UpdateEvaluationStrategyRequest;
import com.baidubce.apm.models.UpdateEvaluationStrategyResponse;
import com.baidubce.apm.models.UpdateEvaluatorRequest;
import com.baidubce.apm.models.UpdateEvaluatorResponse;
import com.baidubce.apm.models.UpdateExperimentRunRequest;
import com.baidubce.apm.models.UpdateExperimentRunResponse;
import com.baidubce.apm.models.UpdateExperimentRunStatisticsDeltaRequest;
import com.baidubce.apm.models.UpdateExperimentRunStatisticsDeltaResponse;
import com.baidubce.apm.models.UpdateExperimentStrategyRequest;
import com.baidubce.apm.models.UpdateExperimentStrategyResponse;
import com.baidubce.apm.models.UpdatePipelineStateRequest;
import com.baidubce.apm.models.UpdatePipelineStateResponse;
import com.baidubce.apm.models.UpdateScoreConfigRequest;
import com.baidubce.apm.models.UpdateScoreConfigResponse;
import com.baidubce.apm.models.UpdateServiceConfigRequest;
import com.baidubce.apm.models.UpdateServiceConfigResponse;
import com.baidubce.apm.models.UpdateSkillRequest;
import com.baidubce.apm.models.UpdateSkillResponse;
import com.baidubce.apm.models.UpdateTrajectoryPipelineStateRequest;
import com.baidubce.apm.models.UpdateTrajectoryPipelineStateResponse;
import com.baidubce.apm.models.ValidateEvaluationLLMApiRequest;
import com.baidubce.apm.models.ValidateEvaluationLLMApiResponse;

public class ApmClient extends AbstractBceClient {

    private static final String[] HEADERS_TO_SIGN = {"host", "x-bce-date"};

    private static final String CONSTANT_V1 = "v1";
    private static final String CONSTANT_APM = "apm";
    private static final String CONSTANT_QUERY = "query";
    private static final String CONSTANT_ALARM = "alarm";

    /**
    * Responsible for handling httpResponses from all service calls.
    */
    private static final HttpResponseHandler[] CLIENT_HANDLERS =
            new HttpResponseHandler[]{new BceMetadataResponseHandler(), new BceErrorResponseHandler(), new BceJsonResponseHandler()};

    public ApmClient() {
        this(new BceClientConfiguration());
    }

    /**
    * Constructs a new InstanceClient to invoke service methods on eip instance.
    *
    * @param clientConfiguration The BCE client configuration options.
    */
    public ApmClient(BceClientConfiguration clientConfiguration) {
        super(clientConfiguration, CLIENT_HANDLERS);
    }

    /**
     * addAnnotationQueueItems
     * 
     * @param request 入参结构体
     * @return AddAnnotationQueueItemsResponse
     */
    public AddAnnotationQueueItemsResponse addAnnotationQueueItems(AddAnnotationQueueItemsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "AddAnnotationQueueItems");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, AddAnnotationQueueItemsResponse.class);
    }

    /**
     * apmCreateAlarmPolicy
     * 
     * @param request 入参结构体
     * @return ApmCreateAlarmPolicyResponse
     */
    public ApmCreateAlarmPolicyResponse apmCreateAlarmPolicy(ApmCreateAlarmPolicyRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "CreateAlarmPolicy");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, ApmCreateAlarmPolicyResponse.class);
    }

    /**
     * apmDeleteAlarmPolicy
     * 
     * @param request 入参结构体
     * @return ApmDeleteAlarmPolicyResponse
     */
    public ApmDeleteAlarmPolicyResponse apmDeleteAlarmPolicy(ApmDeleteAlarmPolicyRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DeleteAlarmPolicy");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, ApmDeleteAlarmPolicyResponse.class);
    }

    /**
     * apmDescribeAlarm
     * 
     * @param request 入参结构体
     * @return ApmDescribeAlarmResponse
     */
    public ApmDescribeAlarmResponse apmDescribeAlarm(ApmDescribeAlarmRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_ALARM);
        internalRequest.addParameter("action", "DescribeAlarm");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, ApmDescribeAlarmResponse.class);
    }

    /**
     * apmDescribeAlarmMetrics
     * 
     * @param request 入参结构体
     * @return ApmDescribeAlarmMetricsResponse
     */
    public ApmDescribeAlarmMetricsResponse apmDescribeAlarmMetrics(ApmDescribeAlarmMetricsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_ALARM);
        internalRequest.addParameter("action", "DescribeAlarmMetrics");
        if (request.getLocale() != null) {
            internalRequest.addParameter("locale", request.getLocale());
        }
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, ApmDescribeAlarmMetricsResponse.class);
    }

    /**
     * apmDescribeAlarmPolicies
     * 
     * @param request 入参结构体
     * @return ApmDescribeAlarmPoliciesResponse
     */
    public ApmDescribeAlarmPoliciesResponse apmDescribeAlarmPolicies(ApmDescribeAlarmPoliciesRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DescribeAlarmPolicies");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, ApmDescribeAlarmPoliciesResponse.class);
    }

    /**
     * apmDescribeAlarmPolicy
     * 
     * @param request 入参结构体
     * @return ApmDescribeAlarmPolicyResponse
     */
    public ApmDescribeAlarmPolicyResponse apmDescribeAlarmPolicy(ApmDescribeAlarmPolicyRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DescribeAlarmPolicy");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, ApmDescribeAlarmPolicyResponse.class);
    }

    /**
     * apmDescribeAlarms
     * 
     * @param request 入参结构体
     * @return ApmDescribeAlarmsResponse
     */
    public ApmDescribeAlarmsResponse apmDescribeAlarms(ApmDescribeAlarmsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_ALARM);
        internalRequest.addParameter("action", "DescribeAlarms");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, ApmDescribeAlarmsResponse.class);
    }

    /**
     * apmExportAlarmPolicies
     * 
     * @param request 入参结构体
     * @return ApmExportAlarmPoliciesResponse
     */
    public ApmExportAlarmPoliciesResponse apmExportAlarmPolicies(ApmExportAlarmPoliciesRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "ExportAlarmPolicies");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        HttpResponseHandler[] streamHandlers = new HttpResponseHandler[]{new BceMetadataResponseHandler(), new BceStreamResponseHandler(), new BceErrorResponseHandler()};
        return invokeHttpClient(internalRequest, ApmExportAlarmPoliciesResponse.class, streamHandlers);
    }

    /**
     * apmUpdateAlarmPolicy
     * 
     * @param request 入参结构体
     * @return ApmUpdateAlarmPolicyResponse
     */
    public ApmUpdateAlarmPolicyResponse apmUpdateAlarmPolicy(ApmUpdateAlarmPolicyRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "UpdateAlarmPolicy");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, ApmUpdateAlarmPolicyResponse.class);
    }

    /**
     * apmUpdateAlarmPolicyAction
     * 
     * @param request 入参结构体
     * @return ApmUpdateAlarmPolicyActionResponse
     */
    public ApmUpdateAlarmPolicyActionResponse apmUpdateAlarmPolicyAction(ApmUpdateAlarmPolicyActionRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "UpdateAlarmPolicyAction");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, ApmUpdateAlarmPolicyActionResponse.class);
    }

    /**
     * apmUpdateAlarmPolicyState
     * 
     * @param request 入参结构体
     * @return ApmUpdateAlarmPolicyStateResponse
     */
    public ApmUpdateAlarmPolicyStateResponse apmUpdateAlarmPolicyState(ApmUpdateAlarmPolicyStateRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "UpdateAlarmPolicyState");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, ApmUpdateAlarmPolicyStateResponse.class);
    }

    /**
     * bindServiceTag
     * 
     * @param request 入参结构体
     * @return BindServiceTagResponse
     */
    public BindServiceTagResponse bindServiceTag(BindServiceTagRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "BindServiceTag");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, BindServiceTagResponse.class);
    }

    /**
     * compareExperimentResults
     * 
     * @param request 入参结构体
     * @return CompareExperimentResultsResponse
     */
    public CompareExperimentResultsResponse compareExperimentResults(CompareExperimentResultsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "CompareExperimentResults");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CompareExperimentResultsResponse.class);
    }

    /**
     * copyDatasetRecords
     * 
     * @param request 入参结构体
     * @return CopyDatasetRecordsResponse
     */
    public CopyDatasetRecordsResponse copyDatasetRecords(CopyDatasetRecordsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "CopyDatasetRecords");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CopyDatasetRecordsResponse.class);
    }

    /**
     * createAgentApi
     * 
     * @param request 入参结构体
     * @return CreateAgentApiResponse
     */
    public CreateAgentApiResponse createAgentApi(CreateAgentApiRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "CreateAgentApi");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateAgentApiResponse.class);
    }

    /**
     * createAnnotationQueue
     * 
     * @param request 入参结构体
     * @return CreateAnnotationQueueResponse
     */
    public CreateAnnotationQueueResponse createAnnotationQueue(CreateAnnotationQueueRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "CreateAnnotationQueue");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateAnnotationQueueResponse.class);
    }

    /**
     * createDataset
     * 
     * @param request 入参结构体
     * @return CreateDatasetResponse
     */
    public CreateDatasetResponse createDataset(CreateDatasetRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "CreateDataset");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateDatasetResponse.class);
    }

    /**
     * createDatasetRecords
     * 
     * @param request 入参结构体
     * @return CreateDatasetRecordsResponse
     */
    public CreateDatasetRecordsResponse createDatasetRecords(CreateDatasetRecordsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "CreateDatasetRecords");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateDatasetRecordsResponse.class);
    }

    /**
     * createEvaluationLLMApi
     * 
     * @param request 入参结构体
     * @return CreateEvaluationLLMApiResponse
     */
    public CreateEvaluationLLMApiResponse createEvaluationLLMApi(CreateEvaluationLLMApiRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "CreateEvaluationLLMApi");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateEvaluationLLMApiResponse.class);
    }

    /**
     * createEvaluationRun
     * 
     * @param request 入参结构体
     * @return CreateEvaluationRunResponse
     */
    public CreateEvaluationRunResponse createEvaluationRun(CreateEvaluationRunRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "CreateEvaluationRun");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateEvaluationRunResponse.class);
    }

    /**
     * createEvaluationStrategy
     * 
     * @param request 入参结构体
     * @return CreateEvaluationStrategyResponse
     */
    public CreateEvaluationStrategyResponse createEvaluationStrategy(CreateEvaluationStrategyRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "CreateEvaluationStrategy");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateEvaluationStrategyResponse.class);
    }

    /**
     * createEvaluator
     * 
     * @param request 入参结构体
     * @return CreateEvaluatorResponse
     */
    public CreateEvaluatorResponse createEvaluator(CreateEvaluatorRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "CreateEvaluator");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateEvaluatorResponse.class);
    }

    /**
     * createExperimentRun
     * 
     * @param request 入参结构体
     * @return CreateExperimentRunResponse
     */
    public CreateExperimentRunResponse createExperimentRun(CreateExperimentRunRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "CreateExperimentRun");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateExperimentRunResponse.class);
    }

    /**
     * createExperimentStrategy
     * 
     * @param request 入参结构体
     * @return CreateExperimentStrategyResponse
     */
    public CreateExperimentStrategyResponse createExperimentStrategy(CreateExperimentStrategyRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "CreateExperimentStrategy");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateExperimentStrategyResponse.class);
    }

    /**
     * createScoreConfig
     * 
     * @param request 入参结构体
     * @return CreateScoreConfigResponse
     */
    public CreateScoreConfigResponse createScoreConfig(CreateScoreConfigRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "CreateScoreConfig");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, CreateScoreConfigResponse.class);
    }

    /**
     * createSkill
     * 
     * @param request 入参结构体
     * @return CreateSkillResponse
     */
    public CreateSkillResponse createSkill(CreateSkillRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "CreateSkill");
        SkillUpload.fill(internalRequest, "name", request.getName(), request.getDescription(),
                request.getFileName(), request.getApmFile());
        return invokeHttpClient(internalRequest, CreateSkillResponse.class);
    }

    /**
     * deleteAgentApi
     * 
     * @param request 入参结构体
     * @return DeleteAgentApiResponse
     */
    public DeleteAgentApiResponse deleteAgentApi(DeleteAgentApiRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DeleteAgentApi");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DeleteAgentApiResponse.class);
    }

    /**
     * deleteAnnotationQueue
     * 
     * @param request 入参结构体
     * @return DeleteAnnotationQueueResponse
     */
    public DeleteAnnotationQueueResponse deleteAnnotationQueue(DeleteAnnotationQueueRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DeleteAnnotationQueue");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DeleteAnnotationQueueResponse.class);
    }

    /**
     * deleteAnnotationQueueItems
     * 
     * @param request 入参结构体
     * @return DeleteAnnotationQueueItemsResponse
     */
    public DeleteAnnotationQueueItemsResponse deleteAnnotationQueueItems(DeleteAnnotationQueueItemsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DeleteAnnotationQueueItems");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DeleteAnnotationQueueItemsResponse.class);
    }

    /**
     * deleteDataset
     * 
     * @param request 入参结构体
     * @return DeleteDatasetResponse
     */
    public DeleteDatasetResponse deleteDataset(DeleteDatasetRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DeleteDataset");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DeleteDatasetResponse.class);
    }

    /**
     * deleteDatasetRecords
     * 
     * @param request 入参结构体
     * @return DeleteDatasetRecordsResponse
     */
    public DeleteDatasetRecordsResponse deleteDatasetRecords(DeleteDatasetRecordsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DeleteDatasetRecords");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DeleteDatasetRecordsResponse.class);
    }

    /**
     * deleteEvaluationLLMApi
     * 
     * @param request 入参结构体
     * @return DeleteEvaluationLLMApiResponse
     */
    public DeleteEvaluationLLMApiResponse deleteEvaluationLLMApi(DeleteEvaluationLLMApiRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DeleteEvaluationLLMApi");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DeleteEvaluationLLMApiResponse.class);
    }

    /**
     * deleteEvaluationStrategy
     * 
     * @param request 入参结构体
     * @return DeleteEvaluationStrategyResponse
     */
    public DeleteEvaluationStrategyResponse deleteEvaluationStrategy(DeleteEvaluationStrategyRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DeleteEvaluationStrategy");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DeleteEvaluationStrategyResponse.class);
    }

    /**
     * deleteEvaluator
     * 
     * @param request 入参结构体
     * @return DeleteEvaluatorResponse
     */
    public DeleteEvaluatorResponse deleteEvaluator(DeleteEvaluatorRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DeleteEvaluator");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DeleteEvaluatorResponse.class);
    }

    /**
     * deleteExperimentRuns
     * 
     * @param request 入参结构体
     * @return DeleteExperimentRunsResponse
     */
    public DeleteExperimentRunsResponse deleteExperimentRuns(DeleteExperimentRunsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DeleteExperimentRuns");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DeleteExperimentRunsResponse.class);
    }

    /**
     * deleteExperimentStrategy
     * 
     * @param request 入参结构体
     * @return DeleteExperimentStrategyResponse
     */
    public DeleteExperimentStrategyResponse deleteExperimentStrategy(DeleteExperimentStrategyRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DeleteExperimentStrategy");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DeleteExperimentStrategyResponse.class);
    }

    /**
     * deletePipelines
     * 
     * @param request 入参结构体
     * @return DeletePipelinesResponse
     */
    public DeletePipelinesResponse deletePipelines(DeletePipelinesRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DeletePipelines");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DeletePipelinesResponse.class);
    }

    /**
     * deleteServices
     * 
     * @param request 入参结构体
     * @return DeleteServicesResponse
     */
    public DeleteServicesResponse deleteServices(DeleteServicesRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DeleteServices");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DeleteServicesResponse.class);
    }

    /**
     * deleteSkill
     * 
     * @param request 入参结构体
     * @return DeleteSkillResponse
     */
    public DeleteSkillResponse deleteSkill(DeleteSkillRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DeleteSkill");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DeleteSkillResponse.class);
    }

    /**
     * describeAgentApi
     * 
     * @param request 入参结构体
     * @return DescribeAgentApiResponse
     */
    public DescribeAgentApiResponse describeAgentApi(DescribeAgentApiRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DescribeAgentApi");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeAgentApiResponse.class);
    }

    /**
     * describeAgentApis
     * 
     * @param request 入参结构体
     * @return DescribeAgentApisResponse
     */
    public DescribeAgentApisResponse describeAgentApis(DescribeAgentApisRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DescribeAgentApis");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeAgentApisResponse.class);
    }

    /**
     * describeAgentMetricData
     * 
     * @param request 入参结构体
     * @return DescribeAgentMetricDataResponse
     */
    public DescribeAgentMetricDataResponse describeAgentMetricData(DescribeAgentMetricDataRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeAgentMetricData");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeAgentMetricDataResponse.class);
    }

    /**
     * describeAnnotation
     * 
     * @param request 入参结构体
     * @return DescribeAnnotationResponse
     */
    public DescribeAnnotationResponse describeAnnotation(DescribeAnnotationRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeAnnotation");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeAnnotationResponse.class);
    }

    /**
     * describeAnnotationQueue
     * 
     * @param request 入参结构体
     * @return DescribeAnnotationQueueResponse
     */
    public DescribeAnnotationQueueResponse describeAnnotationQueue(DescribeAnnotationQueueRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DescribeAnnotationQueue");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeAnnotationQueueResponse.class);
    }

    /**
     * describeAnnotationQueueAnnotators
     * 
     * @param request 入参结构体
     * @return DescribeAnnotationQueueAnnotatorsResponse
     */
    public DescribeAnnotationQueueAnnotatorsResponse describeAnnotationQueueAnnotators(DescribeAnnotationQueueAnnotatorsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DescribeAnnotationQueueAnnotators");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeAnnotationQueueAnnotatorsResponse.class);
    }

    /**
     * describeAnnotationQueueItems
     * 
     * @param request 入参结构体
     * @return DescribeAnnotationQueueItemsResponse
     */
    public DescribeAnnotationQueueItemsResponse describeAnnotationQueueItems(DescribeAnnotationQueueItemsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeAnnotationQueueItems");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeAnnotationQueueItemsResponse.class);
    }

    /**
     * describeAnnotationQueues
     * 
     * @param request 入参结构体
     * @return DescribeAnnotationQueuesResponse
     */
    public DescribeAnnotationQueuesResponse describeAnnotationQueues(DescribeAnnotationQueuesRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DescribeAnnotationQueues");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeAnnotationQueuesResponse.class);
    }

    /**
     * describeDataset
     * 
     * @param request 入参结构体
     * @return DescribeDatasetResponse
     */
    public DescribeDatasetResponse describeDataset(DescribeDatasetRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DescribeDataset");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeDatasetResponse.class);
    }

    /**
     * describeDatasetRecords
     * 
     * @param request 入参结构体
     * @return DescribeDatasetRecordsResponse
     */
    public DescribeDatasetRecordsResponse describeDatasetRecords(DescribeDatasetRecordsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeDatasetRecords");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeDatasetRecordsResponse.class);
    }

    /**
     * describeDatasets
     * 
     * @param request 入参结构体
     * @return DescribeDatasetsResponse
     */
    public DescribeDatasetsResponse describeDatasets(DescribeDatasetsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DescribeDatasets");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeDatasetsResponse.class);
    }

    /**
     * describeDatasourceSchemas
     * 
     * @return DescribeDatasourceSchemasResponse
     */
    public DescribeDatasourceSchemasResponse describeDatasourceSchemas() {
        InternalRequest internalRequest = this.createRequest(new BaseBceRequest(), HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DescribeDatasourceSchemas");
        return invokeHttpClient(internalRequest, DescribeDatasourceSchemasResponse.class);
    }

    /**
     * describeDbStatement
     * 
     * @param request 入参结构体
     * @return DescribeDbStatementResponse
     */
    public DescribeDbStatementResponse describeDbStatement(DescribeDbStatementRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeDbStatement");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeDbStatementResponse.class);
    }

    /**
     * describeDefaultConfig
     * 
     * @return DescribeDefaultConfigResponse
     */
    public DescribeDefaultConfigResponse describeDefaultConfig() {
        InternalRequest internalRequest = this.createRequest(new BaseBceRequest(), HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DescribeDefaultConfig");
        return invokeHttpClient(internalRequest, DescribeDefaultConfigResponse.class);
    }

    /**
     * describeDimensionValues
     * 
     * @param request 入参结构体
     * @return DescribeDimensionValuesResponse
     */
    public DescribeDimensionValuesResponse describeDimensionValues(DescribeDimensionValuesRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeDimensionValues");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeDimensionValuesResponse.class);
    }

    /**
     * describeEnv
     * 
     * @return DescribeEnvResponse
     */
    public DescribeEnvResponse describeEnv() {
        InternalRequest internalRequest = this.createRequest(new BaseBceRequest(), HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeEnv");
        return invokeHttpClient(internalRequest, DescribeEnvResponse.class);
    }

    /**
     * describeEvaluationLLMApi
     * 
     * @param request 入参结构体
     * @return DescribeEvaluationLLMApiResponse
     */
    public DescribeEvaluationLLMApiResponse describeEvaluationLLMApi(DescribeEvaluationLLMApiRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DescribeEvaluationLLMApi");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeEvaluationLLMApiResponse.class);
    }

    /**
     * describeEvaluationLLMApis
     * 
     * @param request 入参结构体
     * @return DescribeEvaluationLLMApisResponse
     */
    public DescribeEvaluationLLMApisResponse describeEvaluationLLMApis(DescribeEvaluationLLMApisRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DescribeEvaluationLLMApis");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeEvaluationLLMApisResponse.class);
    }

    /**
     * describeEvaluationResult
     * 
     * @param request 入参结构体
     * @return DescribeEvaluationResultResponse
     */
    public DescribeEvaluationResultResponse describeEvaluationResult(DescribeEvaluationResultRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeEvaluationResult");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeEvaluationResultResponse.class);
    }

    /**
     * describeEvaluationResultGroups
     * 
     * @param request 入参结构体
     * @return DescribeEvaluationResultGroupsResponse
     */
    public DescribeEvaluationResultGroupsResponse describeEvaluationResultGroups(DescribeEvaluationResultGroupsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeEvaluationResultGroups");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeEvaluationResultGroupsResponse.class);
    }

    /**
     * describeEvaluationResults
     * 
     * @param request 入参结构体
     * @return DescribeEvaluationResultsResponse
     */
    public DescribeEvaluationResultsResponse describeEvaluationResults(DescribeEvaluationResultsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeEvaluationResults");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeEvaluationResultsResponse.class);
    }

    /**
     * describeEvaluationRun
     * 
     * @param request 入参结构体
     * @return DescribeEvaluationRunResponse
     */
    public DescribeEvaluationRunResponse describeEvaluationRun(DescribeEvaluationRunRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeEvaluationRun");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeEvaluationRunResponse.class);
    }

    /**
     * describeEvaluationRunOverview
     * 
     * @param request 入参结构体
     * @return DescribeEvaluationRunOverviewResponse
     */
    public DescribeEvaluationRunOverviewResponse describeEvaluationRunOverview(DescribeEvaluationRunOverviewRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeEvaluationRunOverview");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeEvaluationRunOverviewResponse.class);
    }

    /**
     * describeEvaluationRuns
     * 
     * @param request 入参结构体
     * @return DescribeEvaluationRunsResponse
     */
    public DescribeEvaluationRunsResponse describeEvaluationRuns(DescribeEvaluationRunsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeEvaluationRuns");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeEvaluationRunsResponse.class);
    }

    /**
     * describeEvaluationStrategies
     * 
     * @param request 入参结构体
     * @return DescribeEvaluationStrategiesResponse
     */
    public DescribeEvaluationStrategiesResponse describeEvaluationStrategies(DescribeEvaluationStrategiesRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DescribeEvaluationStrategies");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeEvaluationStrategiesResponse.class);
    }

    /**
     * describeEvaluationStrategy
     * 
     * @param request 入参结构体
     * @return DescribeEvaluationStrategyResponse
     */
    public DescribeEvaluationStrategyResponse describeEvaluationStrategy(DescribeEvaluationStrategyRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DescribeEvaluationStrategy");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeEvaluationStrategyResponse.class);
    }

    /**
     * describeEvaluator
     * 
     * @param request 入参结构体
     * @return DescribeEvaluatorResponse
     */
    public DescribeEvaluatorResponse describeEvaluator(DescribeEvaluatorRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DescribeEvaluator");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeEvaluatorResponse.class);
    }

    /**
     * describeEvaluatorTags
     * 
     * @param request 入参结构体
     * @return DescribeEvaluatorTagsResponse
     */
    public DescribeEvaluatorTagsResponse describeEvaluatorTags(DescribeEvaluatorTagsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DescribeEvaluatorTags");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeEvaluatorTagsResponse.class);
    }

    /**
     * describeEvaluators
     * 
     * @param request 入参结构体
     * @return DescribeEvaluatorsResponse
     */
    public DescribeEvaluatorsResponse describeEvaluators(DescribeEvaluatorsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DescribeEvaluators");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeEvaluatorsResponse.class);
    }

    /**
     * describeExceptions
     * 
     * @param request 入参结构体
     * @return DescribeExceptionsResponse
     */
    public DescribeExceptionsResponse describeExceptions(DescribeExceptionsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeExceptions");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeExceptionsResponse.class);
    }

    /**
     * describeExperimentResults
     * 
     * @param request 入参结构体
     * @return DescribeExperimentResultsResponse
     */
    public DescribeExperimentResultsResponse describeExperimentResults(DescribeExperimentResultsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeExperimentResults");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeExperimentResultsResponse.class);
    }

    /**
     * describeExperimentResultsStatistics
     * 
     * @param request 入参结构体
     * @return DescribeExperimentResultsStatisticsResponse
     */
    public DescribeExperimentResultsStatisticsResponse describeExperimentResultsStatistics(DescribeExperimentResultsStatisticsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeExperimentResultsStatistics");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeExperimentResultsStatisticsResponse.class);
    }

    /**
     * describeExperimentRun
     * 
     * @param request 入参结构体
     * @return DescribeExperimentRunResponse
     */
    public DescribeExperimentRunResponse describeExperimentRun(DescribeExperimentRunRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeExperimentRun");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeExperimentRunResponse.class);
    }

    /**
     * describeExperimentRuns
     * 
     * @param request 入参结构体
     * @return DescribeExperimentRunsResponse
     */
    public DescribeExperimentRunsResponse describeExperimentRuns(DescribeExperimentRunsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeExperimentRuns");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeExperimentRunsResponse.class);
    }

    /**
     * describeExperimentStrategies
     * 
     * @param request 入参结构体
     * @return DescribeExperimentStrategiesResponse
     */
    public DescribeExperimentStrategiesResponse describeExperimentStrategies(DescribeExperimentStrategiesRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DescribeExperimentStrategies");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeExperimentStrategiesResponse.class);
    }

    /**
     * describeExperimentStrategy
     * 
     * @param request 入参结构体
     * @return DescribeExperimentStrategyResponse
     */
    public DescribeExperimentStrategyResponse describeExperimentStrategy(DescribeExperimentStrategyRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DescribeExperimentStrategy");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeExperimentStrategyResponse.class);
    }

    /**
     * describeExperimentStrategyStatistics
     * 
     * @param request 入参结构体
     * @return DescribeExperimentStrategyStatisticsResponse
     */
    public DescribeExperimentStrategyStatisticsResponse describeExperimentStrategyStatistics(DescribeExperimentStrategyStatisticsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeExperimentStrategyStatistics");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeExperimentStrategyStatisticsResponse.class);
    }

    /**
     * describeLLMDimensionValues
     * 
     * @param request 入参结构体
     * @return DescribeLLMDimensionValuesResponse
     */
    public DescribeLLMDimensionValuesResponse describeLLMDimensionValues(DescribeLLMDimensionValuesRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeLLMDimensionValues");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeLLMDimensionValuesResponse.class);
    }

    /**
     * describeLLMMetricData
     * 
     * @param request 入参结构体
     * @return DescribeLLMMetricDataResponse
     */
    public DescribeLLMMetricDataResponse describeLLMMetricData(DescribeLLMMetricDataRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeLLMMetricData");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeLLMMetricDataResponse.class);
    }

    /**
     * describeLLMServices
     * 
     * @param request 入参结构体
     * @return DescribeLLMServicesResponse
     */
    public DescribeLLMServicesResponse describeLLMServices(DescribeLLMServicesRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeLLMServices");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeLLMServicesResponse.class);
    }

    /**
     * describeLLMSession
     * 
     * @param request 入参结构体
     * @return DescribeLLMSessionResponse
     */
    public DescribeLLMSessionResponse describeLLMSession(DescribeLLMSessionRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeLLMSession");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeLLMSessionResponse.class);
    }

    /**
     * describeLLMSessionTraces
     * 
     * @param request 入参结构体
     * @return DescribeLLMSessionTracesResponse
     */
    public DescribeLLMSessionTracesResponse describeLLMSessionTraces(DescribeLLMSessionTracesRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeLLMSessionTraces");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeLLMSessionTracesResponse.class);
    }

    /**
     * describeLLMSessions
     * 
     * @param request 入参结构体
     * @return DescribeLLMSessionsResponse
     */
    public DescribeLLMSessionsResponse describeLLMSessions(DescribeLLMSessionsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeLLMSessions");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeLLMSessionsResponse.class);
    }

    /**
     * describeLLMSessionsStatistics
     * 
     * @param request 入参结构体
     * @return DescribeLLMSessionsStatisticsResponse
     */
    public DescribeLLMSessionsStatisticsResponse describeLLMSessionsStatistics(DescribeLLMSessionsStatisticsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeLLMSessionsStatistics");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeLLMSessionsStatisticsResponse.class);
    }

    /**
     * describeLLMSpans
     * 
     * @param request 入参结构体
     * @return DescribeLLMSpansResponse
     */
    public DescribeLLMSpansResponse describeLLMSpans(DescribeLLMSpansRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeLLMSpans");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeLLMSpansResponse.class);
    }

    /**
     * describeLLMTrace
     * 
     * @param request 入参结构体
     * @return DescribeLLMTraceResponse
     */
    public DescribeLLMTraceResponse describeLLMTrace(DescribeLLMTraceRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeLLMTrace");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeLLMTraceResponse.class);
    }

    /**
     * describeLLMTraces
     * 
     * @param request 入参结构体
     * @return DescribeLLMTracesResponse
     */
    public DescribeLLMTracesResponse describeLLMTraces(DescribeLLMTracesRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeLLMTraces");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeLLMTracesResponse.class);
    }

    /**
     * describeLLMTracesStatistics
     * 
     * @param request 入参结构体
     * @return DescribeLLMTracesStatisticsResponse
     */
    public DescribeLLMTracesStatisticsResponse describeLLMTracesStatistics(DescribeLLMTracesStatisticsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeLLMTracesStatistics");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeLLMTracesStatisticsResponse.class);
    }

    /**
     * describeLLMUsers
     * 
     * @param request 入参结构体
     * @return DescribeLLMUsersResponse
     */
    public DescribeLLMUsersResponse describeLLMUsers(DescribeLLMUsersRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeLLMUsers");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeLLMUsersResponse.class);
    }

    /**
     * describeMetricData
     * 
     * @param request 入参结构体
     * @return DescribeMetricDataResponse
     */
    public DescribeMetricDataResponse describeMetricData(DescribeMetricDataRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeMetricData");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeMetricDataResponse.class);
    }

    /**
     * describePipeline
     * 
     * @param request 入参结构体
     * @return DescribePipelineResponse
     */
    public DescribePipelineResponse describePipeline(DescribePipelineRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribePipeline");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribePipelineResponse.class);
    }

    /**
     * describePipelineStat
     * 
     * @param request 入参结构体
     * @return DescribePipelineStatResponse
     */
    public DescribePipelineStatResponse describePipelineStat(DescribePipelineStatRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribePipelineStat");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribePipelineStatResponse.class);
    }

    /**
     * describePipelines
     * 
     * @param request 入参结构体
     * @return DescribePipelinesResponse
     */
    public DescribePipelinesResponse describePipelines(DescribePipelinesRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribePipelines");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribePipelinesResponse.class);
    }

    /**
     * describeRetentionLimit
     * 
     * @return DescribeRetentionLimitResponse
     */
    public DescribeRetentionLimitResponse describeRetentionLimit() {
        InternalRequest internalRequest = this.createRequest(new BaseBceRequest(), HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DescribeRetentionLimit");
        return invokeHttpClient(internalRequest, DescribeRetentionLimitResponse.class);
    }

    /**
     * describeScoreConfig
     * 
     * @param request 入参结构体
     * @return DescribeScoreConfigResponse
     */
    public DescribeScoreConfigResponse describeScoreConfig(DescribeScoreConfigRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DescribeScoreConfig");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeScoreConfigResponse.class);
    }

    /**
     * describeScoreConfigs
     * 
     * @param request 入参结构体
     * @return DescribeScoreConfigsResponse
     */
    public DescribeScoreConfigsResponse describeScoreConfigs(DescribeScoreConfigsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DescribeScoreConfigs");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeScoreConfigsResponse.class);
    }

    /**
     * describeServiceConfig
     * 
     * @param request 入参结构体
     * @return DescribeServiceConfigResponse
     */
    public DescribeServiceConfigResponse describeServiceConfig(DescribeServiceConfigRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DescribeServiceConfig");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeServiceConfigResponse.class);
    }

    /**
     * describeServicesMetrics
     * 
     * @param request 入参结构体
     * @return DescribeServicesMetricsResponse
     */
    public DescribeServicesMetricsResponse describeServicesMetrics(DescribeServicesMetricsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeServicesMetrics");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeServicesMetricsResponse.class);
    }

    /**
     * describeServicesNames
     * 
     * @param request 入参结构体
     * @return DescribeServicesNamesResponse
     */
    public DescribeServicesNamesResponse describeServicesNames(DescribeServicesNamesRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeServicesNames");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeServicesNamesResponse.class);
    }

    /**
     * describeSkill
     * 
     * @param request 入参结构体
     * @return DescribeSkillResponse
     */
    public DescribeSkillResponse describeSkill(DescribeSkillRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DescribeSkill");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeSkillResponse.class);
    }

    /**
     * describeSkills
     * 
     * @param request 入参结构体
     * @return DescribeSkillsResponse
     */
    public DescribeSkillsResponse describeSkills(DescribeSkillsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "DescribeSkills");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeSkillsResponse.class);
    }

    /**
     * describeSpanFieldValues
     * 
     * @param request 入参结构体
     * @return DescribeSpanFieldValuesResponse
     */
    public DescribeSpanFieldValuesResponse describeSpanFieldValues(DescribeSpanFieldValuesRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeSpanFieldValues");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeSpanFieldValuesResponse.class);
    }

    /**
     * describeSpans
     * 
     * @param request 入参结构体
     * @return DescribeSpansResponse
     */
    public DescribeSpansResponse describeSpans(DescribeSpansRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeSpans");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeSpansResponse.class);
    }

    /**
     * describeTopology
     * 
     * @param request 入参结构体
     * @return DescribeTopologyResponse
     */
    public DescribeTopologyResponse describeTopology(DescribeTopologyRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeTopology");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeTopologyResponse.class);
    }

    /**
     * describeTrace
     * 
     * @param request 入参结构体
     * @return DescribeTraceResponse
     */
    public DescribeTraceResponse describeTrace(DescribeTraceRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeTrace");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeTraceResponse.class);
    }

    /**
     * describeTraceMetricData
     * 
     * @param request 入参结构体
     * @return DescribeTraceMetricDataResponse
     */
    public DescribeTraceMetricDataResponse describeTraceMetricData(DescribeTraceMetricDataRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeTraceMetricData");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeTraceMetricDataResponse.class);
    }

    /**
     * describeTrajectories
     * 
     * @param request 入参结构体
     * @return DescribeTrajectoriesResponse
     */
    public DescribeTrajectoriesResponse describeTrajectories(DescribeTrajectoriesRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeTrajectories");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeTrajectoriesResponse.class);
    }

    /**
     * describeTrajectory
     * 
     * @param request 入参结构体
     * @return DescribeTrajectoryResponse
     */
    public DescribeTrajectoryResponse describeTrajectory(DescribeTrajectoryRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeTrajectory");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, DescribeTrajectoryResponse.class);
    }

    /**
     * describeTrajectoryPipeline
     * 
     * @return DescribeTrajectoryPipelineResponse
     */
    public DescribeTrajectoryPipelineResponse describeTrajectoryPipeline() {
        InternalRequest internalRequest = this.createRequest(new BaseBceRequest(), HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "DescribeTrajectoryPipeline");
        return invokeHttpClient(internalRequest, DescribeTrajectoryPipelineResponse.class);
    }

    /**
     * exportAnnotationQueueItems
     * 
     * @param request 入参结构体
     * @return ExportAnnotationQueueItemsResponse
     */
    public ExportAnnotationQueueItemsResponse exportAnnotationQueueItems(ExportAnnotationQueueItemsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "ExportAnnotationQueueItems");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        HttpResponseHandler[] streamHandlers = new HttpResponseHandler[]{new BceMetadataResponseHandler(), new BceStreamResponseHandler(), new BceErrorResponseHandler()};
        return invokeHttpClient(internalRequest, ExportAnnotationQueueItemsResponse.class, streamHandlers);
    }

    /**
     * exportCompareExperimentResults
     * 
     * @param request 入参结构体
     * @return ExportCompareExperimentResultsResponse
     */
    public ExportCompareExperimentResultsResponse exportCompareExperimentResults(ExportCompareExperimentResultsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "ExportCompareExperimentResults");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        HttpResponseHandler[] streamHandlers = new HttpResponseHandler[]{new BceMetadataResponseHandler(), new BceStreamResponseHandler(), new BceErrorResponseHandler()};
        return invokeHttpClient(internalRequest, ExportCompareExperimentResultsResponse.class, streamHandlers);
    }

    /**
     * exportDatasetRecords
     * 
     * @param request 入参结构体
     * @return ExportDatasetRecordsResponse
     */
    public ExportDatasetRecordsResponse exportDatasetRecords(ExportDatasetRecordsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "ExportDatasetRecords");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        HttpResponseHandler[] streamHandlers = new HttpResponseHandler[]{new BceMetadataResponseHandler(), new BceStreamResponseHandler(), new BceErrorResponseHandler()};
        return invokeHttpClient(internalRequest, ExportDatasetRecordsResponse.class, streamHandlers);
    }

    /**
     * exportExperimentResults
     * 
     * @param request 入参结构体
     * @return ExportExperimentResultsResponse
     */
    public ExportExperimentResultsResponse exportExperimentResults(ExportExperimentResultsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "ExportExperimentResults");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        HttpResponseHandler[] streamHandlers = new HttpResponseHandler[]{new BceMetadataResponseHandler(), new BceStreamResponseHandler(), new BceErrorResponseHandler()};
        return invokeHttpClient(internalRequest, ExportExperimentResultsResponse.class, streamHandlers);
    }

    /**
     * exportTrajectories
     * 
     * @param request 入参结构体
     * @return ExportTrajectoriesResponse
     */
    public ExportTrajectoriesResponse exportTrajectories(ExportTrajectoriesRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM, CONSTANT_QUERY);
        internalRequest.addParameter("action", "ExportTrajectories");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        HttpResponseHandler[] streamHandlers = new HttpResponseHandler[]{new BceMetadataResponseHandler(), new BceStreamResponseHandler(), new BceErrorResponseHandler()};
        return invokeHttpClient(internalRequest, ExportTrajectoriesResponse.class, streamHandlers);
    }

    /**
     * previewDatasetRecords
     * 
     * @param request 入参结构体
     * @return PreviewDatasetRecordsResponse
     */
    public PreviewDatasetRecordsResponse previewDatasetRecords(PreviewDatasetRecordsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "PreviewDatasetRecords");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, PreviewDatasetRecordsResponse.class);
    }

    /**
     * saveAnnotation
     * 
     * @param request 入参结构体
     * @return SaveAnnotationResponse
     */
    public SaveAnnotationResponse saveAnnotation(SaveAnnotationRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "SaveAnnotation");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, SaveAnnotationResponse.class);
    }

    /**
     * updateAgentApi
     * 
     * @param request 入参结构体
     * @return UpdateAgentApiResponse
     */
    public UpdateAgentApiResponse updateAgentApi(UpdateAgentApiRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "UpdateAgentApi");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, UpdateAgentApiResponse.class);
    }

    /**
     * updateAnnotationQueue
     * 
     * @param request 入参结构体
     * @return UpdateAnnotationQueueResponse
     */
    public UpdateAnnotationQueueResponse updateAnnotationQueue(UpdateAnnotationQueueRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "UpdateAnnotationQueue");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, UpdateAnnotationQueueResponse.class);
    }

    /**
     * updateDataset
     * 
     * @param request 入参结构体
     * @return UpdateDatasetResponse
     */
    public UpdateDatasetResponse updateDataset(UpdateDatasetRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "UpdateDataset");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, UpdateDatasetResponse.class);
    }

    /**
     * updateDatasetRecords
     * 
     * @param request 入参结构体
     * @return UpdateDatasetRecordsResponse
     */
    public UpdateDatasetRecordsResponse updateDatasetRecords(UpdateDatasetRecordsRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "UpdateDatasetRecords");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, UpdateDatasetRecordsResponse.class);
    }

    /**
     * updateEvaluationLLMApi
     * 
     * @param request 入参结构体
     * @return UpdateEvaluationLLMApiResponse
     */
    public UpdateEvaluationLLMApiResponse updateEvaluationLLMApi(UpdateEvaluationLLMApiRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "UpdateEvaluationLLMApi");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, UpdateEvaluationLLMApiResponse.class);
    }

    /**
     * updateEvaluationRunStatus
     * 
     * @param request 入参结构体
     * @return UpdateEvaluationRunStatusResponse
     */
    public UpdateEvaluationRunStatusResponse updateEvaluationRunStatus(UpdateEvaluationRunStatusRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "UpdateEvaluationRunStatus");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, UpdateEvaluationRunStatusResponse.class);
    }

    /**
     * updateEvaluationStrategy
     * 
     * @param request 入参结构体
     * @return UpdateEvaluationStrategyResponse
     */
    public UpdateEvaluationStrategyResponse updateEvaluationStrategy(UpdateEvaluationStrategyRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "UpdateEvaluationStrategy");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, UpdateEvaluationStrategyResponse.class);
    }

    /**
     * updateEvaluator
     * 
     * @param request 入参结构体
     * @return UpdateEvaluatorResponse
     */
    public UpdateEvaluatorResponse updateEvaluator(UpdateEvaluatorRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "UpdateEvaluator");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, UpdateEvaluatorResponse.class);
    }

    /**
     * updateExperimentRun
     * 
     * @param request 入参结构体
     * @return UpdateExperimentRunResponse
     */
    public UpdateExperimentRunResponse updateExperimentRun(UpdateExperimentRunRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "UpdateExperimentRun");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, UpdateExperimentRunResponse.class);
    }

    /**
     * updateExperimentRunStatisticsDelta
     * 
     * @param request 入参结构体
     * @return UpdateExperimentRunStatisticsDeltaResponse
     */
    public UpdateExperimentRunStatisticsDeltaResponse updateExperimentRunStatisticsDelta(UpdateExperimentRunStatisticsDeltaRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "UpdateExperimentRunStatisticsDelta");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, UpdateExperimentRunStatisticsDeltaResponse.class);
    }

    /**
     * updateExperimentStrategy
     * 
     * @param request 入参结构体
     * @return UpdateExperimentStrategyResponse
     */
    public UpdateExperimentStrategyResponse updateExperimentStrategy(UpdateExperimentStrategyRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "UpdateExperimentStrategy");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, UpdateExperimentStrategyResponse.class);
    }

    /**
     * updatePipelineState
     * 
     * @param request 入参结构体
     * @return UpdatePipelineStateResponse
     */
    public UpdatePipelineStateResponse updatePipelineState(UpdatePipelineStateRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "UpdatePipelineState");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, UpdatePipelineStateResponse.class);
    }

    /**
     * updateScoreConfig
     * 
     * @param request 入参结构体
     * @return UpdateScoreConfigResponse
     */
    public UpdateScoreConfigResponse updateScoreConfig(UpdateScoreConfigRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "UpdateScoreConfig");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, UpdateScoreConfigResponse.class);
    }

    /**
     * updateServiceConfig
     * 
     * @param request 入参结构体
     * @return UpdateServiceConfigResponse
     */
    public UpdateServiceConfigResponse updateServiceConfig(UpdateServiceConfigRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "UpdateServiceConfig");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, UpdateServiceConfigResponse.class);
    }

    /**
     * updateSkill
     * 
     * @param request 入参结构体
     * @return UpdateSkillResponse
     */
    public UpdateSkillResponse updateSkill(UpdateSkillRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "UpdateSkill");
        SkillUpload.fill(internalRequest, "id", request.getId(), request.getDescription(),
                request.getFileName(), request.getApmFile());
        return invokeHttpClient(internalRequest, UpdateSkillResponse.class);
    }

    /**
     * updateTrajectoryPipelineState
     * 
     * @param request 入参结构体
     * @return UpdateTrajectoryPipelineStateResponse
     */
    public UpdateTrajectoryPipelineStateResponse updateTrajectoryPipelineState(UpdateTrajectoryPipelineStateRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "UpdateTrajectoryPipelineState");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, UpdateTrajectoryPipelineStateResponse.class);
    }

    /**
     * validateEvaluationLLMApi
     * 
     * @param request 入参结构体
     * @return ValidateEvaluationLLMApiResponse
     */
    public ValidateEvaluationLLMApiResponse validateEvaluationLLMApi(ValidateEvaluationLLMApiRequest request) {
        InternalRequest internalRequest = this.createRequest(request, HttpMethodName.POST, CONSTANT_V1, CONSTANT_APM);
        internalRequest.addParameter("action", "ValidateEvaluationLLMApi");
        RequestBodyUtils.fillPayloadAsJson(internalRequest, request);
        return invokeHttpClient(internalRequest, ValidateEvaluationLLMApiResponse.class);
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
