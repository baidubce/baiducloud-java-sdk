package com.baidubce.rabbitmq;

import com.baidubce.rabbitmq.models.CreateClusterRequest;
import com.baidubce.rabbitmq.models.CreateClusterResponse;
import com.baidubce.rabbitmq.models.DeleteClusterRequest;
import com.baidubce.rabbitmq.models.DeleteClusterResponse;
import com.baidubce.rabbitmq.models.GetAccessEndpointsByClusterIdRequest;
import com.baidubce.rabbitmq.models.GetAccessEndpointsByClusterIdResponse;
import com.baidubce.rabbitmq.models.GetClusterDetailRequest;
import com.baidubce.rabbitmq.models.GetClusterDetailResponse;
import com.baidubce.rabbitmq.models.GetNodesByClusterRequest;
import com.baidubce.rabbitmq.models.GetNodesByClusterResponse;
import com.baidubce.rabbitmq.models.GetOperationsDetailRequest;
import com.baidubce.rabbitmq.models.GetOperationsDetailResponse;
import com.baidubce.rabbitmq.models.QueryClusterListRequest;
import com.baidubce.rabbitmq.models.QueryClusterListResponse;
import com.baidubce.rabbitmq.models.QueryTaskDetailRequest;
import com.baidubce.rabbitmq.models.QueryTaskDetailResponse;
import com.baidubce.rabbitmq.models.QueryTaskListRequest;
import com.baidubce.rabbitmq.models.QueryTaskListResponse;
import com.baidubce.rabbitmq.models.StartClusterRequest;
import com.baidubce.rabbitmq.models.StartClusterResponse;
import com.baidubce.rabbitmq.models.StopClusterRequest;
import com.baidubce.rabbitmq.models.StopClusterResponse;
import com.baidubce.rabbitmq.models.SwitchEipRequest;
import com.baidubce.rabbitmq.models.SwitchEipResponse;
import com.baidubce.rabbitmq.models.UpdateBrokerCountRequest;
import com.baidubce.rabbitmq.models.UpdateBrokerCountResponse;
import com.baidubce.rabbitmq.models.UpdateBrokerNodeTypeRequest;
import com.baidubce.rabbitmq.models.UpdateBrokerNodeTypeResponse;
import com.baidubce.rabbitmq.models.UpdateSecurityGroupsRequest;
import com.baidubce.rabbitmq.models.UpdateSecurityGroupsResponse;
import com.baidubce.rabbitmq.models.UpdatebrokerDiskCapacityRequest;
import com.baidubce.rabbitmq.models.UpdatebrokerDiskCapacityResponse;
import org.junit.Test;
import org.junit.Before;
import com.baidubce.BceClientConfiguration;
import com.baidubce.auth.BceApiKeyCredentials;
import java.util.ArrayList;

/**
 * API tests for RabbitmqClient
 */
public class RabbitmqClientTest {

    private static final String AK = "";
    private static final String SK = "";
    private static final String API_KEY = "";
    private static final String SECRET_KEY = "";
    private RabbitmqClient rabbitmqClient;

    @Before
    public void setUp() {
        BceClientConfiguration config = new BceClientConfiguration();

        // ==== AK/SK 鉴权 ====
        // config.setCredentials(new DefaultBceCredentials(AK, SK));

        // ==== AccessToken 鉴权（API Key / Secret Key 换取 AccessToken）====
        // config.setCredentials(new BceAccessTokenCredentials(API_KEY, SECRET_KEY));

        // ==== API Key 鉴权 ====
        config.setCredentials(new BceApiKeyCredentials(API_KEY));

        rabbitmqClient = new RabbitmqClient(config);
    }

