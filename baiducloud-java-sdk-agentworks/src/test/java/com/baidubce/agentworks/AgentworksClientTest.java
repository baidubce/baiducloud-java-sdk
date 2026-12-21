package com.baidubce.agentworks;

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
import org.junit.Test;
import org.junit.Before;
import com.baidubce.BceClientConfiguration;
import com.baidubce.auth.BceApiKeyCredentials;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Map;

/**
 * API tests for AgentworksClient
 */
public class AgentworksClientTest {

    private static final String AK = "";
    private static final String SK = "";
    private static final String API_KEY = "";
    private static final String SECRET_KEY = "";
    private AgentworksClient agentworksClient;

    @Before
    public void setUp() {
        BceClientConfiguration config = new BceClientConfiguration();

        // ==== AK/SK 鉴权 ====
        // config.setCredentials(new DefaultBceCredentials(AK, SK));

        // ==== AccessToken 鉴权（API Key / Secret Key 换取 AccessToken）====
        // config.setCredentials(new BceAccessTokenCredentials(API_KEY, SECRET_KEY));

        // ==== API Key 鉴权 ====
        config.setCredentials(new BceApiKeyCredentials(API_KEY));

        agentworksClient = new AgentworksClient(config);
    }

    /**
     * cancelTurn
     *
     */
    @Test
    public void cancelTurnTest() {
        CancelTurnRequest cancelTurnRequest = new CancelTurnRequest();
        cancelTurnRequest.setSessionId("");
        CancelTurnResponse response = agentworksClient.cancelTurn(cancelTurnRequest);
        System.out.println(response);
    }
    /**
     * checkModelConnectivity
     *
     */
    @Test
    public void checkModelConnectivityTest() {
        CheckModelConnectivityRequest checkModelConnectivityRequest = new CheckModelConnectivityRequest();
        checkModelConnectivityRequest.setServiceId("");
        checkModelConnectivityRequest.setBaseURL("");
        checkModelConnectivityRequest.setApiKey("");
        CheckModelConnectivityResponse response = agentworksClient.checkModelConnectivity(checkModelConnectivityRequest);
        System.out.println(response);
    }
    /**
     * createAgent
     *
     */
    @Test
    public void createAgentTest() {
        CreateAgentRequest createAgentRequest = new CreateAgentRequest();
        createAgentRequest.setMetadata(null);
        createAgentRequest.setSpec(null);
        CreateAgentResponse response = agentworksClient.createAgent(createAgentRequest);
        System.out.println(response);
    }
    /**
     * createMcp
     *
     */
    @Test
    public void createMcpTest() {
        CreateMcpRequest createMcpRequest = new CreateMcpRequest();
        createMcpRequest.setName("");
        createMcpRequest.setDescription("");
        createMcpRequest.setServerType("");
        createMcpRequest.setEnabled(false);
        createMcpRequest.setRemote(null);
        createMcpRequest.setLocal(null);
        CreateMcpResponse response = agentworksClient.createMcp(createMcpRequest);
        System.out.println(response);
    }
    /**
     * createModelService
     *
     */
    @Test
    public void createModelServiceTest() {
        CreateModelServiceRequest createModelServiceRequest = new CreateModelServiceRequest();
        createModelServiceRequest.setSource("");
        createModelServiceRequest.setModelName("");
        createModelServiceRequest.setDownstreamModelId("");
        createModelServiceRequest.setBaseURL("");
        createModelServiceRequest.setApiKey("");
        createModelServiceRequest.setContextWindow(0);
        createModelServiceRequest.setMaxOutput(0);
        CreateModelServiceResponse response = agentworksClient.createModelService(createModelServiceRequest);
        System.out.println(response);
    }
    /**
     * createSession
     *
     */
    @Test
    public void createSessionTest() {
        CreateSessionRequest createSessionRequest = new CreateSessionRequest();
        createSessionRequest.setAgentName("");
        createSessionRequest.setEnvVars(new HashMap<>());
        createSessionRequest.setFileIds(new ArrayList<>());
        CreateSessionResponse response = agentworksClient.createSession(createSessionRequest);
        System.out.println(response);
    }
    /**
     * deleteAgent
     *
     */
    @Test
    public void deleteAgentTest() {
        DeleteAgentRequest deleteAgentRequest = new DeleteAgentRequest();
        deleteAgentRequest.setAgentName("");
        deleteAgentRequest.setAgentId("");
        DeleteAgentResponse response = agentworksClient.deleteAgent(deleteAgentRequest);
        System.out.println(response);
    }
    /**
     * deleteConversation
     *
     */
    @Test
    public void deleteConversationTest() {
        DeleteConversationRequest deleteConversationRequest = new DeleteConversationRequest();
        deleteConversationRequest.setSessionId("");
        DeleteConversationResponse response = agentworksClient.deleteConversation(deleteConversationRequest);
        System.out.println(response);
    }
    /**
     * deleteFile
     *
     */
    @Test
    public void deleteFileTest() {
        DeleteFileRequest deleteFileRequest = new DeleteFileRequest();
        deleteFileRequest.setFileId("");
        DeleteFileResponse response = agentworksClient.deleteFile(deleteFileRequest);
        System.out.println(response);
    }
    /**
     * deleteMcp
     *
     */
    @Test
    public void deleteMcpTest() {
        DeleteMcpRequest deleteMcpRequest = new DeleteMcpRequest();
        deleteMcpRequest.setMcpId("");
        DeleteMcpResponse response = agentworksClient.deleteMcp(deleteMcpRequest);
        System.out.println(response);
    }
    /**
     * deleteModelService
     *
     */
    @Test
    public void deleteModelServiceTest() {
        DeleteModelServiceRequest deleteModelServiceRequest = new DeleteModelServiceRequest();
        deleteModelServiceRequest.setServiceId("");
        DeleteModelServiceResponse response = agentworksClient.deleteModelService(deleteModelServiceRequest);
        System.out.println(response);
    }
    /**
     * downloadFile
     *
     */
    @Test
    public void downloadFileTest() {
        DownloadFileRequest downloadFileRequest = new DownloadFileRequest();
        downloadFileRequest.setFileId("");
        agentworksClient.downloadFile(downloadFileRequest);
    }
    /**
     * queryASingleChatRecord
     *
     */
    @Test
    public void queryASingleChatRecordTest() {
        QueryASingleChatRecordRequest queryASingleChatRecordRequest = new QueryASingleChatRecordRequest();
        queryASingleChatRecordRequest.setSessionId("");
        queryASingleChatRecordRequest.setMessageId("");
        QueryASingleChatRecordResponse response = agentworksClient.queryASingleChatRecord(queryASingleChatRecordRequest);
        System.out.println(response);
    }
    /**
     * queryASingleSession
     *
     */
    @Test
    public void queryASingleSessionTest() {
        QueryASingleSessionRequest queryASingleSessionRequest = new QueryASingleSessionRequest();
        queryASingleSessionRequest.setSessionId("");
        QueryASingleSessionResponse response = agentworksClient.queryASingleSession(queryASingleSessionRequest);
        System.out.println(response);
    }
    /**
     * queryAgentDetails
     *
     */
    @Test
    public void queryAgentDetailsTest() {
        QueryAgentDetailsRequest queryAgentDetailsRequest = new QueryAgentDetailsRequest();
        queryAgentDetailsRequest.setAgentName("");
        queryAgentDetailsRequest.setAgentId("");
        QueryAgentDetailsResponse response = agentworksClient.queryAgentDetails(queryAgentDetailsRequest);
        System.out.println(response);
    }
    /**
     * queryAgentList
     *
     */
    @Test
    public void queryAgentListTest() {
        QueryAgentListRequest queryAgentListRequest = new QueryAgentListRequest();
        queryAgentListRequest.setAgentNamePrefix("");
        queryAgentListRequest.setHarnessType("");
        queryAgentListRequest.setStatus("");
        queryAgentListRequest.setPageNo(0);
        queryAgentListRequest.setPageSize(0);
        QueryAgentListResponse response = agentworksClient.queryAgentList(queryAgentListRequest);
        System.out.println(response);
    }
    /**
     * queryChatHistoryList
     *
     */
    @Test
    public void queryChatHistoryListTest() {
        QueryChatHistoryListRequest queryChatHistoryListRequest = new QueryChatHistoryListRequest();
        queryChatHistoryListRequest.setSessionId("");
        queryChatHistoryListRequest.setMarker("");
        queryChatHistoryListRequest.setMaxKeys(0);
        queryChatHistoryListRequest.setOrder("");
        queryChatHistoryListRequest.setKinds(new ArrayList<>());
        QueryChatHistoryListResponse response = agentworksClient.queryChatHistoryList(queryChatHistoryListRequest);
        System.out.println(response);
    }
    /**
     * queryFileList
     *
     */
    @Test
    public void queryFileListTest() {
        QueryFileListRequest queryFileListRequest = new QueryFileListRequest();
        queryFileListRequest.setSource("");
        queryFileListRequest.setAgentId("");
        queryFileListRequest.setSessionId("");
        queryFileListRequest.setFileId("");
        queryFileListRequest.setName("");
        queryFileListRequest.setPageNo(0);
        queryFileListRequest.setPageSize(0);
        QueryFileListResponse response = agentworksClient.queryFileList(queryFileListRequest);
        System.out.println(response);
    }
    /**
     * queryMcpDetails
     *
     */
    @Test
    public void queryMcpDetailsTest() {
        QueryMcpDetailsRequest queryMcpDetailsRequest = new QueryMcpDetailsRequest();
        queryMcpDetailsRequest.setMcpId("");
        QueryMcpDetailsResponse response = agentworksClient.queryMcpDetails(queryMcpDetailsRequest);
        System.out.println(response);
    }
    /**
     * queryMcpList
     *
     */
    @Test
    public void queryMcpListTest() {
        QueryMcpListRequest queryMcpListRequest = new QueryMcpListRequest();
        queryMcpListRequest.setNamePrefix("");
        queryMcpListRequest.setServerType("");
        queryMcpListRequest.setPageNo(0);
        queryMcpListRequest.setPageSize(0);
        QueryMcpListResponse response = agentworksClient.queryMcpList(queryMcpListRequest);
        System.out.println(response);
    }
    /**
     * queryMcpToolList
     *
     */
    @Test
    public void queryMcpToolListTest() {
        QueryMcpToolListRequest queryMcpToolListRequest = new QueryMcpToolListRequest();
        queryMcpToolListRequest.setMcpId("");
        queryMcpToolListRequest.setRemote(null);
        QueryMcpToolListResponse response = agentworksClient.queryMcpToolList(queryMcpToolListRequest);
        System.out.println(response);
    }
    /**
     * queryModelList
     *
     */
    @Test
    public void queryModelListTest() {
        QueryModelListRequest queryModelListRequest = new QueryModelListRequest();
        queryModelListRequest.setSource("");
        queryModelListRequest.setModelNamePrefix("");
        queryModelListRequest.setPageNo(0);
        queryModelListRequest.setPageSize(0);
        QueryModelListResponse response = agentworksClient.queryModelList(queryModelListRequest);
        System.out.println(response);
    }
    /**
     * querySessionList
     *
     */
    @Test
    public void querySessionListTest() {
        QuerySessionListRequest querySessionListRequest = new QuerySessionListRequest();
        querySessionListRequest.setSessionId("");
        querySessionListRequest.setAgentId("");
        querySessionListRequest.setActorId("");
        querySessionListRequest.setStatus(new ArrayList<>());
        querySessionListRequest.setPageNo(0);
        querySessionListRequest.setPageSize(0);
        QuerySessionListResponse response = agentworksClient.querySessionList(querySessionListRequest);
        System.out.println(response);
    }
    /**
     * subscribeSessionEvents
     *
     */
    @Test
    public void subscribeSessionEventsTest() {
        SubscribeSessionEventsRequest subscribeSessionEventsRequest = new SubscribeSessionEventsRequest();
        subscribeSessionEventsRequest.setSessionId("");
        subscribeSessionEventsRequest.setText("");
        subscribeSessionEventsRequest.setEnvVars(new HashMap<>());
        subscribeSessionEventsRequest.setFileIds(new ArrayList<>());
        SubscribeSessionEventsResponse response = agentworksClient.subscribeSessionEvents(subscribeSessionEventsRequest);
        System.out.println(response);
    }
    /**
     * synchronizeMessageSending
     *
     */
    @Test
    public void synchronizeMessageSendingTest() {
        SynchronizeMessageSendingRequest synchronizeMessageSendingRequest = new SynchronizeMessageSendingRequest();
        synchronizeMessageSendingRequest.setSessionId("");
        synchronizeMessageSendingRequest.setText("");
        synchronizeMessageSendingRequest.setEnvVars(new HashMap<>());
        synchronizeMessageSendingRequest.setFileIds(new ArrayList<>());
        SynchronizeMessageSendingResponse response = agentworksClient.synchronizeMessageSending(synchronizeMessageSendingRequest);
        System.out.println(response);
    }
    /**
     * updateAgent
     *
     */
    @Test
    public void updateAgentTest() {
        UpdateAgentRequest updateAgentRequest = new UpdateAgentRequest();
        updateAgentRequest.setAgentId("");
        updateAgentRequest.setMetadata(null);
        updateAgentRequest.setSpec(null);
        UpdateAgentResponse response = agentworksClient.updateAgent(updateAgentRequest);
        System.out.println(response);
    }
    /**
     * updateMcp
     *
     */
    @Test
    public void updateMcpTest() {
        UpdateMcpRequest updateMcpRequest = new UpdateMcpRequest();
        updateMcpRequest.setMcpId("");
        updateMcpRequest.setVersion(0L);
        updateMcpRequest.setDescription("");
        updateMcpRequest.setEnabled(false);
        updateMcpRequest.setRemote(null);
        updateMcpRequest.setLocal(null);
        UpdateMcpResponse response = agentworksClient.updateMcp(updateMcpRequest);
        System.out.println(response);
    }
    /**
     * updateModelService
     *
     */
    @Test
    public void updateModelServiceTest() {
        UpdateModelServiceRequest updateModelServiceRequest = new UpdateModelServiceRequest();
        updateModelServiceRequest.setServiceId("");
        updateModelServiceRequest.setDownstreamModelId("");
        updateModelServiceRequest.setBaseURL("");
        updateModelServiceRequest.setApiKey("");
        updateModelServiceRequest.setContextWindow(0);
        updateModelServiceRequest.setMaxOutput(0);
        UpdateModelServiceResponse response = agentworksClient.updateModelService(updateModelServiceRequest);
        System.out.println(response);
    }
    /**
     * uploadFile
     *
     */
    @Test
    public void uploadFileTest() {
        UploadFileRequest uploadFileRequest = new UploadFileRequest();
        uploadFileRequest.setAgentworksFile(null);
        UploadFileResponse response = agentworksClient.uploadFile(uploadFileRequest);
        System.out.println(response);
    }
}
