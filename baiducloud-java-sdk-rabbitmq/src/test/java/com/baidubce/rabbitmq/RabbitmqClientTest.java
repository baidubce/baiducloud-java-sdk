package com.baidubce.rabbitmq;

import com.baidubce.rabbitmq.models.CreateClusterRequest;
import com.baidubce.rabbitmq.models.CreateClusterResponse;
import com.baidubce.rabbitmq.models.DeleteClusterRequest;
import com.baidubce.rabbitmq.models.DeleteClusterResponse;
import com.baidubce.rabbitmq.models.ExpandBrokerDiskCapacityRequest;
import com.baidubce.rabbitmq.models.ExpandBrokerDiskCapacityResponse;
import com.baidubce.rabbitmq.models.GetActionRequest;
import com.baidubce.rabbitmq.models.GetActionResponse;
import com.baidubce.rabbitmq.models.GetClusterAccessEndpointsRequest;
import com.baidubce.rabbitmq.models.GetClusterAccessEndpointsResponse;
import com.baidubce.rabbitmq.models.GetClusterDetailRequest;
import com.baidubce.rabbitmq.models.GetClusterDetailResponse;
import com.baidubce.rabbitmq.models.GetClusterNodesRequest;
import com.baidubce.rabbitmq.models.GetClusterNodesResponse;
import com.baidubce.rabbitmq.models.GetOperationRequest;
import com.baidubce.rabbitmq.models.GetOperationResponse;
import com.baidubce.rabbitmq.models.IncreaseBrokerCountRequest;
import com.baidubce.rabbitmq.models.IncreaseBrokerCountResponse;
import com.baidubce.rabbitmq.models.ListActionsRequest;
import com.baidubce.rabbitmq.models.ListActionsResponse;
import com.baidubce.rabbitmq.models.ListClustersRequest;
import com.baidubce.rabbitmq.models.ListClustersResponse;
import com.baidubce.rabbitmq.models.StartClusterRequest;
import com.baidubce.rabbitmq.models.StartClusterResponse;
import com.baidubce.rabbitmq.models.StopClusterRequest;
import com.baidubce.rabbitmq.models.StopClusterResponse;
import com.baidubce.rabbitmq.models.SwitchClusterPublicAccessRequest;
import com.baidubce.rabbitmq.models.SwitchClusterPublicAccessResponse;
import com.baidubce.rabbitmq.models.UpdateBrokerNodeTypeRequest;
import com.baidubce.rabbitmq.models.UpdateBrokerNodeTypeResponse;
import com.baidubce.rabbitmq.models.UpdateSecurityGroupsRequest;
import com.baidubce.rabbitmq.models.UpdateSecurityGroupsResponse;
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
     * expandBrokerDiskCapacity
     *
     */
    @Test
    public void expandBrokerDiskCapacityTest() {
        ExpandBrokerDiskCapacityRequest expandBrokerDiskCapacityRequest = new ExpandBrokerDiskCapacityRequest();
        expandBrokerDiskCapacityRequest.setClusterId("");
        expandBrokerDiskCapacityRequest.setStorageSize(0);
        expandBrokerDiskCapacityRequest.setCouponIds(new ArrayList<>());
        expandBrokerDiskCapacityRequest.setIsAutoPay(false);
        ExpandBrokerDiskCapacityResponse response = rabbitmqClient.expandBrokerDiskCapacity(expandBrokerDiskCapacityRequest);
        System.out.println(response);
    }
    /**
     * getAction
     *
     */
    @Test
    public void getActionTest() {
        GetActionRequest getActionRequest = new GetActionRequest();
        getActionRequest.setClusterId("");
        getActionRequest.setActionId("");
        GetActionResponse response = rabbitmqClient.getAction(getActionRequest);
        System.out.println(response);
    }
    /**
     * getClusterAccessEndpoints
     *
     */
    @Test
    public void getClusterAccessEndpointsTest() {
        GetClusterAccessEndpointsRequest getClusterAccessEndpointsRequest = new GetClusterAccessEndpointsRequest();
        getClusterAccessEndpointsRequest.setClusterId("");
        GetClusterAccessEndpointsResponse response = rabbitmqClient.getClusterAccessEndpoints(getClusterAccessEndpointsRequest);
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
     * getClusterNodes
     *
     */
    @Test
    public void getClusterNodesTest() {
        GetClusterNodesRequest getClusterNodesRequest = new GetClusterNodesRequest();
        getClusterNodesRequest.setClusterId("");
        getClusterNodesRequest.setMarker("");
        getClusterNodesRequest.setMaxKeys(0);
        getClusterNodesRequest.setState("");
        GetClusterNodesResponse response = rabbitmqClient.getClusterNodes(getClusterNodesRequest);
        System.out.println(response);
    }
    /**
     * getOperation
     *
     */
    @Test
    public void getOperationTest() {
        GetOperationRequest getOperationRequest = new GetOperationRequest();
        getOperationRequest.setClusterId("");
        getOperationRequest.setActionId("");
        getOperationRequest.setOperationId("");
        GetOperationResponse response = rabbitmqClient.getOperation(getOperationRequest);
        System.out.println(response);
    }
    /**
     * increaseBrokerCount
     *
     */
    @Test
    public void increaseBrokerCountTest() {
        IncreaseBrokerCountRequest increaseBrokerCountRequest = new IncreaseBrokerCountRequest();
        increaseBrokerCountRequest.setClusterId("");
        increaseBrokerCountRequest.setNumberOfBrokerNodes(0);
        increaseBrokerCountRequest.setCouponIds(new ArrayList<>());
        increaseBrokerCountRequest.setIsAutoPay(false);
        IncreaseBrokerCountResponse response = rabbitmqClient.increaseBrokerCount(increaseBrokerCountRequest);
        System.out.println(response);
    }
    /**
     * listActions
     *
     */
    @Test
    public void listActionsTest() {
        ListActionsRequest listActionsRequest = new ListActionsRequest();
        listActionsRequest.setClusterId("");
        listActionsRequest.setMarker("");
        listActionsRequest.setMaxKeys(0);
        listActionsRequest.setName("");
        ListActionsResponse response = rabbitmqClient.listActions(listActionsRequest);
        System.out.println(response);
    }
    /**
     * listClusters
     *
     */
    @Test
    public void listClustersTest() {
        ListClustersRequest listClustersRequest = new ListClustersRequest();
        listClustersRequest.setMarker("");
        listClustersRequest.setMaxKeys(0);
        listClustersRequest.setClusterName("");
        listClustersRequest.setState("");
        listClustersRequest.setMode("");
        listClustersRequest.setRabbitmqVersion("");
        listClustersRequest.setPayment("");
        listClustersRequest.setTagKey("");
        listClustersRequest.setTagValue("");
        ListClustersResponse response = rabbitmqClient.listClusters(listClustersRequest);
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
     * switchClusterPublicAccess
     *
     */
    @Test
    public void switchClusterPublicAccessTest() {
        SwitchClusterPublicAccessRequest switchClusterPublicAccessRequest = new SwitchClusterPublicAccessRequest();
        switchClusterPublicAccessRequest.setClusterId("");
        switchClusterPublicAccessRequest.setPublicAccessEnabled(false);
        SwitchClusterPublicAccessResponse response = rabbitmqClient.switchClusterPublicAccess(switchClusterPublicAccessRequest);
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
}
