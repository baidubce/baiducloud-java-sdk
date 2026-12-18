package com.baidubce.rocketmq;

import com.baidubce.rocketmq.models.CreateClusterRequest;
import com.baidubce.rocketmq.models.CreateClusterResponse;
import com.baidubce.rocketmq.models.DeleteClusterRequest;
import com.baidubce.rocketmq.models.DeleteClusterResponse;
import com.baidubce.rocketmq.models.QueryClusterListRequest;
import com.baidubce.rocketmq.models.QueryClusterListResponse;
import org.junit.Test;
import org.junit.Before;
import com.baidubce.BceClientConfiguration;
import com.baidubce.auth.BceApiKeyCredentials;
import java.util.ArrayList;

/**
 * API tests for RocketmqClient
 */
public class RocketmqClientTest {

    private static final String AK = "";
    private static final String SK = "";
    private static final String API_KEY = "";
    private static final String SECRET_KEY = "";
    private RocketmqClient rocketmqClient;

    @Before
    public void setUp() {
        BceClientConfiguration config = new BceClientConfiguration();

        // ==== AK/SK 鉴权 ====
        // config.setCredentials(new DefaultBceCredentials(AK, SK));

        // ==== AccessToken 鉴权（API Key / Secret Key 换取 AccessToken）====
        // config.setCredentials(new BceAccessTokenCredentials(API_KEY, SECRET_KEY));

        // ==== API Key 鉴权 ====
        config.setCredentials(new BceApiKeyCredentials(API_KEY));

        rocketmqClient = new RocketmqClient(config);
    }

    /**
     * createCluster
     *
     */
    @Test
    public void createClusterTest() {
        CreateClusterRequest createClusterRequest = new CreateClusterRequest();
        createClusterRequest.setName("");
        createClusterRequest.setType("");
        createClusterRequest.setTags(new ArrayList<>());
        createClusterRequest.setProvisioned(null);
        createClusterRequest.setProvisionedVersion("");
        createClusterRequest.setProvisionedNumberOfBrokers(0);
        createClusterRequest.setProvisionedArch("");
        createClusterRequest.setProvisionedAclEnabled(false);
        createClusterRequest.setProvisionedEncryptionInTransit(new ArrayList<>());
        createClusterRequest.setProvisionedPayment("");
        createClusterRequest.setProvisionedBilling(null);
        createClusterRequest.setProvisionedZoneNames(new ArrayList<>());
        createClusterRequest.setProvisionedVpcId("");
        createClusterRequest.setProvisionedSubnetIds(new ArrayList<>());
        createClusterRequest.setProvisionedSecurityGroupIds(new ArrayList<>());
        createClusterRequest.setProvisionedNodeType("");
        createClusterRequest.setProvisionedDeploySetEnabled(false);
        createClusterRequest.setProvisionedStorageType("");
        createClusterRequest.setProvisionedStorageSize(0);
        createClusterRequest.setProvisionedPublicIpEnabled(false);
        createClusterRequest.setProvisionedPublicIpBandwidth(0);
        CreateClusterResponse response = rocketmqClient.createCluster(createClusterRequest);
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
        DeleteClusterResponse response = rocketmqClient.deleteCluster(deleteClusterRequest);
        System.out.println(response);
    }
    /**
     * queryClusterList
     *
     */
    @Test
    public void queryClusterListTest() {
        QueryClusterListRequest queryClusterListRequest = new QueryClusterListRequest();
        queryClusterListRequest.setPayment("");
        queryClusterListRequest.setState("");
        queryClusterListRequest.setClusterName("");
        queryClusterListRequest.setRocketmqVersion("");
        queryClusterListRequest.setArch("");
        queryClusterListRequest.setTagKey("");
        queryClusterListRequest.setTagValue("");
        queryClusterListRequest.setMarker("");
        queryClusterListRequest.setMaxKeys("");
        QueryClusterListResponse response = rocketmqClient.queryClusterList(queryClusterListRequest);
        System.out.println(response);
    }
}
