package com.baidubce.cfc;

import com.baidubce.cfc.models.CreateAliasRequest;
import com.baidubce.cfc.models.CreateAliasResponse;
import com.baidubce.cfc.models.CreateFunctionRequest;
import com.baidubce.cfc.models.CreateTriggerRequest;
import com.baidubce.cfc.models.CreateTriggerResponse;
import com.baidubce.cfc.models.CreateWorkflowCreateFlowRequest;
import com.baidubce.cfc.models.CreateWorkflowCreateFlowResponse;
import com.baidubce.cfc.models.DeleteAliasInformationRequest;
import com.baidubce.cfc.models.DeleteFunctionRequest;
import com.baidubce.cfc.models.DeleteReservedConcurrencyRequest;
import com.baidubce.cfc.models.DeleteTriggerRequest;
import com.baidubce.cfc.models.DeleteWorkflowRequest;
import com.baidubce.cfc.models.DescribeExecutionRequest;
import com.baidubce.cfc.models.DescribeExecutionResponse;
import com.baidubce.cfc.models.DescribeFlowRequest;
import com.baidubce.cfc.models.DescribeFlowResponse;
import com.baidubce.cfc.models.FunctionCallInterfaceRequest;
import com.baidubce.cfc.models.GetAliasInformationRequest;
import com.baidubce.cfc.models.GetAliasInformationResponse;
import com.baidubce.cfc.models.GetFunctionConfigurationRequest;
import com.baidubce.cfc.models.GetFunctionRequest;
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
import com.baidubce.cfc.models.RetrieveExecutionHistoryRequest;
import com.baidubce.cfc.models.RetrieveExecutionHistoryResponse;
import com.baidubce.cfc.models.SetReservedConcurrencyRequest;
import com.baidubce.cfc.models.StartExecutionRequest;
import com.baidubce.cfc.models.StartExecutionResponse;
import com.baidubce.cfc.models.StopExecutionRequest;
import com.baidubce.cfc.models.StopExecutionResponse;
import com.baidubce.cfc.models.UpdateAliasInformationRequest;
import com.baidubce.cfc.models.UpdateAliasInformationResponse;
import com.baidubce.cfc.models.UpdateFunctionCodeRequest;
import com.baidubce.cfc.models.UpdateFunctionConfigRequest;
import com.baidubce.cfc.models.UpdateTriggerRequest;
import com.baidubce.cfc.models.UpdateTriggerResponse;
import com.baidubce.cfc.models.UpdateWorkflowRequest;
import com.baidubce.cfc.models.UpdateWorkflowResponse;
import com.baidubce.cfc.models.WorkflowListListflowResponse;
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
        createAliasRequest.setFunctionVersion("");
        createAliasRequest.setName("");
        createAliasRequest.setDescription("");
        CreateAliasResponse response = cfcClient.createAlias(createAliasRequest);
        System.out.println(response);
    }
    /**
     * createFunction
     *
     */
    @Test
    public void createFunctionTest() {
        CreateFunctionRequest createFunctionRequest = new CreateFunctionRequest();
        createFunctionRequest.setCode(null);
        createFunctionRequest.setDescription("");
        createFunctionRequest.setEnvironment(null);
        createFunctionRequest.setFunctionName("");
        createFunctionRequest.setHandler("");
        createFunctionRequest.setMemorySize(0);
        createFunctionRequest.setRuntime("");
        createFunctionRequest.setTimeout(0);
        createFunctionRequest.setLogType("");
        createFunctionRequest.setLogBosDir("");
        createFunctionRequest.setVpcConfig(null);
        createFunctionRequest.setDeadLetterTopic("");
        cfcClient.createFunction(createFunctionRequest);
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
        createTriggerRequest.setData(new HashMap<>());
        CreateTriggerResponse response = cfcClient.createTrigger(createTriggerRequest);
        System.out.println(response);
    }
    /**
     * createWorkflowCreateFlow
     *
     */
    @Test
    public void createWorkflowCreateFlowTest() {
        CreateWorkflowCreateFlowRequest createWorkflowCreateFlowRequest = new CreateWorkflowCreateFlowRequest();
        createWorkflowCreateFlowRequest.setName("");
        createWorkflowCreateFlowRequest.setType("");
        createWorkflowCreateFlowRequest.setDefinition("");
        createWorkflowCreateFlowRequest.setDescription("");
        CreateWorkflowCreateFlowResponse response = cfcClient.createWorkflowCreateFlow(createWorkflowCreateFlowRequest);
        System.out.println(response);
    }
    /**
     * deleteAliasInformation
     *
     */
    @Test
    public void deleteAliasInformationTest() {
        DeleteAliasInformationRequest deleteAliasInformationRequest = new DeleteAliasInformationRequest();
        deleteAliasInformationRequest.setFunctionName("");
        deleteAliasInformationRequest.setAliasName("");
        cfcClient.deleteAliasInformation(deleteAliasInformationRequest);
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
     * functionCallInterface
     *
     */
    @Test
    public void functionCallInterfaceTest() {
        FunctionCallInterfaceRequest functionCallInterfaceRequest = new FunctionCallInterfaceRequest();
        functionCallInterfaceRequest.setFunctionName("");
        functionCallInterfaceRequest.setInvocationType("");
        functionCallInterfaceRequest.setLogType("");
        functionCallInterfaceRequest.setQualifier("");
        cfcClient.functionCallInterface(functionCallInterfaceRequest);
    }
    /**
     * getAliasInformation
     *
     */
    @Test
    public void getAliasInformationTest() {
        GetAliasInformationRequest getAliasInformationRequest = new GetAliasInformationRequest();
        getAliasInformationRequest.setAliasName("");
        getAliasInformationRequest.setFunctionName("");
        GetAliasInformationResponse response = cfcClient.getAliasInformation(getAliasInformationRequest);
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
        cfcClient.getFunction(getFunctionRequest);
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
        cfcClient.getFunctionConfiguration(getFunctionConfigurationRequest);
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
        listAliasesRequest.setMarker(0);
        listAliasesRequest.setMaxItems(0);
        ListAliasesResponse response = cfcClient.listAliases(listAliasesRequest);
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
     * listFunctions
     *
     */
    @Test
    public void listFunctionsTest() {
        ListFunctionsRequest listFunctionsRequest = new ListFunctionsRequest();
        listFunctionsRequest.setFunctionVersion("");
        listFunctionsRequest.setMarker(0);
        listFunctionsRequest.setMaxItems(0);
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
        listVersionsByFunctionRequest.setMarker(0);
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
     * retrieveExecutionHistory
     *
     */
    @Test
    public void retrieveExecutionHistoryTest() {
        RetrieveExecutionHistoryRequest retrieveExecutionHistoryRequest = new RetrieveExecutionHistoryRequest();
        retrieveExecutionHistoryRequest.setFlowName("");
        retrieveExecutionHistoryRequest.setExecutionName("");
        retrieveExecutionHistoryRequest.setLimit(0);
        RetrieveExecutionHistoryResponse response = cfcClient.retrieveExecutionHistory(retrieveExecutionHistoryRequest);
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
        cfcClient.setReservedConcurrency(setReservedConcurrencyRequest);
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
     * updateAliasInformation
     *
     */
    @Test
    public void updateAliasInformationTest() {
        UpdateAliasInformationRequest updateAliasInformationRequest = new UpdateAliasInformationRequest();
        updateAliasInformationRequest.setFunctionName("");
        updateAliasInformationRequest.setAliasName("");
        updateAliasInformationRequest.setFunctionVersion("");
        updateAliasInformationRequest.setDescription("");
        UpdateAliasInformationResponse response = cfcClient.updateAliasInformation(updateAliasInformationRequest);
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
        cfcClient.updateFunctionCode(updateFunctionCodeRequest);
    }
    /**
     * updateFunctionConfig
     *
     */
    @Test
    public void updateFunctionConfigTest() {
        UpdateFunctionConfigRequest updateFunctionConfigRequest = new UpdateFunctionConfigRequest();
        updateFunctionConfigRequest.setFunctionName("");
        updateFunctionConfigRequest.setTimeout(0);
        updateFunctionConfigRequest.setDescription("");
        updateFunctionConfigRequest.setHandler("");
        updateFunctionConfigRequest.setRuntime("");
        updateFunctionConfigRequest.setEnvironment(null);
        updateFunctionConfigRequest.setMemorySize(0);
        updateFunctionConfigRequest.setLogType("");
        updateFunctionConfigRequest.setLogBosDir("");
        updateFunctionConfigRequest.setVpcConfig(null);
        updateFunctionConfigRequest.setDeadLetterTopic("");
        cfcClient.updateFunctionConfig(updateFunctionConfigRequest);
    }
    /**
     * updateTrigger
     *
     */
    @Test
    public void updateTriggerTest() {
        UpdateTriggerRequest updateTriggerRequest = new UpdateTriggerRequest();
        updateTriggerRequest.setRelationId("");
        updateTriggerRequest.setTarget("");
        updateTriggerRequest.setSource("");
        updateTriggerRequest.setData(new HashMap<>());
        UpdateTriggerResponse response = cfcClient.updateTrigger(updateTriggerRequest);
        System.out.println(response);
    }
    /**
     * updateWorkflow
     *
     */
    @Test
    public void updateWorkflowTest() {
        UpdateWorkflowRequest updateWorkflowRequest = new UpdateWorkflowRequest();
        updateWorkflowRequest.setName("");
        updateWorkflowRequest.setType("");
        updateWorkflowRequest.setDefinition("");
        updateWorkflowRequest.setDescription("");
        UpdateWorkflowResponse response = cfcClient.updateWorkflow(updateWorkflowRequest);
        System.out.println(response);
    }
    /**
     * workflowListListflow
     *
     */
    @Test
    public void workflowListListflowTest() {
        WorkflowListListflowResponse response = cfcClient.workflowListListflow();
        System.out.println(response);
    }
}
