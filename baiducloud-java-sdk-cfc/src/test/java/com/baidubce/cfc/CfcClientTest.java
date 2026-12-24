package com.baidubce.cfc;

import com.baidubce.cfc.models.CreateAliasRequest;
import com.baidubce.cfc.models.CreateAliasResponse;
import com.baidubce.cfc.models.CreateEventSourceMappingRequest;
import com.baidubce.cfc.models.CreateEventSourceMappingResponse;
import com.baidubce.cfc.models.CreateFlowRequest;
import com.baidubce.cfc.models.CreateFlowResponse;
import com.baidubce.cfc.models.CreateFunctionRequest;
import com.baidubce.cfc.models.CreateFunctionResponse;
import com.baidubce.cfc.models.CreateTriggerRequest;
import com.baidubce.cfc.models.CreateTriggerResponse;
import com.baidubce.cfc.models.DeleteAliasRequest;
import com.baidubce.cfc.models.DeleteEventSourceMappingRequest;
import com.baidubce.cfc.models.DeleteFunctionRequest;
import com.baidubce.cfc.models.DeleteReservedConcurrencyRequest;
import com.baidubce.cfc.models.DeleteTriggerRequest;
import com.baidubce.cfc.models.DeleteWorkflowRequest;
import com.baidubce.cfc.models.DescribeExecutionRequest;
import com.baidubce.cfc.models.DescribeExecutionResponse;
import com.baidubce.cfc.models.DescribeFlowRequest;
import com.baidubce.cfc.models.DescribeFlowResponse;
import com.baidubce.cfc.models.GetAliasRequest;
import com.baidubce.cfc.models.GetAliasResponse;
import com.baidubce.cfc.models.GetEventSourceMappingRequest;
import com.baidubce.cfc.models.GetEventSourceMappingResponse;
import com.baidubce.cfc.models.GetExecutionHistoryRequest;
import com.baidubce.cfc.models.GetExecutionHistoryResponse;
import com.baidubce.cfc.models.GetFunctionConfigurationRequest;
import com.baidubce.cfc.models.GetFunctionConfigurationResponse;
import com.baidubce.cfc.models.GetFunctionRequest;
import com.baidubce.cfc.models.GetFunctionResponse;
import com.baidubce.cfc.models.InvocationsRequest;
import com.baidubce.cfc.models.InvocationsResponse;
import com.baidubce.cfc.models.ListAliasesRequest;
import com.baidubce.cfc.models.ListAliasesResponse;
import com.baidubce.cfc.models.ListEventSourceMappingsRequest;
import com.baidubce.cfc.models.ListEventSourceMappingsResponse;
import com.baidubce.cfc.models.ListExecutionsRequest;
import com.baidubce.cfc.models.ListExecutionsResponse;
import com.baidubce.cfc.models.ListFlowResponse;
import com.baidubce.cfc.models.ListFunctionsRequest;
import com.baidubce.cfc.models.ListFunctionsResponse;
import com.baidubce.cfc.models.ListTriggersRequest;
import com.baidubce.cfc.models.ListTriggersResponse;
import com.baidubce.cfc.models.ListVersionsByFunctionRequest;
import com.baidubce.cfc.models.ListVersionsByFunctionResponse;
import com.baidubce.cfc.models.PublishVersionRequest;
import com.baidubce.cfc.models.PublishVersionResponse;
import com.baidubce.cfc.models.SetReservedConcurrencyRequest;
import com.baidubce.cfc.models.SetReservedConcurrencyResponse;
import com.baidubce.cfc.models.StartExecutionRequest;
import com.baidubce.cfc.models.StartExecutionResponse;
import com.baidubce.cfc.models.StopExecutionRequest;
import com.baidubce.cfc.models.StopExecutionResponse;
import com.baidubce.cfc.models.UpdateAliasRequest;
import com.baidubce.cfc.models.UpdateAliasResponse;
import com.baidubce.cfc.models.UpdateEventSourceMappingRequest;
import com.baidubce.cfc.models.UpdateEventSourceMappingResponse;
import com.baidubce.cfc.models.UpdateFlowRequest;
import com.baidubce.cfc.models.UpdateFlowResponse;
import com.baidubce.cfc.models.UpdateFunctionCodeRequest;
import com.baidubce.cfc.models.UpdateFunctionCodeResponse;
import com.baidubce.cfc.models.UpdateFunctionConfigRequest;
import com.baidubce.cfc.models.UpdateFunctionConfigResponse;
import com.baidubce.cfc.models.UpdateTriggerRequest;
import com.baidubce.cfc.models.UpdateTriggerResponse;
import org.junit.Test;
import org.junit.Before;
import com.baidubce.BceClientConfiguration;
import com.baidubce.auth.DefaultBceCredentials;
import java.util.HashMap;
import java.util.Map;

