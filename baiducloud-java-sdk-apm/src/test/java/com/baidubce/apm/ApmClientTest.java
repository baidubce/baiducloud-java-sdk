package com.baidubce.apm;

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
import org.junit.Test;
import org.junit.Before;
import com.baidubce.BceClientConfiguration;
import com.baidubce.auth.DefaultBceCredentials;
import java.util.ArrayList;

/**
 * API tests for ApmClient
 */
public class ApmClientTest {

    private static final String AK = "";
    private static final String SK = "";
    private ApmClient apmClient;

    @Before
    public void setUp() {
        BceClientConfiguration config = new BceClientConfiguration();

        // ==== AK/SK 鉴权 ====
        config.setCredentials(new DefaultBceCredentials(AK, SK));

        apmClient = new ApmClient(config);
    }

    /**
     * addAnnotationQueueItems
     *
     */
    @Test
    public void addAnnotationQueueItemsTest() {
        AddAnnotationQueueItemsRequest addAnnotationQueueItemsRequest = new AddAnnotationQueueItemsRequest();
        addAnnotationQueueItemsRequest.setQueueId("");
        addAnnotationQueueItemsRequest.setObjectType("");
        addAnnotationQueueItemsRequest.setItems(new ArrayList<>());
        AddAnnotationQueueItemsResponse response = apmClient.addAnnotationQueueItems(addAnnotationQueueItemsRequest);
        System.out.println(response);
    }
    /**
     * apmCreateAlarmPolicy
     *
     */
    @Test
    public void apmCreateAlarmPolicyTest() {
        ApmCreateAlarmPolicyRequest apmCreateAlarmPolicyRequest = new ApmCreateAlarmPolicyRequest();
        apmCreateAlarmPolicyRequest.setName("");
        apmCreateAlarmPolicyRequest.setState("");
        apmCreateAlarmPolicyRequest.setTarget(null);
        apmCreateAlarmPolicyRequest.setMetricKind("");
        apmCreateAlarmPolicyRequest.setRule(null);
        apmCreateAlarmPolicyRequest.setFilters(new ArrayList<>());
        apmCreateAlarmPolicyRequest.setPendingCount(0);
        apmCreateAlarmPolicyRequest.setRenotifyIntervalInMinutes(0);
        apmCreateAlarmPolicyRequest.setRenotifyCount(0);
        apmCreateAlarmPolicyRequest.setNotifyRecovery(false);
        apmCreateAlarmPolicyRequest.setOnMissingData("");
        apmCreateAlarmPolicyRequest.setNoDataNotifyPendingIntervalInMinutes(0);
        apmCreateAlarmPolicyRequest.setLevel("");
        apmCreateAlarmPolicyRequest.setActions(new ArrayList<>());
        ApmCreateAlarmPolicyResponse response = apmClient.apmCreateAlarmPolicy(apmCreateAlarmPolicyRequest);
        System.out.println(response);
    }
    /**
     * apmDeleteAlarmPolicy
     *
     */
    @Test
    public void apmDeleteAlarmPolicyTest() {
        ApmDeleteAlarmPolicyRequest apmDeleteAlarmPolicyRequest = new ApmDeleteAlarmPolicyRequest();
        apmDeleteAlarmPolicyRequest.setIds(new ArrayList<>());
        ApmDeleteAlarmPolicyResponse response = apmClient.apmDeleteAlarmPolicy(apmDeleteAlarmPolicyRequest);
        System.out.println(response);
    }
    /**
     * apmDescribeAlarm
     *
     */
    @Test
    public void apmDescribeAlarmTest() {
        ApmDescribeAlarmRequest apmDescribeAlarmRequest = new ApmDescribeAlarmRequest();
        apmDescribeAlarmRequest.setId("");
        ApmDescribeAlarmResponse response = apmClient.apmDescribeAlarm(apmDescribeAlarmRequest);
        System.out.println(response);
    }
    /**
     * apmDescribeAlarmMetrics
     *
     */
    @Test
    public void apmDescribeAlarmMetricsTest() {
        ApmDescribeAlarmMetricsRequest apmDescribeAlarmMetricsRequest = new ApmDescribeAlarmMetricsRequest();
        apmDescribeAlarmMetricsRequest.setLocale("");
        apmDescribeAlarmMetricsRequest.setId("");
        ApmDescribeAlarmMetricsResponse response = apmClient.apmDescribeAlarmMetrics(apmDescribeAlarmMetricsRequest);
        System.out.println(response);
    }
    /**
     * apmDescribeAlarmPolicies
     *
     */
    @Test
    public void apmDescribeAlarmPoliciesTest() {
        ApmDescribeAlarmPoliciesRequest apmDescribeAlarmPoliciesRequest = new ApmDescribeAlarmPoliciesRequest();
        apmDescribeAlarmPoliciesRequest.setPolicyName("");
        apmDescribeAlarmPoliciesRequest.setPolicyId("");
        apmDescribeAlarmPoliciesRequest.setState("");
        apmDescribeAlarmPoliciesRequest.setLevel("");
        apmDescribeAlarmPoliciesRequest.setMetricKind("");
        apmDescribeAlarmPoliciesRequest.setOrderBy("");
        apmDescribeAlarmPoliciesRequest.setOrder("");
        apmDescribeAlarmPoliciesRequest.setPageNo(0);
        apmDescribeAlarmPoliciesRequest.setPageSize(0);
        ApmDescribeAlarmPoliciesResponse response = apmClient.apmDescribeAlarmPolicies(apmDescribeAlarmPoliciesRequest);
        System.out.println(response);
    }
    /**
     * apmDescribeAlarmPolicy
     *
     */
    @Test
    public void apmDescribeAlarmPolicyTest() {
        ApmDescribeAlarmPolicyRequest apmDescribeAlarmPolicyRequest = new ApmDescribeAlarmPolicyRequest();
        apmDescribeAlarmPolicyRequest.setId("");
        ApmDescribeAlarmPolicyResponse response = apmClient.apmDescribeAlarmPolicy(apmDescribeAlarmPolicyRequest);
        System.out.println(response);
    }
    /**
     * apmDescribeAlarms
     *
     */
    @Test
    public void apmDescribeAlarmsTest() {
        ApmDescribeAlarmsRequest apmDescribeAlarmsRequest = new ApmDescribeAlarmsRequest();
        apmDescribeAlarmsRequest.setBeginDatetime("");
        apmDescribeAlarmsRequest.setEndDatetime("");
        apmDescribeAlarmsRequest.setPolicyName("");
        apmDescribeAlarmsRequest.setLevel("");
        apmDescribeAlarmsRequest.setMetricKind("");
        apmDescribeAlarmsRequest.setState("");
        apmDescribeAlarmsRequest.setOrderBy("");
        apmDescribeAlarmsRequest.setOrder("");
        apmDescribeAlarmsRequest.setPageNo(0);
        apmDescribeAlarmsRequest.setPageSize(0);
        ApmDescribeAlarmsResponse response = apmClient.apmDescribeAlarms(apmDescribeAlarmsRequest);
        System.out.println(response);
    }
    /**
     * apmExportAlarmPolicies
     *
     */
    @Test
    public void apmExportAlarmPoliciesTest() {
        ApmExportAlarmPoliciesRequest apmExportAlarmPoliciesRequest = new ApmExportAlarmPoliciesRequest();
        apmExportAlarmPoliciesRequest.setPolicyName("");
        apmExportAlarmPoliciesRequest.setPolicyIds(new ArrayList<>());
        apmExportAlarmPoliciesRequest.setState("");
        apmExportAlarmPoliciesRequest.setLevel("");
        apmExportAlarmPoliciesRequest.setMetricKind("");
        apmExportAlarmPoliciesRequest.setScope("");
        apmExportAlarmPoliciesRequest.setNotifyId("");
        apmExportAlarmPoliciesRequest.setFormat("");
        ApmExportAlarmPoliciesResponse response = apmClient.apmExportAlarmPolicies(apmExportAlarmPoliciesRequest);
        System.out.println(response);
    }
    /**
     * apmUpdateAlarmPolicy
     *
     */
    @Test
    public void apmUpdateAlarmPolicyTest() {
        ApmUpdateAlarmPolicyRequest apmUpdateAlarmPolicyRequest = new ApmUpdateAlarmPolicyRequest();
        apmUpdateAlarmPolicyRequest.setId("");
        apmUpdateAlarmPolicyRequest.setName("");
        apmUpdateAlarmPolicyRequest.setTarget(null);
        apmUpdateAlarmPolicyRequest.setMetricKind("");
        apmUpdateAlarmPolicyRequest.setRule(null);
        apmUpdateAlarmPolicyRequest.setFilters(new ArrayList<>());
        apmUpdateAlarmPolicyRequest.setPendingCount(0);
        apmUpdateAlarmPolicyRequest.setRenotifyIntervalInMinutes(0);
        apmUpdateAlarmPolicyRequest.setRenotifyCount(0);
        apmUpdateAlarmPolicyRequest.setNotifyRecovery(false);
        apmUpdateAlarmPolicyRequest.setOnMissingData("");
        apmUpdateAlarmPolicyRequest.setNoDataNotifyPendingIntervalInMinutes(0);
        apmUpdateAlarmPolicyRequest.setLevel("");
        apmUpdateAlarmPolicyRequest.setActions(new ArrayList<>());
        ApmUpdateAlarmPolicyResponse response = apmClient.apmUpdateAlarmPolicy(apmUpdateAlarmPolicyRequest);
        System.out.println(response);
    }
    /**
     * apmUpdateAlarmPolicyAction
     *
     */
    @Test
    public void apmUpdateAlarmPolicyActionTest() {
        ApmUpdateAlarmPolicyActionRequest apmUpdateAlarmPolicyActionRequest = new ApmUpdateAlarmPolicyActionRequest();
        apmUpdateAlarmPolicyActionRequest.setId("");
        apmUpdateAlarmPolicyActionRequest.setActions(new ArrayList<>());
        ApmUpdateAlarmPolicyActionResponse response = apmClient.apmUpdateAlarmPolicyAction(apmUpdateAlarmPolicyActionRequest);
        System.out.println(response);
    }
    /**
     * apmUpdateAlarmPolicyState
     *
     */
    @Test
    public void apmUpdateAlarmPolicyStateTest() {
        ApmUpdateAlarmPolicyStateRequest apmUpdateAlarmPolicyStateRequest = new ApmUpdateAlarmPolicyStateRequest();
        apmUpdateAlarmPolicyStateRequest.setIds(new ArrayList<>());
        apmUpdateAlarmPolicyStateRequest.setState("");
        ApmUpdateAlarmPolicyStateResponse response = apmClient.apmUpdateAlarmPolicyState(apmUpdateAlarmPolicyStateRequest);
        System.out.println(response);
    }
    /**
     * bindServiceTag
     *
     */
    @Test
    public void bindServiceTagTest() {
        BindServiceTagRequest bindServiceTagRequest = new BindServiceTagRequest();
        bindServiceTagRequest.setServiceName("");
        bindServiceTagRequest.setServiceId("");
        bindServiceTagRequest.setTags(new ArrayList<>());
        BindServiceTagResponse response = apmClient.bindServiceTag(bindServiceTagRequest);
        System.out.println(response);
    }
    /**
     * compareExperimentResults
     *
     */
    @Test
    public void compareExperimentResultsTest() {
        CompareExperimentResultsRequest compareExperimentResultsRequest = new CompareExperimentResultsRequest();
        compareExperimentResultsRequest.setBaseExperimentRunId("");
        compareExperimentResultsRequest.setCompareExprimentRunIds(new ArrayList<>());
        compareExperimentResultsRequest.setState("");
        compareExperimentResultsRequest.setEvaluationState("");
        compareExperimentResultsRequest.setEvaluationResults(new ArrayList<>());
        compareExperimentResultsRequest.setEvaluationResultsDelta(new ArrayList<>());
        compareExperimentResultsRequest.setDatasetRecords(new ArrayList<>());
        compareExperimentResultsRequest.setPageNo(0);
        compareExperimentResultsRequest.setPageSize(0);
        compareExperimentResultsRequest.setDatasetRecordId("");
        CompareExperimentResultsResponse response = apmClient.compareExperimentResults(compareExperimentResultsRequest);
        System.out.println(response);
    }
    /**
     * copyDatasetRecords
     *
     */
    @Test
    public void copyDatasetRecordsTest() {
        CopyDatasetRecordsRequest copyDatasetRecordsRequest = new CopyDatasetRecordsRequest();
        copyDatasetRecordsRequest.setSourceDatasetId("");
        copyDatasetRecordsRequest.setTargetDatasetIds(new ArrayList<>());
        copyDatasetRecordsRequest.setRecordIds(new ArrayList<>());
        copyDatasetRecordsRequest.setQuery("");
        CopyDatasetRecordsResponse response = apmClient.copyDatasetRecords(copyDatasetRecordsRequest);
        System.out.println(response);
    }
    /**
     * createAgentApi
     *
     */
    @Test
    public void createAgentApiTest() {
        CreateAgentApiRequest createAgentApiRequest = new CreateAgentApiRequest();
        createAgentApiRequest.setName("");
        createAgentApiRequest.setDescription("");
        createAgentApiRequest.setEndpoint("");
        createAgentApiRequest.setNetworkType("");
        createAgentApiRequest.setPrivateNetwork(null);
        createAgentApiRequest.setHeaders(new ArrayList<>());
        createAgentApiRequest.setMaxRequestsPerSecond(0L);
        createAgentApiRequest.setTimeoutMilliSeconds(0L);
        createAgentApiRequest.setMaxRetries(0L);
        CreateAgentApiResponse response = apmClient.createAgentApi(createAgentApiRequest);
        System.out.println(response);
    }
    /**
     * createAnnotationQueue
     *
     */
    @Test
    public void createAnnotationQueueTest() {
        CreateAnnotationQueueRequest createAnnotationQueueRequest = new CreateAnnotationQueueRequest();
        createAnnotationQueueRequest.setName("");
        createAnnotationQueueRequest.setDescription("");
        createAnnotationQueueRequest.setScoreConfigIds(new ArrayList<>());
        createAnnotationQueueRequest.setRequiredScoreConfigIds(new ArrayList<>());
        createAnnotationQueueRequest.setReasonEnabledScoreConfigIds(new ArrayList<>());
        createAnnotationQueueRequest.setReasonRequiredScoreConfigIds(new ArrayList<>());
        CreateAnnotationQueueResponse response = apmClient.createAnnotationQueue(createAnnotationQueueRequest);
        System.out.println(response);
    }
    /**
     * createDataset
     *
     */
    @Test
    public void createDatasetTest() {
        CreateDatasetRequest createDatasetRequest = new CreateDatasetRequest();
        createDatasetRequest.setName("");
        createDatasetRequest.setDescription("");
        createDatasetRequest.setPipeline(null);
        CreateDatasetResponse response = apmClient.createDataset(createDatasetRequest);
        System.out.println(response);
    }
    /**
     * createDatasetRecords
     *
     */
    @Test
    public void createDatasetRecordsTest() {
        CreateDatasetRecordsRequest createDatasetRecordsRequest = new CreateDatasetRecordsRequest();
        createDatasetRecordsRequest.setDatasetIds(new ArrayList<>());
        createDatasetRecordsRequest.setRecords(new ArrayList<>());
        CreateDatasetRecordsResponse response = apmClient.createDatasetRecords(createDatasetRecordsRequest);
        System.out.println(response);
    }
    /**
     * createEvaluationLLMApi
     *
     */
    @Test
    public void createEvaluationLLMApiTest() {
        CreateEvaluationLLMApiRequest createEvaluationLLMApiRequest = new CreateEvaluationLLMApiRequest();
        createEvaluationLLMApiRequest.setName("");
        createEvaluationLLMApiRequest.setDescription("");
        createEvaluationLLMApiRequest.setProtocol("");
        createEvaluationLLMApiRequest.setEndpoint("");
        createEvaluationLLMApiRequest.setApiKey("");
        createEvaluationLLMApiRequest.setModelName("");
        createEvaluationLLMApiRequest.setTimeoutSeconds(0.0);
        createEvaluationLLMApiRequest.setMaxPromptTokenCount(0);
        createEvaluationLLMApiRequest.setMaxCompletionTokenCount(0);
        CreateEvaluationLLMApiResponse response = apmClient.createEvaluationLLMApi(createEvaluationLLMApiRequest);
        System.out.println(response);
    }
    /**
     * createEvaluationRun
     *
     */
    @Test
    public void createEvaluationRunTest() {
        CreateEvaluationRunRequest createEvaluationRunRequest = new CreateEvaluationRunRequest();
        createEvaluationRunRequest.setName("");
        createEvaluationRunRequest.setEvaluationStrategyId("");
        createEvaluationRunRequest.setLlmApiId("");
        createEvaluationRunRequest.setRunStrategy(null);
        CreateEvaluationRunResponse response = apmClient.createEvaluationRun(createEvaluationRunRequest);
        System.out.println(response);
    }
    /**
     * createEvaluationStrategy
     *
     */
    @Test
    public void createEvaluationStrategyTest() {
        CreateEvaluationStrategyRequest createEvaluationStrategyRequest = new CreateEvaluationStrategyRequest();
        createEvaluationStrategyRequest.setName("");
        createEvaluationStrategyRequest.setDescription("");
        createEvaluationStrategyRequest.setDatasource(null);
        createEvaluationStrategyRequest.setEvaluators(new ArrayList<>());
        CreateEvaluationStrategyResponse response = apmClient.createEvaluationStrategy(createEvaluationStrategyRequest);
        System.out.println(response);
    }
    /**
     * createEvaluator
     *
     */
    @Test
    public void createEvaluatorTest() {
        CreateEvaluatorRequest createEvaluatorRequest = new CreateEvaluatorRequest();
        createEvaluatorRequest.setName("");
        createEvaluatorRequest.setDescription("");
        createEvaluatorRequest.setTags(new ArrayList<>());
        createEvaluatorRequest.setMethod("");
        createEvaluatorRequest.setGranules(new ArrayList<>());
        createEvaluatorRequest.setJudgement(null);
        CreateEvaluatorResponse response = apmClient.createEvaluator(createEvaluatorRequest);
        System.out.println(response);
    }
    /**
     * createExperimentRun
     *
     */
    @Test
    public void createExperimentRunTest() {
        CreateExperimentRunRequest createExperimentRunRequest = new CreateExperimentRunRequest();
        createExperimentRunRequest.setExperimentStrategyId("");
        createExperimentRunRequest.setName("");
        createExperimentRunRequest.setExecuteType("");
        createExperimentRunRequest.setTarget(null);
        CreateExperimentRunResponse response = apmClient.createExperimentRun(createExperimentRunRequest);
        System.out.println(response);
    }
    /**
     * createExperimentStrategy
     *
     */
    @Test
    public void createExperimentStrategyTest() {
        CreateExperimentStrategyRequest createExperimentStrategyRequest = new CreateExperimentStrategyRequest();
        createExperimentStrategyRequest.setName("");
        createExperimentStrategyRequest.setDescription("");
        createExperimentStrategyRequest.setDatasetId("");
        createExperimentStrategyRequest.setEvaluation(null);
        CreateExperimentStrategyResponse response = apmClient.createExperimentStrategy(createExperimentStrategyRequest);
        System.out.println(response);
    }
    /**
     * createScoreConfig
     *
     */
    @Test
    public void createScoreConfigTest() {
        CreateScoreConfigRequest createScoreConfigRequest = new CreateScoreConfigRequest();
        createScoreConfigRequest.setName("");
        createScoreConfigRequest.setDataType("");
        createScoreConfigRequest.setEnumValues(new ArrayList<>());
        createScoreConfigRequest.setMultiSelect(false);
        createScoreConfigRequest.setMin(0.0);
        createScoreConfigRequest.setMax(0.0);
        createScoreConfigRequest.setDescription("");
        createScoreConfigRequest.setRule("");
        CreateScoreConfigResponse response = apmClient.createScoreConfig(createScoreConfigRequest);
        System.out.println(response);
    }
    /**
     * createSkill
     *
     */
    @Test
    public void createSkillTest() {
        CreateSkillRequest createSkillRequest = new CreateSkillRequest();
        createSkillRequest.setName("");
        createSkillRequest.setDescription("");
        createSkillRequest.setApmFile(null);
        CreateSkillResponse response = apmClient.createSkill(createSkillRequest);
        System.out.println(response);
    }
    /**
     * deleteAgentApi
     *
     */
    @Test
    public void deleteAgentApiTest() {
        DeleteAgentApiRequest deleteAgentApiRequest = new DeleteAgentApiRequest();
        deleteAgentApiRequest.setId("");
        DeleteAgentApiResponse response = apmClient.deleteAgentApi(deleteAgentApiRequest);
        System.out.println(response);
    }
    /**
     * deleteAnnotationQueue
     *
     */
    @Test
    public void deleteAnnotationQueueTest() {
        DeleteAnnotationQueueRequest deleteAnnotationQueueRequest = new DeleteAnnotationQueueRequest();
        deleteAnnotationQueueRequest.setQueueId("");
        DeleteAnnotationQueueResponse response = apmClient.deleteAnnotationQueue(deleteAnnotationQueueRequest);
        System.out.println(response);
    }
    /**
     * deleteAnnotationQueueItems
     *
     */
    @Test
    public void deleteAnnotationQueueItemsTest() {
        DeleteAnnotationQueueItemsRequest deleteAnnotationQueueItemsRequest = new DeleteAnnotationQueueItemsRequest();
        deleteAnnotationQueueItemsRequest.setQueueId("");
        deleteAnnotationQueueItemsRequest.setItemIds(new ArrayList<>());
        DeleteAnnotationQueueItemsResponse response = apmClient.deleteAnnotationQueueItems(deleteAnnotationQueueItemsRequest);
        System.out.println(response);
    }
    /**
     * deleteDataset
     *
     */
    @Test
    public void deleteDatasetTest() {
        DeleteDatasetRequest deleteDatasetRequest = new DeleteDatasetRequest();
        deleteDatasetRequest.setId("");
        DeleteDatasetResponse response = apmClient.deleteDataset(deleteDatasetRequest);
        System.out.println(response);
    }
    /**
     * deleteDatasetRecords
     *
     */
    @Test
    public void deleteDatasetRecordsTest() {
        DeleteDatasetRecordsRequest deleteDatasetRecordsRequest = new DeleteDatasetRecordsRequest();
        deleteDatasetRecordsRequest.setId("");
        deleteDatasetRecordsRequest.setRecordIds(new ArrayList<>());
        DeleteDatasetRecordsResponse response = apmClient.deleteDatasetRecords(deleteDatasetRecordsRequest);
        System.out.println(response);
    }
    /**
     * deleteEvaluationLLMApi
     *
     */
    @Test
    public void deleteEvaluationLLMApiTest() {
        DeleteEvaluationLLMApiRequest deleteEvaluationLLMApiRequest = new DeleteEvaluationLLMApiRequest();
        deleteEvaluationLLMApiRequest.setId("");
        DeleteEvaluationLLMApiResponse response = apmClient.deleteEvaluationLLMApi(deleteEvaluationLLMApiRequest);
        System.out.println(response);
    }
    /**
     * deleteEvaluationStrategy
     *
     */
    @Test
    public void deleteEvaluationStrategyTest() {
        DeleteEvaluationStrategyRequest deleteEvaluationStrategyRequest = new DeleteEvaluationStrategyRequest();
        deleteEvaluationStrategyRequest.setId("");
        DeleteEvaluationStrategyResponse response = apmClient.deleteEvaluationStrategy(deleteEvaluationStrategyRequest);
        System.out.println(response);
    }
    /**
     * deleteEvaluator
     *
     */
    @Test
    public void deleteEvaluatorTest() {
        DeleteEvaluatorRequest deleteEvaluatorRequest = new DeleteEvaluatorRequest();
        deleteEvaluatorRequest.setId("");
        DeleteEvaluatorResponse response = apmClient.deleteEvaluator(deleteEvaluatorRequest);
        System.out.println(response);
    }
    /**
     * deleteExperimentRuns
     *
     */
    @Test
    public void deleteExperimentRunsTest() {
        DeleteExperimentRunsRequest deleteExperimentRunsRequest = new DeleteExperimentRunsRequest();
        deleteExperimentRunsRequest.setIds(new ArrayList<>());
        DeleteExperimentRunsResponse response = apmClient.deleteExperimentRuns(deleteExperimentRunsRequest);
        System.out.println(response);
    }
    /**
     * deleteExperimentStrategy
     *
     */
    @Test
    public void deleteExperimentStrategyTest() {
        DeleteExperimentStrategyRequest deleteExperimentStrategyRequest = new DeleteExperimentStrategyRequest();
        deleteExperimentStrategyRequest.setId("");
        DeleteExperimentStrategyResponse response = apmClient.deleteExperimentStrategy(deleteExperimentStrategyRequest);
        System.out.println(response);
    }
    /**
     * deletePipelines
     *
     */
    @Test
    public void deletePipelinesTest() {
        DeletePipelinesRequest deletePipelinesRequest = new DeletePipelinesRequest();
        deletePipelinesRequest.setIds(new ArrayList<>());
        DeletePipelinesResponse response = apmClient.deletePipelines(deletePipelinesRequest);
        System.out.println(response);
    }
    /**
     * deleteServices
     *
     */
    @Test
    public void deleteServicesTest() {
        DeleteServicesRequest deleteServicesRequest = new DeleteServicesRequest();
        deleteServicesRequest.setServiceNames(new ArrayList<>());
        DeleteServicesResponse response = apmClient.deleteServices(deleteServicesRequest);
        System.out.println(response);
    }
    /**
     * deleteSkill
     *
     */
    @Test
    public void deleteSkillTest() {
        DeleteSkillRequest deleteSkillRequest = new DeleteSkillRequest();
        deleteSkillRequest.setId("");
        DeleteSkillResponse response = apmClient.deleteSkill(deleteSkillRequest);
        System.out.println(response);
    }
    /**
     * describeAgentApi
     *
     */
    @Test
    public void describeAgentApiTest() {
        DescribeAgentApiRequest describeAgentApiRequest = new DescribeAgentApiRequest();
        describeAgentApiRequest.setId("");
        DescribeAgentApiResponse response = apmClient.describeAgentApi(describeAgentApiRequest);
        System.out.println(response);
    }
    /**
     * describeAgentApis
     *
     */
    @Test
    public void describeAgentApisTest() {
        DescribeAgentApisRequest describeAgentApisRequest = new DescribeAgentApisRequest();
        describeAgentApisRequest.setName("");
        describeAgentApisRequest.setOrderBy("");
        describeAgentApisRequest.setOrder("");
        describeAgentApisRequest.setPageNo(0);
        describeAgentApisRequest.setPageSize(0);
        DescribeAgentApisResponse response = apmClient.describeAgentApis(describeAgentApisRequest);
        System.out.println(response);
    }
    /**
     * describeAgentMetricData
     *
     */
    @Test
    public void describeAgentMetricDataTest() {
        DescribeAgentMetricDataRequest describeAgentMetricDataRequest = new DescribeAgentMetricDataRequest();
        describeAgentMetricDataRequest.setBeginDatetime("");
        describeAgentMetricDataRequest.setEndDatetime("");
        describeAgentMetricDataRequest.setMetrics(new ArrayList<>());
        describeAgentMetricDataRequest.setFilters(new ArrayList<>());
        describeAgentMetricDataRequest.setGroupBy(new ArrayList<>());
        describeAgentMetricDataRequest.setPeriodSeconds(0);
        describeAgentMetricDataRequest.setOrderBy("");
        describeAgentMetricDataRequest.setOrder("");
        describeAgentMetricDataRequest.setLimit(0);
        DescribeAgentMetricDataResponse response = apmClient.describeAgentMetricData(describeAgentMetricDataRequest);
        System.out.println(response);
    }
    /**
     * describeAnnotation
     *
     */
    @Test
    public void describeAnnotationTest() {
        DescribeAnnotationRequest describeAnnotationRequest = new DescribeAnnotationRequest();
        describeAnnotationRequest.setTraceId("");
        DescribeAnnotationResponse response = apmClient.describeAnnotation(describeAnnotationRequest);
        System.out.println(response);
    }
    /**
     * describeAnnotationQueue
     *
     */
    @Test
    public void describeAnnotationQueueTest() {
        DescribeAnnotationQueueRequest describeAnnotationQueueRequest = new DescribeAnnotationQueueRequest();
        describeAnnotationQueueRequest.setQueueId("");
        DescribeAnnotationQueueResponse response = apmClient.describeAnnotationQueue(describeAnnotationQueueRequest);
        System.out.println(response);
    }
    /**
     * describeAnnotationQueueAnnotators
     *
     */
    @Test
    public void describeAnnotationQueueAnnotatorsTest() {
        DescribeAnnotationQueueAnnotatorsRequest describeAnnotationQueueAnnotatorsRequest = new DescribeAnnotationQueueAnnotatorsRequest();
        describeAnnotationQueueAnnotatorsRequest.setQueueId("");
        DescribeAnnotationQueueAnnotatorsResponse response = apmClient.describeAnnotationQueueAnnotators(describeAnnotationQueueAnnotatorsRequest);
        System.out.println(response);
    }
    /**
     * describeAnnotationQueueItems
     *
     */
    @Test
    public void describeAnnotationQueueItemsTest() {
        DescribeAnnotationQueueItemsRequest describeAnnotationQueueItemsRequest = new DescribeAnnotationQueueItemsRequest();
        describeAnnotationQueueItemsRequest.setQueueId("");
        describeAnnotationQueueItemsRequest.setStatus("");
        describeAnnotationQueueItemsRequest.setTraceIds(new ArrayList<>());
        describeAnnotationQueueItemsRequest.setAnnotator("");
        describeAnnotationQueueItemsRequest.setInputOutputKeyword("");
        describeAnnotationQueueItemsRequest.setMinNormalizedScoreAvg(0.0);
        describeAnnotationQueueItemsRequest.setMaxNormalizedScoreAvg(0.0);
        describeAnnotationQueueItemsRequest.setScoreFilters(new ArrayList<>());
        describeAnnotationQueueItemsRequest.setOrderBy("");
        describeAnnotationQueueItemsRequest.setOrder("");
        describeAnnotationQueueItemsRequest.setPageNo(0);
        describeAnnotationQueueItemsRequest.setPageSize(0);
        DescribeAnnotationQueueItemsResponse response = apmClient.describeAnnotationQueueItems(describeAnnotationQueueItemsRequest);
        System.out.println(response);
    }
    /**
     * describeAnnotationQueues
     *
     */
    @Test
    public void describeAnnotationQueuesTest() {
        DescribeAnnotationQueuesRequest describeAnnotationQueuesRequest = new DescribeAnnotationQueuesRequest();
        describeAnnotationQueuesRequest.setQueueId("");
        describeAnnotationQueuesRequest.setName("");
        describeAnnotationQueuesRequest.setScoreConfigIds(new ArrayList<>());
        describeAnnotationQueuesRequest.setOrderBy("");
        describeAnnotationQueuesRequest.setOrder("");
        describeAnnotationQueuesRequest.setPageNo(0);
        describeAnnotationQueuesRequest.setPageSize(0);
        DescribeAnnotationQueuesResponse response = apmClient.describeAnnotationQueues(describeAnnotationQueuesRequest);
        System.out.println(response);
    }
    /**
     * describeDataset
     *
     */
    @Test
    public void describeDatasetTest() {
        DescribeDatasetRequest describeDatasetRequest = new DescribeDatasetRequest();
        describeDatasetRequest.setId("");
        DescribeDatasetResponse response = apmClient.describeDataset(describeDatasetRequest);
        System.out.println(response);
    }
    /**
     * describeDatasetRecords
     *
     */
    @Test
    public void describeDatasetRecordsTest() {
        DescribeDatasetRecordsRequest describeDatasetRecordsRequest = new DescribeDatasetRecordsRequest();
        describeDatasetRecordsRequest.setId("");
        describeDatasetRecordsRequest.setQuery("");
        describeDatasetRecordsRequest.setLimit(0);
        describeDatasetRecordsRequest.setMarker("");
        DescribeDatasetRecordsResponse response = apmClient.describeDatasetRecords(describeDatasetRecordsRequest);
        System.out.println(response);
    }
    /**
     * describeDatasets
     *
     */
    @Test
    public void describeDatasetsTest() {
        DescribeDatasetsRequest describeDatasetsRequest = new DescribeDatasetsRequest();
        describeDatasetsRequest.setName("");
        describeDatasetsRequest.setOrderBy("");
        describeDatasetsRequest.setOrder("");
        describeDatasetsRequest.setPageNo(0);
        describeDatasetsRequest.setPageSize(0);
        DescribeDatasetsResponse response = apmClient.describeDatasets(describeDatasetsRequest);
        System.out.println(response);
    }
    /**
     * describeDatasourceSchemas
     *
     */
    @Test
    public void describeDatasourceSchemasTest() {
        DescribeDatasourceSchemasResponse response = apmClient.describeDatasourceSchemas();
        System.out.println(response);
    }
    /**
     * describeDbStatement
     *
     */
    @Test
    public void describeDbStatementTest() {
        DescribeDbStatementRequest describeDbStatementRequest = new DescribeDbStatementRequest();
        describeDbStatementRequest.setBeginDatetime("");
        describeDbStatementRequest.setEndDatetime("");
        describeDbStatementRequest.setService("");
        describeDbStatementRequest.setStatements(new ArrayList<>());
        DescribeDbStatementResponse response = apmClient.describeDbStatement(describeDbStatementRequest);
        System.out.println(response);
    }
    /**
     * describeDefaultConfig
     *
     */
    @Test
    public void describeDefaultConfigTest() {
        DescribeDefaultConfigResponse response = apmClient.describeDefaultConfig();
        System.out.println(response);
    }
    /**
     * describeDimensionValues
     *
     */
    @Test
    public void describeDimensionValuesTest() {
        DescribeDimensionValuesRequest describeDimensionValuesRequest = new DescribeDimensionValuesRequest();
        describeDimensionValuesRequest.setAction("");
        describeDimensionValuesRequest.setBeginDatetime("");
        describeDimensionValuesRequest.setEndDatetime("");
        describeDimensionValuesRequest.setDimensionKey("");
        describeDimensionValuesRequest.setFilters(new ArrayList<>());
        DescribeDimensionValuesResponse response = apmClient.describeDimensionValues(describeDimensionValuesRequest);
        System.out.println(response);
    }
    /**
     * describeEnv
     *
     */
    @Test
    public void describeEnvTest() {
        DescribeEnvResponse response = apmClient.describeEnv();
        System.out.println(response);
    }
    /**
     * describeEvaluationLLMApi
     *
     */
    @Test
    public void describeEvaluationLLMApiTest() {
        DescribeEvaluationLLMApiRequest describeEvaluationLLMApiRequest = new DescribeEvaluationLLMApiRequest();
        describeEvaluationLLMApiRequest.setId("");
        DescribeEvaluationLLMApiResponse response = apmClient.describeEvaluationLLMApi(describeEvaluationLLMApiRequest);
        System.out.println(response);
    }
    /**
     * describeEvaluationLLMApis
     *
     */
    @Test
    public void describeEvaluationLLMApisTest() {
        DescribeEvaluationLLMApisRequest describeEvaluationLLMApisRequest = new DescribeEvaluationLLMApisRequest();
        describeEvaluationLLMApisRequest.setName("");
        describeEvaluationLLMApisRequest.setSource("");
        describeEvaluationLLMApisRequest.setModelName("");
        describeEvaluationLLMApisRequest.setOrderBy("");
        describeEvaluationLLMApisRequest.setOrder("");
        describeEvaluationLLMApisRequest.setPageNo(0);
        describeEvaluationLLMApisRequest.setPageSize(0);
        DescribeEvaluationLLMApisResponse response = apmClient.describeEvaluationLLMApis(describeEvaluationLLMApisRequest);
        System.out.println(response);
    }
    /**
     * describeEvaluationResult
     *
     */
    @Test
    public void describeEvaluationResultTest() {
        DescribeEvaluationResultRequest describeEvaluationResultRequest = new DescribeEvaluationResultRequest();
        describeEvaluationResultRequest.setId("");
        DescribeEvaluationResultResponse response = apmClient.describeEvaluationResult(describeEvaluationResultRequest);
        System.out.println(response);
    }
    /**
     * describeEvaluationResultGroups
     *
     */
    @Test
    public void describeEvaluationResultGroupsTest() {
        DescribeEvaluationResultGroupsRequest describeEvaluationResultGroupsRequest = new DescribeEvaluationResultGroupsRequest();
        describeEvaluationResultGroupsRequest.setEvaluationRunId("");
        describeEvaluationResultGroupsRequest.setService("");
        describeEvaluationResultGroupsRequest.setEvaluatorName("");
        describeEvaluationResultGroupsRequest.setSessionId("");
        describeEvaluationResultGroupsRequest.setTraceId("");
        describeEvaluationResultGroupsRequest.setDatasetRecordId("");
        describeEvaluationResultGroupsRequest.setDataInput("");
        describeEvaluationResultGroupsRequest.setScoreValues(new ArrayList<>());
        describeEvaluationResultGroupsRequest.setState("");
        describeEvaluationResultGroupsRequest.setBeginTimestamp(0L);
        describeEvaluationResultGroupsRequest.setEndTimestamp(0L);
        describeEvaluationResultGroupsRequest.setMinNormalizedScore(0.0);
        describeEvaluationResultGroupsRequest.setMaxNormalizedScore(0.0);
        describeEvaluationResultGroupsRequest.setMinNormalizedScoreAvg(0.0);
        describeEvaluationResultGroupsRequest.setMaxNormalizedScoreAvg(0.0);
        describeEvaluationResultGroupsRequest.setPageNo(0);
        describeEvaluationResultGroupsRequest.setPageSize(0);
        DescribeEvaluationResultGroupsResponse response = apmClient.describeEvaluationResultGroups(describeEvaluationResultGroupsRequest);
        System.out.println(response);
    }
    /**
     * describeEvaluationResults
     *
     */
    @Test
    public void describeEvaluationResultsTest() {
        DescribeEvaluationResultsRequest describeEvaluationResultsRequest = new DescribeEvaluationResultsRequest();
        describeEvaluationResultsRequest.setEvaluationRunId("");
        describeEvaluationResultsRequest.setService("");
        describeEvaluationResultsRequest.setEvaluatorName("");
        describeEvaluationResultsRequest.setSessionId("");
        describeEvaluationResultsRequest.setTraceId("");
        describeEvaluationResultsRequest.setDatasetRecordId("");
        describeEvaluationResultsRequest.setDataInput("");
        describeEvaluationResultsRequest.setScoreValues(new ArrayList<>());
        describeEvaluationResultsRequest.setState("");
        describeEvaluationResultsRequest.setBeginTimestamp(0L);
        describeEvaluationResultsRequest.setEndTimestamp(0L);
        describeEvaluationResultsRequest.setMinNormalizedScore(0.0);
        describeEvaluationResultsRequest.setMaxNormalizedScore(0.0);
        describeEvaluationResultsRequest.setLimit(0);
        describeEvaluationResultsRequest.setMarker("");
        DescribeEvaluationResultsResponse response = apmClient.describeEvaluationResults(describeEvaluationResultsRequest);
        System.out.println(response);
    }
    /**
     * describeEvaluationRun
     *
     */
    @Test
    public void describeEvaluationRunTest() {
        DescribeEvaluationRunRequest describeEvaluationRunRequest = new DescribeEvaluationRunRequest();
        describeEvaluationRunRequest.setId("");
        DescribeEvaluationRunResponse response = apmClient.describeEvaluationRun(describeEvaluationRunRequest);
        System.out.println(response);
    }
    /**
     * describeEvaluationRunOverview
     *
     */
    @Test
    public void describeEvaluationRunOverviewTest() {
        DescribeEvaluationRunOverviewRequest describeEvaluationRunOverviewRequest = new DescribeEvaluationRunOverviewRequest();
        describeEvaluationRunOverviewRequest.setEvaluationRunId("");
        describeEvaluationRunOverviewRequest.setBeginTimestamp(0L);
        describeEvaluationRunOverviewRequest.setEndTimestamp(0L);
        DescribeEvaluationRunOverviewResponse response = apmClient.describeEvaluationRunOverview(describeEvaluationRunOverviewRequest);
        System.out.println(response);
    }
    /**
     * describeEvaluationRuns
     *
     */
    @Test
    public void describeEvaluationRunsTest() {
        DescribeEvaluationRunsRequest describeEvaluationRunsRequest = new DescribeEvaluationRunsRequest();
        describeEvaluationRunsRequest.setEvaluationStrategyId("");
        describeEvaluationRunsRequest.setName("");
        describeEvaluationRunsRequest.setState("");
        describeEvaluationRunsRequest.setLlmApiIds(new ArrayList<>());
        describeEvaluationRunsRequest.setMode("");
        describeEvaluationRunsRequest.setOrderBy("");
        describeEvaluationRunsRequest.setOrder("");
        describeEvaluationRunsRequest.setPageNo(0);
        describeEvaluationRunsRequest.setPageSize(0);
        DescribeEvaluationRunsResponse response = apmClient.describeEvaluationRuns(describeEvaluationRunsRequest);
        System.out.println(response);
    }
    /**
     * describeEvaluationStrategies
     *
     */
    @Test
    public void describeEvaluationStrategiesTest() {
        DescribeEvaluationStrategiesRequest describeEvaluationStrategiesRequest = new DescribeEvaluationStrategiesRequest();
        describeEvaluationStrategiesRequest.setName("");
        describeEvaluationStrategiesRequest.setDatasource(null);
        describeEvaluationStrategiesRequest.setOrderBy("");
        describeEvaluationStrategiesRequest.setOrder("");
        describeEvaluationStrategiesRequest.setPageNo(0);
        describeEvaluationStrategiesRequest.setPageSize(0);
        DescribeEvaluationStrategiesResponse response = apmClient.describeEvaluationStrategies(describeEvaluationStrategiesRequest);
        System.out.println(response);
    }
    /**
     * describeEvaluationStrategy
     *
     */
    @Test
    public void describeEvaluationStrategyTest() {
        DescribeEvaluationStrategyRequest describeEvaluationStrategyRequest = new DescribeEvaluationStrategyRequest();
        describeEvaluationStrategyRequest.setId("");
        DescribeEvaluationStrategyResponse response = apmClient.describeEvaluationStrategy(describeEvaluationStrategyRequest);
        System.out.println(response);
    }
    /**
     * describeEvaluator
     *
     */
    @Test
    public void describeEvaluatorTest() {
        DescribeEvaluatorRequest describeEvaluatorRequest = new DescribeEvaluatorRequest();
        describeEvaluatorRequest.setId("");
        DescribeEvaluatorResponse response = apmClient.describeEvaluator(describeEvaluatorRequest);
        System.out.println(response);
    }
    /**
     * describeEvaluatorTags
     *
     */
    @Test
    public void describeEvaluatorTagsTest() {
        DescribeEvaluatorTagsRequest describeEvaluatorTagsRequest = new DescribeEvaluatorTagsRequest();
        describeEvaluatorTagsRequest.setName("");
        describeEvaluatorTagsRequest.setEvaluatorName("");
        describeEvaluatorTagsRequest.setSource("");
        describeEvaluatorTagsRequest.setPageNo(0);
        describeEvaluatorTagsRequest.setPageSize(0);
        DescribeEvaluatorTagsResponse response = apmClient.describeEvaluatorTags(describeEvaluatorTagsRequest);
        System.out.println(response);
    }
    /**
     * describeEvaluators
     *
     */
    @Test
    public void describeEvaluatorsTest() {
        DescribeEvaluatorsRequest describeEvaluatorsRequest = new DescribeEvaluatorsRequest();
        describeEvaluatorsRequest.setName("");
        describeEvaluatorsRequest.setSource("");
        describeEvaluatorsRequest.setTag("");
        describeEvaluatorsRequest.setGranules(new ArrayList<>());
        describeEvaluatorsRequest.setSkillIds(new ArrayList<>());
        describeEvaluatorsRequest.setMethod("");
        describeEvaluatorsRequest.setScoreTypes("");
        describeEvaluatorsRequest.setOrderBy("");
        describeEvaluatorsRequest.setOrder("");
        describeEvaluatorsRequest.setPageNo(0);
        describeEvaluatorsRequest.setPageSize(0);
        DescribeEvaluatorsResponse response = apmClient.describeEvaluators(describeEvaluatorsRequest);
        System.out.println(response);
    }
    /**
     * describeExceptions
     *
     */
    @Test
    public void describeExceptionsTest() {
        DescribeExceptionsRequest describeExceptionsRequest = new DescribeExceptionsRequest();
        describeExceptionsRequest.setBeginDatetime("");
        describeExceptionsRequest.setEndDatetime("");
        describeExceptionsRequest.setService("");
        describeExceptionsRequest.setExceptions(new ArrayList<>());
        DescribeExceptionsResponse response = apmClient.describeExceptions(describeExceptionsRequest);
        System.out.println(response);
    }
    /**
     * describeExperimentResults
     *
     */
    @Test
    public void describeExperimentResultsTest() {
        DescribeExperimentResultsRequest describeExperimentResultsRequest = new DescribeExperimentResultsRequest();
        describeExperimentResultsRequest.setExperimentRunId("");
        describeExperimentResultsRequest.setState("");
        describeExperimentResultsRequest.setEvaluationState("");
        describeExperimentResultsRequest.setEvaluationResults(new ArrayList<>());
        describeExperimentResultsRequest.setDatasetRecords(new ArrayList<>());
        describeExperimentResultsRequest.setMarker("");
        describeExperimentResultsRequest.setDatasetRecordId("");
        DescribeExperimentResultsResponse response = apmClient.describeExperimentResults(describeExperimentResultsRequest);
        System.out.println(response);
    }
    /**
     * describeExperimentResultsStatistics
     *
     */
    @Test
    public void describeExperimentResultsStatisticsTest() {
        DescribeExperimentResultsStatisticsRequest describeExperimentResultsStatisticsRequest = new DescribeExperimentResultsStatisticsRequest();
        describeExperimentResultsStatisticsRequest.setExperimentRunId("");
        describeExperimentResultsStatisticsRequest.setEvaluatorId("");
        DescribeExperimentResultsStatisticsResponse response = apmClient.describeExperimentResultsStatistics(describeExperimentResultsStatisticsRequest);
        System.out.println(response);
    }
    /**
     * describeExperimentRun
     *
     */
    @Test
    public void describeExperimentRunTest() {
        DescribeExperimentRunRequest describeExperimentRunRequest = new DescribeExperimentRunRequest();
        describeExperimentRunRequest.setId("");
        DescribeExperimentRunResponse response = apmClient.describeExperimentRun(describeExperimentRunRequest);
        System.out.println(response);
    }
    /**
     * describeExperimentRuns
     *
     */
    @Test
    public void describeExperimentRunsTest() {
        DescribeExperimentRunsRequest describeExperimentRunsRequest = new DescribeExperimentRunsRequest();
        describeExperimentRunsRequest.setExperimentStrategyId("");
        describeExperimentRunsRequest.setExecuteType("");
        describeExperimentRunsRequest.setDatasetId("");
        describeExperimentRunsRequest.setState("");
        describeExperimentRunsRequest.setName("");
        describeExperimentRunsRequest.setEvaluatorId("");
        describeExperimentRunsRequest.setTargetLlmId("");
        describeExperimentRunsRequest.setTargetAgentId("");
        describeExperimentRunsRequest.setIds(new ArrayList<>());
        describeExperimentRunsRequest.setBeginTimestamp("");
        describeExperimentRunsRequest.setEndTimestamp("");
        describeExperimentRunsRequest.setOrderBy("");
        describeExperimentRunsRequest.setOrder("");
        describeExperimentRunsRequest.setPageNo(0);
        describeExperimentRunsRequest.setPageSize(0);
        DescribeExperimentRunsResponse response = apmClient.describeExperimentRuns(describeExperimentRunsRequest);
        System.out.println(response);
    }
    /**
     * describeExperimentStrategies
     *
     */
    @Test
    public void describeExperimentStrategiesTest() {
        DescribeExperimentStrategiesRequest describeExperimentStrategiesRequest = new DescribeExperimentStrategiesRequest();
        describeExperimentStrategiesRequest.setName("");
        describeExperimentStrategiesRequest.setDatasetId("");
        describeExperimentStrategiesRequest.setEvaluationLlmApiId("");
        describeExperimentStrategiesRequest.setOrderBy("");
        describeExperimentStrategiesRequest.setOrder("");
        describeExperimentStrategiesRequest.setPageNo(0);
        describeExperimentStrategiesRequest.setPageSize(0);
        DescribeExperimentStrategiesResponse response = apmClient.describeExperimentStrategies(describeExperimentStrategiesRequest);
        System.out.println(response);
    }
    /**
     * describeExperimentStrategy
     *
     */
    @Test
    public void describeExperimentStrategyTest() {
        DescribeExperimentStrategyRequest describeExperimentStrategyRequest = new DescribeExperimentStrategyRequest();
        describeExperimentStrategyRequest.setId("");
        DescribeExperimentStrategyResponse response = apmClient.describeExperimentStrategy(describeExperimentStrategyRequest);
        System.out.println(response);
    }
    /**
     * describeExperimentStrategyStatistics
     *
     */
    @Test
    public void describeExperimentStrategyStatisticsTest() {
        DescribeExperimentStrategyStatisticsRequest describeExperimentStrategyStatisticsRequest = new DescribeExperimentStrategyStatisticsRequest();
        describeExperimentStrategyStatisticsRequest.setId("");
        describeExperimentStrategyStatisticsRequest.setBeginTimestamp("");
        describeExperimentStrategyStatisticsRequest.setEndTimestamp("");
        DescribeExperimentStrategyStatisticsResponse response = apmClient.describeExperimentStrategyStatistics(describeExperimentStrategyStatisticsRequest);
        System.out.println(response);
    }
    /**
     * describeLLMDimensionValues
     *
     */
    @Test
    public void describeLLMDimensionValuesTest() {
        DescribeLLMDimensionValuesRequest describeLLMDimensionValuesRequest = new DescribeLLMDimensionValuesRequest();
        describeLLMDimensionValuesRequest.setBeginDatetime("");
        describeLLMDimensionValuesRequest.setEndDatetime("");
        describeLLMDimensionValuesRequest.setKey("");
        describeLLMDimensionValuesRequest.setFilters(new ArrayList<>());
        DescribeLLMDimensionValuesResponse response = apmClient.describeLLMDimensionValues(describeLLMDimensionValuesRequest);
        System.out.println(response);
    }
    /**
     * describeLLMMetricData
     *
     */
    @Test
    public void describeLLMMetricDataTest() {
        DescribeLLMMetricDataRequest describeLLMMetricDataRequest = new DescribeLLMMetricDataRequest();
        describeLLMMetricDataRequest.setBeginDatetime("");
        describeLLMMetricDataRequest.setEndDatetime("");
        describeLLMMetricDataRequest.setMetrics(new ArrayList<>());
        describeLLMMetricDataRequest.setFilters(new ArrayList<>());
        describeLLMMetricDataRequest.setGroupBy(new ArrayList<>());
        describeLLMMetricDataRequest.setOrderBy("");
        describeLLMMetricDataRequest.setOrder("");
        describeLLMMetricDataRequest.setLimit(0);
        describeLLMMetricDataRequest.setPeriodSeconds(0);
        describeLLMMetricDataRequest.setAggregate(new ArrayList<>());
        DescribeLLMMetricDataResponse response = apmClient.describeLLMMetricData(describeLLMMetricDataRequest);
        System.out.println(response);
    }
    /**
     * describeLLMServices
     *
     */
    @Test
    public void describeLLMServicesTest() {
        DescribeLLMServicesRequest describeLLMServicesRequest = new DescribeLLMServicesRequest();
        describeLLMServicesRequest.setBeginDatetime("");
        describeLLMServicesRequest.setEndDatetime("");
        describeLLMServicesRequest.setServiceName("");
        describeLLMServicesRequest.setServiceId("");
        describeLLMServicesRequest.setEnv("");
        describeLLMServicesRequest.setTag(null);
        describeLLMServicesRequest.setOrderBy("");
        describeLLMServicesRequest.setOrder("");
        DescribeLLMServicesResponse response = apmClient.describeLLMServices(describeLLMServicesRequest);
        System.out.println(response);
    }
    /**
     * describeLLMSession
     *
     */
    @Test
    public void describeLLMSessionTest() {
        DescribeLLMSessionRequest describeLLMSessionRequest = new DescribeLLMSessionRequest();
        describeLLMSessionRequest.setSessionID("");
        describeLLMSessionRequest.setBeginDatetime("");
        describeLLMSessionRequest.setEndDatetime("");
        DescribeLLMSessionResponse response = apmClient.describeLLMSession(describeLLMSessionRequest);
        System.out.println(response);
    }
    /**
     * describeLLMSessionTraces
     *
     */
    @Test
    public void describeLLMSessionTracesTest() {
        DescribeLLMSessionTracesRequest describeLLMSessionTracesRequest = new DescribeLLMSessionTracesRequest();
        describeLLMSessionTracesRequest.setBeginDatetime("");
        describeLLMSessionTracesRequest.setEndDatetime("");
        describeLLMSessionTracesRequest.setSessionID("");
        describeLLMSessionTracesRequest.setMarker("");
        DescribeLLMSessionTracesResponse response = apmClient.describeLLMSessionTraces(describeLLMSessionTracesRequest);
        System.out.println(response);
    }
    /**
     * describeLLMSessions
     *
     */
    @Test
    public void describeLLMSessionsTest() {
        DescribeLLMSessionsRequest describeLLMSessionsRequest = new DescribeLLMSessionsRequest();
        describeLLMSessionsRequest.setBeginDatetime("");
        describeLLMSessionsRequest.setEndDatetime("");
        describeLLMSessionsRequest.setFilters(new ArrayList<>());
        describeLLMSessionsRequest.setOrderBy("");
        describeLLMSessionsRequest.setOrder("");
        describeLLMSessionsRequest.setPageNo(0);
        describeLLMSessionsRequest.setPageSize(0);
        DescribeLLMSessionsResponse response = apmClient.describeLLMSessions(describeLLMSessionsRequest);
        System.out.println(response);
    }
    /**
     * describeLLMSessionsStatistics
     *
     */
    @Test
    public void describeLLMSessionsStatisticsTest() {
        DescribeLLMSessionsStatisticsRequest describeLLMSessionsStatisticsRequest = new DescribeLLMSessionsStatisticsRequest();
        describeLLMSessionsStatisticsRequest.setBeginDatetime("");
        describeLLMSessionsStatisticsRequest.setEndDatetime("");
        describeLLMSessionsStatisticsRequest.setFilters(new ArrayList<>());
        DescribeLLMSessionsStatisticsResponse response = apmClient.describeLLMSessionsStatistics(describeLLMSessionsStatisticsRequest);
        System.out.println(response);
    }
    /**
     * describeLLMSpans
     *
     */
    @Test
    public void describeLLMSpansTest() {
        DescribeLLMSpansRequest describeLLMSpansRequest = new DescribeLLMSpansRequest();
        describeLLMSpansRequest.setBeginDatetime("");
        describeLLMSpansRequest.setEndDatetime("");
        describeLLMSpansRequest.setParseLLMInputOutput(false);
        describeLLMSpansRequest.setFilters(new ArrayList<>());
        describeLLMSpansRequest.setOrderBy("");
        describeLLMSpansRequest.setOrder("");
        describeLLMSpansRequest.setMarker("");
        DescribeLLMSpansResponse response = apmClient.describeLLMSpans(describeLLMSpansRequest);
        System.out.println(response);
    }
    /**
     * describeLLMTrace
     *
     */
    @Test
    public void describeLLMTraceTest() {
        DescribeLLMTraceRequest describeLLMTraceRequest = new DescribeLLMTraceRequest();
        describeLLMTraceRequest.setBeginDatetime("");
        describeLLMTraceRequest.setEndDatetime("");
        describeLLMTraceRequest.setTraceId("");
        describeLLMTraceRequest.setFilters(new ArrayList<>());
        describeLLMTraceRequest.setReturnHeight(false);
        DescribeLLMTraceResponse response = apmClient.describeLLMTrace(describeLLMTraceRequest);
        System.out.println(response);
    }
    /**
     * describeLLMTraces
     *
     */
    @Test
    public void describeLLMTracesTest() {
        DescribeLLMTracesRequest describeLLMTracesRequest = new DescribeLLMTracesRequest();
        describeLLMTracesRequest.setBeginDatetime("");
        describeLLMTracesRequest.setEndDatetime("");
        describeLLMTracesRequest.setFilters(new ArrayList<>());
        describeLLMTracesRequest.setOrderBy("");
        describeLLMTracesRequest.setOrder("");
        describeLLMTracesRequest.setPageNo(0);
        describeLLMTracesRequest.setPageSize(0);
        DescribeLLMTracesResponse response = apmClient.describeLLMTraces(describeLLMTracesRequest);
        System.out.println(response);
    }
    /**
     * describeLLMTracesStatistics
     *
     */
    @Test
    public void describeLLMTracesStatisticsTest() {
        DescribeLLMTracesStatisticsRequest describeLLMTracesStatisticsRequest = new DescribeLLMTracesStatisticsRequest();
        describeLLMTracesStatisticsRequest.setBeginDatetime("");
        describeLLMTracesStatisticsRequest.setEndDatetime("");
        describeLLMTracesStatisticsRequest.setFilters(new ArrayList<>());
        DescribeLLMTracesStatisticsResponse response = apmClient.describeLLMTracesStatistics(describeLLMTracesStatisticsRequest);
        System.out.println(response);
    }
    /**
     * describeLLMUsers
     *
     */
    @Test
    public void describeLLMUsersTest() {
        DescribeLLMUsersRequest describeLLMUsersRequest = new DescribeLLMUsersRequest();
        describeLLMUsersRequest.setBeginDatetime("");
        describeLLMUsersRequest.setEndDatetime("");
        describeLLMUsersRequest.setFilters(new ArrayList<>());
        describeLLMUsersRequest.setOrderBy("");
        describeLLMUsersRequest.setOrder("");
        describeLLMUsersRequest.setPageNo(0);
        describeLLMUsersRequest.setPageSize(0);
        DescribeLLMUsersResponse response = apmClient.describeLLMUsers(describeLLMUsersRequest);
        System.out.println(response);
    }
    /**
     * describeMetricData
     *
     */
    @Test
    public void describeMetricDataTest() {
        DescribeMetricDataRequest describeMetricDataRequest = new DescribeMetricDataRequest();
        describeMetricDataRequest.setAction("");
        describeMetricDataRequest.setMetrics(new ArrayList<>());
        describeMetricDataRequest.setMetricsName("");
        describeMetricDataRequest.setMetricsCompareTo(new ArrayList<>());
        describeMetricDataRequest.setMetricsFilters(new ArrayList<>());
        describeMetricDataRequest.setBeginDatetime("");
        describeMetricDataRequest.setEndDatetime("");
        describeMetricDataRequest.setFilters(new ArrayList<>());
        describeMetricDataRequest.setGroupBy(new ArrayList<>());
        describeMetricDataRequest.setOrderBy("");
        describeMetricDataRequest.setOrder("");
        describeMetricDataRequest.setLimit(0);
        describeMetricDataRequest.setPeriodSeconds(0);
        describeMetricDataRequest.setReserveEmptyDimensions(false);
        DescribeMetricDataResponse response = apmClient.describeMetricData(describeMetricDataRequest);
        System.out.println(response);
    }
    /**
     * describePipeline
     *
     */
    @Test
    public void describePipelineTest() {
        DescribePipelineRequest describePipelineRequest = new DescribePipelineRequest();
        describePipelineRequest.setId("");
        DescribePipelineResponse response = apmClient.describePipeline(describePipelineRequest);
        System.out.println(response);
    }
    /**
     * describePipelineStat
     *
     */
    @Test
    public void describePipelineStatTest() {
        DescribePipelineStatRequest describePipelineStatRequest = new DescribePipelineStatRequest();
        describePipelineStatRequest.setId("");
        DescribePipelineStatResponse response = apmClient.describePipelineStat(describePipelineStatRequest);
        System.out.println(response);
    }
    /**
     * describePipelines
     *
     */
    @Test
    public void describePipelinesTest() {
        DescribePipelinesRequest describePipelinesRequest = new DescribePipelinesRequest();
        describePipelinesRequest.setName("");
        describePipelinesRequest.setDatasetName("");
        describePipelinesRequest.setMode("");
        describePipelinesRequest.setState("");
        describePipelinesRequest.setOrderBy("");
        describePipelinesRequest.setOrder("");
        describePipelinesRequest.setPageNo(0);
        describePipelinesRequest.setPageSize(0);
        DescribePipelinesResponse response = apmClient.describePipelines(describePipelinesRequest);
        System.out.println(response);
    }
    /**
     * describeRetentionLimit
     *
     */
    @Test
    public void describeRetentionLimitTest() {
        DescribeRetentionLimitResponse response = apmClient.describeRetentionLimit();
        System.out.println(response);
    }
    /**
     * describeScoreConfig
     *
     */
    @Test
    public void describeScoreConfigTest() {
        DescribeScoreConfigRequest describeScoreConfigRequest = new DescribeScoreConfigRequest();
        describeScoreConfigRequest.setScoreConfigId("");
        DescribeScoreConfigResponse response = apmClient.describeScoreConfig(describeScoreConfigRequest);
        System.out.println(response);
    }
    /**
     * describeScoreConfigs
     *
     */
    @Test
    public void describeScoreConfigsTest() {
        DescribeScoreConfigsRequest describeScoreConfigsRequest = new DescribeScoreConfigsRequest();
        describeScoreConfigsRequest.setSource("");
        describeScoreConfigsRequest.setState("");
        describeScoreConfigsRequest.setDataType("");
        describeScoreConfigsRequest.setName("");
        describeScoreConfigsRequest.setKeyword("");
        describeScoreConfigsRequest.setOrderBy("");
        describeScoreConfigsRequest.setOrder("");
        describeScoreConfigsRequest.setPageNo(0);
        describeScoreConfigsRequest.setPageSize(0);
        DescribeScoreConfigsResponse response = apmClient.describeScoreConfigs(describeScoreConfigsRequest);
        System.out.println(response);
    }
    /**
     * describeServiceConfig
     *
     */
    @Test
    public void describeServiceConfigTest() {
        DescribeServiceConfigRequest describeServiceConfigRequest = new DescribeServiceConfigRequest();
        describeServiceConfigRequest.setServiceName("");
        DescribeServiceConfigResponse response = apmClient.describeServiceConfig(describeServiceConfigRequest);
        System.out.println(response);
    }
    /**
     * describeServicesMetrics
     *
     */
    @Test
    public void describeServicesMetricsTest() {
        DescribeServicesMetricsRequest describeServicesMetricsRequest = new DescribeServicesMetricsRequest();
        describeServicesMetricsRequest.setBeginDatetime("");
        describeServicesMetricsRequest.setEndDatetime("");
        describeServicesMetricsRequest.setServices(new ArrayList<>());
        describeServicesMetricsRequest.setMetrics(new ArrayList<>());
        describeServicesMetricsRequest.setMetricFilters(new ArrayList<>());
        DescribeServicesMetricsResponse response = apmClient.describeServicesMetrics(describeServicesMetricsRequest);
        System.out.println(response);
    }
    /**
     * describeServicesNames
     *
     */
    @Test
    public void describeServicesNamesTest() {
        DescribeServicesNamesRequest describeServicesNamesRequest = new DescribeServicesNamesRequest();
        describeServicesNamesRequest.setBeginDatetime("");
        describeServicesNamesRequest.setEndDatetime("");
        describeServicesNamesRequest.setServiceName("");
        describeServicesNamesRequest.setServiceId("");
        describeServicesNamesRequest.setLanguage("");
        describeServicesNamesRequest.setEnv("");
        describeServicesNamesRequest.setSource("");
        describeServicesNamesRequest.setTag(null);
        describeServicesNamesRequest.setOrderBy("");
        describeServicesNamesRequest.setOrder("");
        describeServicesNamesRequest.setMetricFilters(new ArrayList<>());
        DescribeServicesNamesResponse response = apmClient.describeServicesNames(describeServicesNamesRequest);
        System.out.println(response);
    }
    /**
     * describeSkill
     *
     */
    @Test
    public void describeSkillTest() {
        DescribeSkillRequest describeSkillRequest = new DescribeSkillRequest();
        describeSkillRequest.setId("");
        DescribeSkillResponse response = apmClient.describeSkill(describeSkillRequest);
        System.out.println(response);
    }
    /**
     * describeSkills
     *
     */
    @Test
    public void describeSkillsTest() {
        DescribeSkillsRequest describeSkillsRequest = new DescribeSkillsRequest();
        describeSkillsRequest.setName("");
        describeSkillsRequest.setIds(new ArrayList<>());
        describeSkillsRequest.setSource("");
        describeSkillsRequest.setOrderBy("");
        describeSkillsRequest.setOrder("");
        describeSkillsRequest.setPageNo(0);
        describeSkillsRequest.setPageSize(0);
        DescribeSkillsResponse response = apmClient.describeSkills(describeSkillsRequest);
        System.out.println(response);
    }
    /**
     * describeSpanFieldValues
     *
     */
    @Test
    public void describeSpanFieldValuesTest() {
        DescribeSpanFieldValuesRequest describeSpanFieldValuesRequest = new DescribeSpanFieldValuesRequest();
        describeSpanFieldValuesRequest.setAction("");
        describeSpanFieldValuesRequest.setBeginDatetime("");
        describeSpanFieldValuesRequest.setEndDatetime("");
        describeSpanFieldValuesRequest.setKey("");
        describeSpanFieldValuesRequest.setFilters(new ArrayList<>());
        DescribeSpanFieldValuesResponse response = apmClient.describeSpanFieldValues(describeSpanFieldValuesRequest);
        System.out.println(response);
    }
    /**
     * describeSpans
     *
     */
    @Test
    public void describeSpansTest() {
        DescribeSpansRequest describeSpansRequest = new DescribeSpansRequest();
        describeSpansRequest.setAction("");
        describeSpansRequest.setBeginDatetime("");
        describeSpansRequest.setEndDatetime("");
        describeSpansRequest.setFilters(new ArrayList<>());
        describeSpansRequest.setOrderBy("");
        describeSpansRequest.setOrder("");
        describeSpansRequest.setMarker("");
        DescribeSpansResponse response = apmClient.describeSpans(describeSpansRequest);
        System.out.println(response);
    }
    /**
     * describeTopology
     *
     */
    @Test
    public void describeTopologyTest() {
        DescribeTopologyRequest describeTopologyRequest = new DescribeTopologyRequest();
        describeTopologyRequest.setAction("");
        describeTopologyRequest.setServiceName("");
        describeTopologyRequest.setEnv("");
        describeTopologyRequest.setBeginDatetime("");
        describeTopologyRequest.setEndDatetime("");
        DescribeTopologyResponse response = apmClient.describeTopology(describeTopologyRequest);
        System.out.println(response);
    }
    /**
     * describeTrace
     *
     */
    @Test
    public void describeTraceTest() {
        DescribeTraceRequest describeTraceRequest = new DescribeTraceRequest();
        describeTraceRequest.setAction("");
        describeTraceRequest.setSpanDatetime("");
        describeTraceRequest.setBeginDatetime("");
        describeTraceRequest.setEndDatetime("");
        describeTraceRequest.setTraceId("");
        describeTraceRequest.setFilters(new ArrayList<>());
        describeTraceRequest.setReturnHeight(false);
        DescribeTraceResponse response = apmClient.describeTrace(describeTraceRequest);
        System.out.println(response);
    }
    /**
     * describeTraceMetricData
     *
     */
    @Test
    public void describeTraceMetricDataTest() {
        DescribeTraceMetricDataRequest describeTraceMetricDataRequest = new DescribeTraceMetricDataRequest();
        describeTraceMetricDataRequest.setAction("");
        describeTraceMetricDataRequest.setBeginDatetime("");
        describeTraceMetricDataRequest.setEndDatetime("");
        describeTraceMetricDataRequest.setMetrics(new ArrayList<>());
        describeTraceMetricDataRequest.setMetricsName("");
        describeTraceMetricDataRequest.setFilters(new ArrayList<>());
        describeTraceMetricDataRequest.setGroupBy(new ArrayList<>());
        describeTraceMetricDataRequest.setPeriodSeconds(0);
        describeTraceMetricDataRequest.setAggregate(new ArrayList<>());
        DescribeTraceMetricDataResponse response = apmClient.describeTraceMetricData(describeTraceMetricDataRequest);
        System.out.println(response);
    }
    /**
     * describeTrajectories
     *
     */
    @Test
    public void describeTrajectoriesTest() {
        DescribeTrajectoriesRequest describeTrajectoriesRequest = new DescribeTrajectoriesRequest();
        describeTrajectoriesRequest.setBeginTime("");
        describeTrajectoriesRequest.setEndTime("");
        describeTrajectoriesRequest.setFilters(new ArrayList<>());
        describeTrajectoriesRequest.setOrderBy("");
        describeTrajectoriesRequest.setOrder("");
        describeTrajectoriesRequest.setMarker("");
        DescribeTrajectoriesResponse response = apmClient.describeTrajectories(describeTrajectoriesRequest);
        System.out.println(response);
    }
    /**
     * describeTrajectory
     *
     */
    @Test
    public void describeTrajectoryTest() {
        DescribeTrajectoryRequest describeTrajectoryRequest = new DescribeTrajectoryRequest();
        describeTrajectoryRequest.setStartTime("");
        describeTrajectoryRequest.setTraceId("");
        DescribeTrajectoryResponse response = apmClient.describeTrajectory(describeTrajectoryRequest);
        System.out.println(response);
    }
    /**
     * describeTrajectoryPipeline
     *
     */
    @Test
    public void describeTrajectoryPipelineTest() {
        DescribeTrajectoryPipelineResponse response = apmClient.describeTrajectoryPipeline();
        System.out.println(response);
    }
    /**
     * exportAnnotationQueueItems
     *
     */
    @Test
    public void exportAnnotationQueueItemsTest() {
        ExportAnnotationQueueItemsRequest exportAnnotationQueueItemsRequest = new ExportAnnotationQueueItemsRequest();
        exportAnnotationQueueItemsRequest.setQueueId("");
        exportAnnotationQueueItemsRequest.setTraceIds(new ArrayList<>());
        exportAnnotationQueueItemsRequest.setExportFormat("");
        ExportAnnotationQueueItemsResponse response = apmClient.exportAnnotationQueueItems(exportAnnotationQueueItemsRequest);
        System.out.println(response);
    }
    /**
     * exportCompareExperimentResults
     *
     */
    @Test
    public void exportCompareExperimentResultsTest() {
        ExportCompareExperimentResultsRequest exportCompareExperimentResultsRequest = new ExportCompareExperimentResultsRequest();
        exportCompareExperimentResultsRequest.setBaseExperimentRunId("");
        exportCompareExperimentResultsRequest.setCompareExprimentRunIds(new ArrayList<>());
        exportCompareExperimentResultsRequest.setDatasetRecordId("");
        exportCompareExperimentResultsRequest.setState("");
        exportCompareExperimentResultsRequest.setEvaluationState("");
        exportCompareExperimentResultsRequest.setEvaluationResults(new ArrayList<>());
        exportCompareExperimentResultsRequest.setEvaluationResultsDelta(new ArrayList<>());
        exportCompareExperimentResultsRequest.setDatasetRecords(new ArrayList<>());
        exportCompareExperimentResultsRequest.setExportFormat("");
        exportCompareExperimentResultsRequest.setExportContents(new ArrayList<>());
        ExportCompareExperimentResultsResponse response = apmClient.exportCompareExperimentResults(exportCompareExperimentResultsRequest);
        System.out.println(response);
    }
    /**
     * exportDatasetRecords
     *
     */
    @Test
    public void exportDatasetRecordsTest() {
        ExportDatasetRecordsRequest exportDatasetRecordsRequest = new ExportDatasetRecordsRequest();
        exportDatasetRecordsRequest.setId("");
        exportDatasetRecordsRequest.setQuery("");
        exportDatasetRecordsRequest.setExportFormat("");
        exportDatasetRecordsRequest.setExportCount(0);
        ExportDatasetRecordsResponse response = apmClient.exportDatasetRecords(exportDatasetRecordsRequest);
        System.out.println(response);
    }
    /**
     * exportExperimentResults
     *
     */
    @Test
    public void exportExperimentResultsTest() {
        ExportExperimentResultsRequest exportExperimentResultsRequest = new ExportExperimentResultsRequest();
        exportExperimentResultsRequest.setExperimentRunId("");
        exportExperimentResultsRequest.setDatasetRecordId("");
        exportExperimentResultsRequest.setState("");
        exportExperimentResultsRequest.setEvaluationState("");
        exportExperimentResultsRequest.setEvaluationResults(new ArrayList<>());
        exportExperimentResultsRequest.setDatasetRecords(new ArrayList<>());
        exportExperimentResultsRequest.setExportFormat("");
        exportExperimentResultsRequest.setExportContents(new ArrayList<>());
        ExportExperimentResultsResponse response = apmClient.exportExperimentResults(exportExperimentResultsRequest);
        System.out.println(response);
    }
    /**
     * exportTrajectories
     *
     */
    @Test
    public void exportTrajectoriesTest() {
        ExportTrajectoriesRequest exportTrajectoriesRequest = new ExportTrajectoriesRequest();
        exportTrajectoriesRequest.setBeginTime("");
        exportTrajectoriesRequest.setEndTime("");
        exportTrajectoriesRequest.setFilters(new ArrayList<>());
        exportTrajectoriesRequest.setOrderBy("");
        exportTrajectoriesRequest.setOrder("");
        exportTrajectoriesRequest.setExportFormat("");
        exportTrajectoriesRequest.setExportCount(0);
        ExportTrajectoriesResponse response = apmClient.exportTrajectories(exportTrajectoriesRequest);
        System.out.println(response);
    }
    /**
     * previewDatasetRecords
     *
     */
    @Test
    public void previewDatasetRecordsTest() {
        PreviewDatasetRecordsRequest previewDatasetRecordsRequest = new PreviewDatasetRecordsRequest();
        previewDatasetRecordsRequest.setServiceNames(new ArrayList<>());
        previewDatasetRecordsRequest.setQuery("");
        previewDatasetRecordsRequest.setGranule("");
        previewDatasetRecordsRequest.setBeginTimestamp("");
        previewDatasetRecordsRequest.setEndTimestamp("");
        previewDatasetRecordsRequest.setColumnMapping(null);
        previewDatasetRecordsRequest.setLimit(0);
        previewDatasetRecordsRequest.setTraceId("");
        previewDatasetRecordsRequest.setTraceStartTimestamp("");
        PreviewDatasetRecordsResponse response = apmClient.previewDatasetRecords(previewDatasetRecordsRequest);
        System.out.println(response);
    }
    /**
     * saveAnnotation
     *
     */
    @Test
    public void saveAnnotationTest() {
        SaveAnnotationRequest saveAnnotationRequest = new SaveAnnotationRequest();
        saveAnnotationRequest.setTraceId("");
        saveAnnotationRequest.setStartTime("");
        saveAnnotationRequest.setEndTime("");
        saveAnnotationRequest.setQueueId("");
        saveAnnotationRequest.setScores(new ArrayList<>());
        SaveAnnotationResponse response = apmClient.saveAnnotation(saveAnnotationRequest);
        System.out.println(response);
    }
    /**
     * updateAgentApi
     *
     */
    @Test
    public void updateAgentApiTest() {
        UpdateAgentApiRequest updateAgentApiRequest = new UpdateAgentApiRequest();
        updateAgentApiRequest.setId("");
        updateAgentApiRequest.setName("");
        updateAgentApiRequest.setDescription("");
        updateAgentApiRequest.setEndpoint("");
        updateAgentApiRequest.setNetworkType("");
        updateAgentApiRequest.setPrivateNetwork(null);
        updateAgentApiRequest.setHeaders(new ArrayList<>());
        updateAgentApiRequest.setMaxRequestsPerSecond(0L);
        updateAgentApiRequest.setTimeoutMilliSeconds(0L);
        updateAgentApiRequest.setMaxRetries(0L);
        UpdateAgentApiResponse response = apmClient.updateAgentApi(updateAgentApiRequest);
        System.out.println(response);
    }
    /**
     * updateAnnotationQueue
     *
     */
    @Test
    public void updateAnnotationQueueTest() {
        UpdateAnnotationQueueRequest updateAnnotationQueueRequest = new UpdateAnnotationQueueRequest();
        updateAnnotationQueueRequest.setQueueId("");
        updateAnnotationQueueRequest.setName("");
        updateAnnotationQueueRequest.setDescription("");
        updateAnnotationQueueRequest.setScoreConfigIds(new ArrayList<>());
        updateAnnotationQueueRequest.setRequiredScoreConfigIds(new ArrayList<>());
        updateAnnotationQueueRequest.setReasonEnabledScoreConfigIds(new ArrayList<>());
        updateAnnotationQueueRequest.setReasonRequiredScoreConfigIds(new ArrayList<>());
        UpdateAnnotationQueueResponse response = apmClient.updateAnnotationQueue(updateAnnotationQueueRequest);
        System.out.println(response);
    }
    /**
     * updateDataset
     *
     */
    @Test
    public void updateDatasetTest() {
        UpdateDatasetRequest updateDatasetRequest = new UpdateDatasetRequest();
        updateDatasetRequest.setId("");
        updateDatasetRequest.setName("");
        updateDatasetRequest.setDescription("");
        UpdateDatasetResponse response = apmClient.updateDataset(updateDatasetRequest);
        System.out.println(response);
    }
    /**
     * updateDatasetRecords
     *
     */
    @Test
    public void updateDatasetRecordsTest() {
        UpdateDatasetRecordsRequest updateDatasetRecordsRequest = new UpdateDatasetRecordsRequest();
        updateDatasetRecordsRequest.setId("");
        updateDatasetRecordsRequest.setRecords(new ArrayList<>());
        UpdateDatasetRecordsResponse response = apmClient.updateDatasetRecords(updateDatasetRecordsRequest);
        System.out.println(response);
    }
    /**
     * updateEvaluationLLMApi
     *
     */
    @Test
    public void updateEvaluationLLMApiTest() {
        UpdateEvaluationLLMApiRequest updateEvaluationLLMApiRequest = new UpdateEvaluationLLMApiRequest();
        updateEvaluationLLMApiRequest.setId("");
        updateEvaluationLLMApiRequest.setName("");
        updateEvaluationLLMApiRequest.setDescription("");
        updateEvaluationLLMApiRequest.setProtocol("");
        updateEvaluationLLMApiRequest.setEndpoint("");
        updateEvaluationLLMApiRequest.setApiKey("");
        updateEvaluationLLMApiRequest.setModelName("");
        updateEvaluationLLMApiRequest.setTimeoutSeconds(0.0);
        updateEvaluationLLMApiRequest.setMaxPromptTokenCount(0);
        updateEvaluationLLMApiRequest.setMaxCompletionTokenCount(0);
        UpdateEvaluationLLMApiResponse response = apmClient.updateEvaluationLLMApi(updateEvaluationLLMApiRequest);
        System.out.println(response);
    }
    /**
     * updateEvaluationRunStatus
     *
     */
    @Test
    public void updateEvaluationRunStatusTest() {
        UpdateEvaluationRunStatusRequest updateEvaluationRunStatusRequest = new UpdateEvaluationRunStatusRequest();
        updateEvaluationRunStatusRequest.setId("");
        updateEvaluationRunStatusRequest.setState("");
        UpdateEvaluationRunStatusResponse response = apmClient.updateEvaluationRunStatus(updateEvaluationRunStatusRequest);
        System.out.println(response);
    }
    /**
     * updateEvaluationStrategy
     *
     */
    @Test
    public void updateEvaluationStrategyTest() {
        UpdateEvaluationStrategyRequest updateEvaluationStrategyRequest = new UpdateEvaluationStrategyRequest();
        updateEvaluationStrategyRequest.setId("");
        updateEvaluationStrategyRequest.setDatasource(null);
        UpdateEvaluationStrategyResponse response = apmClient.updateEvaluationStrategy(updateEvaluationStrategyRequest);
        System.out.println(response);
    }
    /**
     * updateEvaluator
     *
     */
    @Test
    public void updateEvaluatorTest() {
        UpdateEvaluatorRequest updateEvaluatorRequest = new UpdateEvaluatorRequest();
        updateEvaluatorRequest.setId("");
        updateEvaluatorRequest.setName("");
        updateEvaluatorRequest.setDescription("");
        updateEvaluatorRequest.setTags(new ArrayList<>());
        updateEvaluatorRequest.setMethod("");
        updateEvaluatorRequest.setGranules(new ArrayList<>());
        updateEvaluatorRequest.setJudgement(null);
        UpdateEvaluatorResponse response = apmClient.updateEvaluator(updateEvaluatorRequest);
        System.out.println(response);
    }
    /**
     * updateExperimentRun
     *
     */
    @Test
    public void updateExperimentRunTest() {
        UpdateExperimentRunRequest updateExperimentRunRequest = new UpdateExperimentRunRequest();
        updateExperimentRunRequest.setId("");
        updateExperimentRunRequest.setState("");
        updateExperimentRunRequest.setReason("");
        updateExperimentRunRequest.setStatistics(null);
        UpdateExperimentRunResponse response = apmClient.updateExperimentRun(updateExperimentRunRequest);
        System.out.println(response);
    }
    /**
     * updateExperimentRunStatisticsDelta
     *
     */
    @Test
    public void updateExperimentRunStatisticsDeltaTest() {
        UpdateExperimentRunStatisticsDeltaRequest updateExperimentRunStatisticsDeltaRequest = new UpdateExperimentRunStatisticsDeltaRequest();
        updateExperimentRunStatisticsDeltaRequest.setId("");
        updateExperimentRunStatisticsDeltaRequest.setSuccessResultCount(0L);
        updateExperimentRunStatisticsDeltaRequest.setFailedResultCount(0L);
        updateExperimentRunStatisticsDeltaRequest.setInputTokenCount(0L);
        updateExperimentRunStatisticsDeltaRequest.setOutputTokenCount(0L);
        UpdateExperimentRunStatisticsDeltaResponse response = apmClient.updateExperimentRunStatisticsDelta(updateExperimentRunStatisticsDeltaRequest);
        System.out.println(response);
    }
    /**
     * updateExperimentStrategy
     *
     */
    @Test
    public void updateExperimentStrategyTest() {
        UpdateExperimentStrategyRequest updateExperimentStrategyRequest = new UpdateExperimentStrategyRequest();
        updateExperimentStrategyRequest.setId("");
        updateExperimentStrategyRequest.setName("");
        updateExperimentStrategyRequest.setDescription("");
        updateExperimentStrategyRequest.setDatasetId("");
        updateExperimentStrategyRequest.setEvaluation(null);
        UpdateExperimentStrategyResponse response = apmClient.updateExperimentStrategy(updateExperimentStrategyRequest);
        System.out.println(response);
    }
    /**
     * updatePipelineState
     *
     */
    @Test
    public void updatePipelineStateTest() {
        UpdatePipelineStateRequest updatePipelineStateRequest = new UpdatePipelineStateRequest();
        updatePipelineStateRequest.setId("");
        updatePipelineStateRequest.setState("");
        UpdatePipelineStateResponse response = apmClient.updatePipelineState(updatePipelineStateRequest);
        System.out.println(response);
    }
    /**
     * updateScoreConfig
     *
     */
    @Test
    public void updateScoreConfigTest() {
        UpdateScoreConfigRequest updateScoreConfigRequest = new UpdateScoreConfigRequest();
        updateScoreConfigRequest.setScoreConfigId("");
        updateScoreConfigRequest.setState("");
        updateScoreConfigRequest.setName("");
        updateScoreConfigRequest.setDescription("");
        updateScoreConfigRequest.setRule("");
        updateScoreConfigRequest.setEnumValues(new ArrayList<>());
        updateScoreConfigRequest.setMultiSelect(false);
        updateScoreConfigRequest.setMin(0.0);
        updateScoreConfigRequest.setMax(0.0);
        UpdateScoreConfigResponse response = apmClient.updateScoreConfig(updateScoreConfigRequest);
        System.out.println(response);
    }
    /**
     * updateServiceConfig
     *
     */
    @Test
    public void updateServiceConfigTest() {
        UpdateServiceConfigRequest updateServiceConfigRequest = new UpdateServiceConfigRequest();
        updateServiceConfigRequest.setServiceNames(new ArrayList<>());
        updateServiceConfigRequest.setSampleConfig(null);
        updateServiceConfigRequest.setLoggingConfig(null);
        updateServiceConfigRequest.setRequestConfig(null);
        updateServiceConfigRequest.setTopoConfig(null);
        updateServiceConfigRequest.setMllmResourceDumpConfig(null);
        UpdateServiceConfigResponse response = apmClient.updateServiceConfig(updateServiceConfigRequest);
        System.out.println(response);
    }
    /**
     * updateSkill
     *
     */
    @Test
    public void updateSkillTest() {
        UpdateSkillRequest updateSkillRequest = new UpdateSkillRequest();
        updateSkillRequest.setId("");
        updateSkillRequest.setDescription("");
        updateSkillRequest.setApmFile(null);
        UpdateSkillResponse response = apmClient.updateSkill(updateSkillRequest);
        System.out.println(response);
    }
    /**
     * updateTrajectoryPipelineState
     *
     */
    @Test
    public void updateTrajectoryPipelineStateTest() {
        UpdateTrajectoryPipelineStateRequest updateTrajectoryPipelineStateRequest = new UpdateTrajectoryPipelineStateRequest();
        updateTrajectoryPipelineStateRequest.setState("");
        UpdateTrajectoryPipelineStateResponse response = apmClient.updateTrajectoryPipelineState(updateTrajectoryPipelineStateRequest);
        System.out.println(response);
    }
    /**
     * validateEvaluationLLMApi
     *
     */
    @Test
    public void validateEvaluationLLMApiTest() {
        ValidateEvaluationLLMApiRequest validateEvaluationLLMApiRequest = new ValidateEvaluationLLMApiRequest();
        validateEvaluationLLMApiRequest.setProtocol("");
        validateEvaluationLLMApiRequest.setEndpoint("");
        validateEvaluationLLMApiRequest.setApiKey("");
        validateEvaluationLLMApiRequest.setModelName("");
        validateEvaluationLLMApiRequest.setTimeoutSeconds(0.0);
        ValidateEvaluationLLMApiResponse response = apmClient.validateEvaluationLLMApi(validateEvaluationLLMApiRequest);
        System.out.println(response);
    }
}