    /**
     * createCluster
     *
     */
    @Test
    public void createClusterTest() {
        CreateClusterRequest createClusterRequest = new CreateClusterRequest();
        createClusterRequest.setName("");
        createClusterRequest.setDescription("");
        createClusterRequest.setMode("");
        createClusterRequest.setType("");
        createClusterRequest.setProvisioned(null);
        createClusterRequest.setTags(new ArrayList<>());
        createClusterRequest.setTagsTagKey("");
        createClusterRequest.setTagsTagValue("");
        CreateClusterResponse response = rabbitmqClient.createCluster(createClusterRequest);
        System.out.println(response);
    }
    /**
     * deleteCluster
     *
     */
    @Test
    public void deleteClusterTest() {
        DeleteClusterRequest deleteClusterRequest = new DeleteClusterRequest();
        deleteClusterRequest.setClusterId("");
        DeleteClusterResponse response = rabbitmqClient.deleteCluster(deleteClusterRequest);
        System.out.println(response);
    }
    /**
     * getAccessEndpointsByClusterId
     *
     */
    @Test
    public void getAccessEndpointsByClusterIdTest() {
        GetAccessEndpointsByClusterIdRequest getAccessEndpointsByClusterIdRequest = new GetAccessEndpointsByClusterIdRequest();
        getAccessEndpointsByClusterIdRequest.setClusterId("");
        GetAccessEndpointsByClusterIdResponse response = rabbitmqClient.getAccessEndpointsByClusterId(getAccessEndpointsByClusterIdRequest);
        System.out.println(response);
    }
    /**
     * getClusterDetail
     *
     */
    @Test
    public void getClusterDetailTest() {
        GetClusterDetailRequest getClusterDetailRequest = new GetClusterDetailRequest();
        getClusterDetailRequest.setClusterId("");
        GetClusterDetailResponse response = rabbitmqClient.getClusterDetail(getClusterDetailRequest);
        System.out.println(response);
    }
    /**
     * getNodesByCluster
     *
     */
    @Test
    public void getNodesByClusterTest() {
        GetNodesByClusterRequest getNodesByClusterRequest = new GetNodesByClusterRequest();
        getNodesByClusterRequest.setClusterId("");
        getNodesByClusterRequest.setMarker("");
        getNodesByClusterRequest.setMaxKeys(0);
        getNodesByClusterRequest.setState("");
        GetNodesByClusterResponse response = rabbitmqClient.getNodesByCluster(getNodesByClusterRequest);
        System.out.println(response);
    }
    /**
     * getOperationsDetail
     *
     */
    @Test
    public void getOperationsDetailTest() {
        GetOperationsDetailRequest getOperationsDetailRequest = new GetOperationsDetailRequest();
        getOperationsDetailRequest.setClusterId("");
        getOperationsDetailRequest.setActionId("");
        getOperationsDetailRequest.setOperationId("");
        GetOperationsDetailResponse response = rabbitmqClient.getOperationsDetail(getOperationsDetailRequest);
        System.out.println(response);
    }
    /**
     * queryClusterList
     *
     */
    @Test
    public void queryClusterListTest() {
        QueryClusterListRequest queryClusterListRequest = new QueryClusterListRequest();
        queryClusterListRequest.setMarker("");
        queryClusterListRequest.setMaxKeys(0);
        queryClusterListRequest.setClusterName("");
        queryClusterListRequest.setState("");
        queryClusterListRequest.setMode("");
        queryClusterListRequest.setRabbitmqVersion("");
        queryClusterListRequest.setPayment("");
        queryClusterListRequest.setTagKey("");
        queryClusterListRequest.setTagValue("");
        QueryClusterListResponse response = rabbitmqClient.queryClusterList(queryClusterListRequest);
        System.out.println(response);
    }
    /**
     * queryTaskDetail
     *
     */
    @Test
    public void queryTaskDetailTest() {
        QueryTaskDetailRequest queryTaskDetailRequest = new QueryTaskDetailRequest();
        queryTaskDetailRequest.setClusterId("");
        queryTaskDetailRequest.setActionId("");
        QueryTaskDetailResponse response = rabbitmqClient.queryTaskDetail(queryTaskDetailRequest);
        System.out.println(response);
    }
    /**
     * queryTaskList
     *
     */
    @Test
    public void queryTaskListTest() {
        QueryTaskListRequest queryTaskListRequest = new QueryTaskListRequest();
        queryTaskListRequest.setClusterId("");
        queryTaskListRequest.setMarker("");
        queryTaskListRequest.setMaxKeys(0);
        queryTaskListRequest.setName("");
        QueryTaskListResponse response = rabbitmqClient.queryTaskList(queryTaskListRequest);
        System.out.println(response);
    }
    /**
     * startCluster
     *
     */
    @Test
    public void startClusterTest() {
        StartClusterRequest startClusterRequest = new StartClusterRequest();
        startClusterRequest.setClusterId("");
        StartClusterResponse response = rabbitmqClient.startCluster(startClusterRequest);
        System.out.println(response);
    }
    /**
     * stopCluster
     *
     */
    @Test
    public void stopClusterTest() {
        StopClusterRequest stopClusterRequest = new StopClusterRequest();
        stopClusterRequest.setClusterId("");
        StopClusterResponse response = rabbitmqClient.stopCluster(stopClusterRequest);
        System.out.println(response);
    }
    /**
     * switchEip
     *
     */
    @Test
    public void switchEipTest() {
        SwitchEipRequest switchEipRequest = new SwitchEipRequest();
        switchEipRequest.setClusterId("");
        switchEipRequest.setPublicIpEnabled(false);
        SwitchEipResponse response = rabbitmqClient.switchEip(switchEipRequest);
        System.out.println(response);
    }
    /**
     * updateBrokerCount
     *
     */
    @Test
    public void updateBrokerCountTest() {
        UpdateBrokerCountRequest updateBrokerCountRequest = new UpdateBrokerCountRequest();
        updateBrokerCountRequest.setClusterId("");
        updateBrokerCountRequest.setNumberOfBrokerNodes(0);
        updateBrokerCountRequest.setCouponIds(new ArrayList<>());
        updateBrokerCountRequest.setIsAutoPay(false);
        UpdateBrokerCountResponse response = rabbitmqClient.updateBrokerCount(updateBrokerCountRequest);
        System.out.println(response);
    }
    /**
     * updateBrokerNodeType
     *
     */
    @Test
    public void updateBrokerNodeTypeTest() {
        UpdateBrokerNodeTypeRequest updateBrokerNodeTypeRequest = new UpdateBrokerNodeTypeRequest();
        updateBrokerNodeTypeRequest.setClusterId("");
        updateBrokerNodeTypeRequest.setNodeType("");
        updateBrokerNodeTypeRequest.setCouponIds(new ArrayList<>());
        updateBrokerNodeTypeRequest.setIsAutoPay(false);
        UpdateBrokerNodeTypeResponse response = rabbitmqClient.updateBrokerNodeType(updateBrokerNodeTypeRequest);
        System.out.println(response);
    }
    /**
     * updateSecurityGroups
     *
     */
    @Test
    public void updateSecurityGroupsTest() {
        UpdateSecurityGroupsRequest updateSecurityGroupsRequest = new UpdateSecurityGroupsRequest();
        updateSecurityGroupsRequest.setClusterId("");
        updateSecurityGroupsRequest.setSecurityGroupIds(new ArrayList<>());
        UpdateSecurityGroupsResponse response = rabbitmqClient.updateSecurityGroups(updateSecurityGroupsRequest);
        System.out.println(response);
    }
    /**
     * updatebrokerDiskCapacity
     *
     */
    @Test
    public void updatebrokerDiskCapacityTest() {
        UpdatebrokerDiskCapacityRequest updatebrokerDiskCapacityRequest = new UpdatebrokerDiskCapacityRequest();
        updatebrokerDiskCapacityRequest.setClusterId("");
        updatebrokerDiskCapacityRequest.setStorageSize(0);
        updatebrokerDiskCapacityRequest.setCouponIds(new ArrayList<>());
        updatebrokerDiskCapacityRequest.setIsAutoPay(false);
        UpdatebrokerDiskCapacityResponse response = rabbitmqClient.updatebrokerDiskCapacity(updatebrokerDiskCapacityRequest);
        System.out.println(response);
    }
}