/**
 * API tests for CfcClient
 */
public class CfcClientTest {

    private static final String AK = "";
    private static final String SK = "";
    private CfcClient cfcClient;

    @Before
    public void setUp() {
        BceClientConfiguration config = new BceClientConfiguration();

        // ==== AK/SK 鉴权 ====
        config.setCredentials(new DefaultBceCredentials(AK, SK));

        cfcClient = new CfcClient(config);
    }

    /**
     * createAlias
     *
     */
    @Test
    public void createAliasTest() {
        CreateAliasRequest createAliasRequest = new CreateAliasRequest();
        createAliasRequest.setFunctionName("");
        createAliasRequest.setName("");
        createAliasRequest.setFunctionVersion("");
        createAliasRequest.setDescription("");
        createAliasRequest.setAdditionalVersionWeights(new HashMap<>());
        CreateAliasResponse response = cfcClient.createAlias(createAliasRequest);
        System.out.println(response);
    }
    /**
     * createEventSourceMapping
     *
     */
    @Test
    public void createEventSourceMappingTest() {
        CreateEventSourceMappingRequest createEventSourceMappingRequest = new CreateEventSourceMappingRequest();
        createEventSourceMappingRequest.setFunctionName("");
        createEventSourceMappingRequest.setEventSourceBrn("");
        createEventSourceMappingRequest.setStartingPosition("");
        createEventSourceMappingRequest.setBatchSize(0);
        createEventSourceMappingRequest.setEnabled(false);
        createEventSourceMappingRequest.setType("");
        createEventSourceMappingRequest.setStartingPositionTimestamp("");
        createEventSourceMappingRequest.setClusterID("");
        createEventSourceMappingRequest.setConsumerGroupId("");
        createEventSourceMappingRequest.setUserName("");
        createEventSourceMappingRequest.setPassword("");
        createEventSourceMappingRequest.setMetaHostEndpoint("");
        createEventSourceMappingRequest.setMetaHostPort(0);
        createEventSourceMappingRequest.setClusterName("");
        createEventSourceMappingRequest.setPipeName("");
        createEventSourceMappingRequest.setPipeletNum(0);
        createEventSourceMappingRequest.setStartPoint(0L);
        createEventSourceMappingRequest.setAcLName("");
        createEventSourceMappingRequest.setAcLPassword("");
        CreateEventSourceMappingResponse response = cfcClient.createEventSourceMapping(createEventSourceMappingRequest);
        System.out.println(response);
    }
    /**
     * createFlow
     *
     */
    @Test
    public void createFlowTest() {
        CreateFlowRequest createFlowRequest = new CreateFlowRequest();
        createFlowRequest.setName("");
        createFlowRequest.setType("");
        createFlowRequest.setDefinition("");
        createFlowRequest.setDescription("");
        CreateFlowResponse response = cfcClient.createFlow(createFlowRequest);
        System.out.println(response);
    }
    /**
     * createFunction
     *
     */
    @Test
    public void createFunctionTest() {
        CreateFunctionRequest createFunctionRequest = new CreateFunctionRequest();
        createFunctionRequest.setFunctionName("");
        createFunctionRequest.setRuntime("");
        createFunctionRequest.setCode(null);
        createFunctionRequest.setPublish(false);
        createFunctionRequest.setDescription("");
        createFunctionRequest.setHandler("");
        createFunctionRequest.setMemorySize(0);
        createFunctionRequest.setTimeout(0);
        createFunctionRequest.setEnvironment(null);
        createFunctionRequest.setRole("");
        createFunctionRequest.setLogType("");
        createFunctionRequest.setLogBosDir("");
        createFunctionRequest.setBlsLogSet("");
        createFunctionRequest.setDeadLetterTopic("");
        createFunctionRequest.setVpcConfig(null);
        createFunctionRequest.setPodConcurrentQuota(0);
        createFunctionRequest.setServiceName("");
        CreateFunctionResponse response = cfcClient.createFunction(createFunctionRequest);
        System.out.println(response);
    }
    /**
     * createTrigger
     *
     */
    @Test
    public void createTriggerTest() {
        CreateTriggerRequest createTriggerRequest = new CreateTriggerRequest();
        createTriggerRequest.setTarget("");
        createTriggerRequest.setSource("");
        createTriggerRequest.setData(null);
        CreateTriggerResponse response = cfcClient.createTrigger(createTriggerRequest);
        System.out.println(response);
    }
    /**
     * deleteAlias
     *
     */
    @Test
    public void deleteAliasTest() {
        DeleteAliasRequest deleteAliasRequest = new DeleteAliasRequest();
        deleteAliasRequest.setFunctionName("");
        deleteAliasRequest.setAliasName("");
        cfcClient.deleteAlias(deleteAliasRequest);
    }
    /**
     * deleteEventSourceMapping
     *
     */
    @Test
    public void deleteEventSourceMappingTest() {
        DeleteEventSourceMappingRequest deleteEventSourceMappingRequest = new DeleteEventSourceMappingRequest();
        deleteEventSourceMappingRequest.setUUID("");
        cfcClient.deleteEventSourceMapping(deleteEventSourceMappingRequest);
    }
    /**
     * deleteFunction
     *
     */
    @Test
    public void deleteFunctionTest() {
        DeleteFunctionRequest deleteFunctionRequest = new DeleteFunctionRequest();
        deleteFunctionRequest.setFunctionName("");
        deleteFunctionRequest.setQualifier("");
        cfcClient.deleteFunction(deleteFunctionRequest);
    }
    /**
     * deleteReservedConcurrency
     *
     */
    @Test
    public void deleteReservedConcurrencyTest() {
        DeleteReservedConcurrencyRequest deleteReservedConcurrencyRequest = new DeleteReservedConcurrencyRequest();
        deleteReservedConcurrencyRequest.setFunctionName("");
        cfcClient.deleteReservedConcurrency(deleteReservedConcurrencyRequest);
    }
    /**
     * deleteTrigger
     *
     */
    @Test
    public void deleteTriggerTest() {
        DeleteTriggerRequest deleteTriggerRequest = new DeleteTriggerRequest();
        deleteTriggerRequest.setTarget("");
        deleteTriggerRequest.setSource("");
        deleteTriggerRequest.setRelationId("");
        cfcClient.deleteTrigger(deleteTriggerRequest);
    }
    /**
     * deleteWorkflow
     *
     */
    @Test
    public void deleteWorkflowTest() {
        DeleteWorkflowRequest deleteWorkflowRequest = new DeleteWorkflowRequest();
        deleteWorkflowRequest.setFlowName("");
        cfcClient.deleteWorkflow(deleteWorkflowRequest);
    }
    /**
     * describeExecution
     *
     */
    @Test
    public void describeExecutionTest() {
        DescribeExecutionRequest describeExecutionRequest = new DescribeExecutionRequest();
        describeExecutionRequest.setFlowName("");
        describeExecutionRequest.setExecutionName("");
        DescribeExecutionResponse response = cfcClient.describeExecution(describeExecutionRequest);
        System.out.println(response);
    }
    /**
     * describeFlow
     *
     */
    @Test
    public void describeFlowTest() {
        DescribeFlowRequest describeFlowRequest = new DescribeFlowRequest();
        describeFlowRequest.setFlowName("");
        DescribeFlowResponse response = cfcClient.describeFlow(describeFlowRequest);
        System.out.println(response);
    }
    /**
     * getAlias
     *
     */
    @Test
    public void getAliasTest() {
        GetAliasRequest getAliasRequest = new GetAliasRequest();
        getAliasRequest.setFunctionName("");
        getAliasRequest.setAliasName("");
        GetAliasResponse response = cfcClient.getAlias(getAliasRequest);
        System.out.println(response);
    }
    /**
     * getEventSourceMapping
     *
     */
    @Test
    public void getEventSourceMappingTest() {
        GetEventSourceMappingRequest getEventSourceMappingRequest = new GetEventSourceMappingRequest();
        getEventSourceMappingRequest.setUUID("");
        GetEventSourceMappingResponse response = cfcClient.getEventSourceMapping(getEventSourceMappingRequest);
        System.out.println(response);
    }
    /**
     * getExecutionHistory
     *
     */
    @Test
    public void getExecutionHistoryTest() {
        GetExecutionHistoryRequest getExecutionHistoryRequest = new GetExecutionHistoryRequest();
        getExecutionHistoryRequest.setFlowName("");
        getExecutionHistoryRequest.setExecutionName("");
        getExecutionHistoryRequest.setLimit(0);
        GetExecutionHistoryResponse response = cfcClient.getExecutionHistory(getExecutionHistoryRequest);
        System.out.println(response);
    }
    /**
     * getFunction
     *
     */
    @Test
    public void getFunctionTest() {
        GetFunctionRequest getFunctionRequest = new GetFunctionRequest();
        getFunctionRequest.setFunctionName("");
        getFunctionRequest.setQualifier("");
        GetFunctionResponse response = cfcClient.getFunction(getFunctionRequest);
        System.out.println(response);
    }
    /**
     * getFunctionConfiguration
     *
     */
    @Test
    public void getFunctionConfigurationTest() {
        GetFunctionConfigurationRequest getFunctionConfigurationRequest = new GetFunctionConfigurationRequest();
        getFunctionConfigurationRequest.setFunctionName("");
        getFunctionConfigurationRequest.setQualifier("");
        GetFunctionConfigurationResponse response = cfcClient.getFunctionConfiguration(getFunctionConfigurationRequest);
        System.out.println(response);
    }
    /**
     * invocations
     *
     */
    @Test
    public void invocationsTest() {
        InvocationsRequest invocationsRequest = new InvocationsRequest();
        invocationsRequest.setFunctionName("");
        invocationsRequest.setInvocationType("");
        invocationsRequest.setLogType("");
        invocationsRequest.setQualifier("");
        invocationsRequest.setBody(null);
        InvocationsResponse response = cfcClient.invocations(invocationsRequest);
        System.out.println(response);
    }
    /**
     * listAliases
     *
     */
    @Test
    public void listAliasesTest() {
        ListAliasesRequest listAliasesRequest = new ListAliasesRequest();
        listAliasesRequest.setFunctionName("");
        listAliasesRequest.setFunctionVersion("");
        listAliasesRequest.setMarker("");
        listAliasesRequest.setMaxItems(0);
        ListAliasesResponse response = cfcClient.listAliases(listAliasesRequest);
        System.out.println(response);
    }
    /**
     * listEventSourceMappings
     *
     */
    @Test
    public void listEventSourceMappingsTest() {
        ListEventSourceMappingsRequest listEventSourceMappingsRequest = new ListEventSourceMappingsRequest();
        listEventSourceMappingsRequest.setFunctionName("");
        listEventSourceMappingsRequest.setMarker("");
        listEventSourceMappingsRequest.setMaxItems(0);
        ListEventSourceMappingsResponse response = cfcClient.listEventSourceMappings(listEventSourceMappingsRequest);
        System.out.println(response);
    }
    /**
     * listExecutions
     *
     */
    @Test
    public void listExecutionsTest() {
        ListExecutionsRequest listExecutionsRequest = new ListExecutionsRequest();
        listExecutionsRequest.setFlowName("");
        ListExecutionsResponse response = cfcClient.listExecutions(listExecutionsRequest);
        System.out.println(response);
    }
    /**
     * listFlow
     *
     */
    @Test
    public void listFlowTest() {
        ListFlowResponse response = cfcClient.listFlow();
        System.out.println(response);
    }
    /**
     * listFunctions
     *
     */
    @Test
    public void listFunctionsTest() {
        ListFunctionsRequest listFunctionsRequest = new ListFunctionsRequest();
        listFunctionsRequest.setFunctionVersion("");
        listFunctionsRequest.setMarker("");
        listFunctionsRequest.setMaxItems(0);
        listFunctionsRequest.setPage(0);
        listFunctionsRequest.setPageSize(0);
        listFunctionsRequest.setSearchFN("");
        listFunctionsRequest.setRuntime("");
        listFunctionsRequest.setServiceName("");
        ListFunctionsResponse response = cfcClient.listFunctions(listFunctionsRequest);
        System.out.println(response);
    }
    /**
     * listTriggers
     *
     */
    @Test
    public void listTriggersTest() {
        ListTriggersRequest listTriggersRequest = new ListTriggersRequest();
        listTriggersRequest.setFunctionBrn("");
        listTriggersRequest.setScopeType("");
        ListTriggersResponse response = cfcClient.listTriggers(listTriggersRequest);
        System.out.println(response);
    }
    /**
     * listVersionsByFunction
     *
     */
    @Test
    public void listVersionsByFunctionTest() {
        ListVersionsByFunctionRequest listVersionsByFunctionRequest = new ListVersionsByFunctionRequest();
        listVersionsByFunctionRequest.setFunctionName("");
        listVersionsByFunctionRequest.setMarker("");
        listVersionsByFunctionRequest.setMaxItems(0);
        ListVersionsByFunctionResponse response = cfcClient.listVersionsByFunction(listVersionsByFunctionRequest);
        System.out.println(response);
    }
    /**
     * publishVersion
     *
     */
    @Test
    public void publishVersionTest() {
        PublishVersionRequest publishVersionRequest = new PublishVersionRequest();
        publishVersionRequest.setFunctionName("");
        publishVersionRequest.setDescription("");
        publishVersionRequest.setCodeSha256("");
        PublishVersionResponse response = cfcClient.publishVersion(publishVersionRequest);
        System.out.println(response);
    }
    /**
     * setReservedConcurrency
     *
     */
    @Test
    public void setReservedConcurrencyTest() {
        SetReservedConcurrencyRequest setReservedConcurrencyRequest = new SetReservedConcurrencyRequest();
        setReservedConcurrencyRequest.setFunctionName("");
        setReservedConcurrencyRequest.setReservedConcurrentExecutions(0);
        SetReservedConcurrencyResponse response = cfcClient.setReservedConcurrency(setReservedConcurrencyRequest);
        System.out.println(response);
    }
    /**
     * startExecution
     *
     */
    @Test
    public void startExecutionTest() {
        StartExecutionRequest startExecutionRequest = new StartExecutionRequest();
        startExecutionRequest.setFlowName("");
        startExecutionRequest.setExecutionName("");
        startExecutionRequest.setInput("");
        StartExecutionResponse response = cfcClient.startExecution(startExecutionRequest);
        System.out.println(response);
    }
    /**
     * stopExecution
     *
     */
    @Test
    public void stopExecutionTest() {
        StopExecutionRequest stopExecutionRequest = new StopExecutionRequest();
        stopExecutionRequest.setFlowName("");
        stopExecutionRequest.setExecutionName("");
        StopExecutionResponse response = cfcClient.stopExecution(stopExecutionRequest);
        System.out.println(response);
    }
    /**
     * updateAlias
     *
     */
    @Test
    public void updateAliasTest() {
        UpdateAliasRequest updateAliasRequest = new UpdateAliasRequest();
        updateAliasRequest.setFunctionName("");
        updateAliasRequest.setAliasName("");
        updateAliasRequest.setFunctionVersion("");
        updateAliasRequest.setDescription("");
        updateAliasRequest.setAdditionalVersionWeights(new HashMap<>());
        UpdateAliasResponse response = cfcClient.updateAlias(updateAliasRequest);
        System.out.println(response);
    }
    /**
     * updateEventSourceMapping
     *
     */
    @Test
    public void updateEventSourceMappingTest() {
        UpdateEventSourceMappingRequest updateEventSourceMappingRequest = new UpdateEventSourceMappingRequest();
        updateEventSourceMappingRequest.setUUID("");
        updateEventSourceMappingRequest.setBatchSize(0);
        updateEventSourceMappingRequest.setEnabled(false);
        updateEventSourceMappingRequest.setFunctionName("");
        updateEventSourceMappingRequest.setEventSourceBrn("");
        updateEventSourceMappingRequest.setType("");
        updateEventSourceMappingRequest.setMetaHostEndpoint("");
        updateEventSourceMappingRequest.setMetaHostPort(0);
        updateEventSourceMappingRequest.setClusterName("");
        updateEventSourceMappingRequest.setPipeName("");
        updateEventSourceMappingRequest.setPipeletNum(0);
        updateEventSourceMappingRequest.setStartPoint(0L);
        updateEventSourceMappingRequest.setAcLName("");
        updateEventSourceMappingRequest.setAcLPassword("");
        UpdateEventSourceMappingResponse response = cfcClient.updateEventSourceMapping(updateEventSourceMappingRequest);
        System.out.println(response);
    }
    /**
     * updateFlow
     *
     */
    @Test
    public void updateFlowTest() {
        UpdateFlowRequest updateFlowRequest = new UpdateFlowRequest();
        updateFlowRequest.setName("");
        updateFlowRequest.setType("");
        updateFlowRequest.setDefinition("");
        updateFlowRequest.setDescription("");
        UpdateFlowResponse response = cfcClient.updateFlow(updateFlowRequest);
        System.out.println(response);
    }
    /**
     * updateFunctionCode
     *
     */
    @Test
    public void updateFunctionCodeTest() {
        UpdateFunctionCodeRequest updateFunctionCodeRequest = new UpdateFunctionCodeRequest();
        updateFunctionCodeRequest.setFunctionName("");
        updateFunctionCodeRequest.setZipFile("");
        updateFunctionCodeRequest.setBosBucket("");
        updateFunctionCodeRequest.setBosObject("");
        updateFunctionCodeRequest.setPublish(false);
        updateFunctionCodeRequest.setDryRun(false);
        UpdateFunctionCodeResponse response = cfcClient.updateFunctionCode(updateFunctionCodeRequest);
        System.out.println(response);
    }
    /**
     * updateFunctionConfig
     *
     */
    @Test
    public void updateFunctionConfigTest() {
        UpdateFunctionConfigRequest updateFunctionConfigRequest = new UpdateFunctionConfigRequest();
        updateFunctionConfigRequest.setFunctionName("");
        updateFunctionConfigRequest.setQualifier("");
        updateFunctionConfigRequest.setVersion("");
        updateFunctionConfigRequest.setRuntime("");
        updateFunctionConfigRequest.setDescription("");
        updateFunctionConfigRequest.setHandler("");
        updateFunctionConfigRequest.setMemorySize(0);
        updateFunctionConfigRequest.setTimeout(0);
        updateFunctionConfigRequest.setEnvironment(null);
        updateFunctionConfigRequest.setRole("");
        updateFunctionConfigRequest.setLogType("");
        updateFunctionConfigRequest.setLogBosDir("");
        updateFunctionConfigRequest.setBlsLogSet("");
        updateFunctionConfigRequest.setDeadLetterTopic("");
        updateFunctionConfigRequest.setVpcConfig(null);
        updateFunctionConfigRequest.setPodConcurrentQuota(0);
        updateFunctionConfigRequest.setServiceName("");
        UpdateFunctionConfigResponse response = cfcClient.updateFunctionConfig(updateFunctionConfigRequest);
        System.out.println(response);
    }
    /**
     * updateTrigger
     *
     */
    @Test
    public void updateTriggerTest() {
        UpdateTriggerRequest updateTriggerRequest = new UpdateTriggerRequest();
        updateTriggerRequest.setRelationId("");
        updateTriggerRequest.setSid("");
        updateTriggerRequest.setTarget("");
        updateTriggerRequest.setSource("");
        updateTriggerRequest.setData(null);
        UpdateTriggerResponse response = cfcClient.updateTrigger(updateTriggerRequest);
        System.out.println(response);
    }
}
