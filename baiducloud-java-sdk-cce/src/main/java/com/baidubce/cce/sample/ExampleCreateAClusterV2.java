package com.baidubce.cce.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cce.CceClient;
import com.baidubce.cce.models.CreateAClusterV2Request;
import com.baidubce.cce.models.K8SCustomConfig;
import com.baidubce.cce.models.ContainerNetworkConfig;
import com.baidubce.cce.models.CreateClusterOptions;
import com.baidubce.cce.models.ClusterSpec;
import com.baidubce.cce.models.MasterConfig;
import com.baidubce.cce.models.CreateAClusterV2Response;
import java.util.ArrayList;

public class ExampleCreateAClusterV2 {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CceClient client = new CceClient(bceClientConfig);
        ClusterSpec cluster = new ClusterSpec();
        cluster.setClusterID("");
        cluster.setClusterName("");
        cluster.setClusterType("");
        cluster.setDescription("");
        cluster.setK8sVersion("");
        cluster.setRuntimeType("");
        cluster.setRuntimeVersion("");
        cluster.setVpcID("");
        cluster.setVpcCIDR("");
        cluster.setVpcCIDRIPv6("");
        cluster.setPlugins(new ArrayList<>());
        MasterConfig masterConfig = new MasterConfig();
        masterConfig.setMasterType("");
        masterConfig.setClusterHA(0);
        masterConfig.setClusterBLBVPCSubnetID("");
        masterConfig.setManagedClusterMasterOption(null);
        masterConfig.setExposedPublic(false);

        cluster.setMasterConfig(masterConfig);
        ContainerNetworkConfig containerNetworkConfig = new ContainerNetworkConfig();
        containerNetworkConfig.setMode("");
        containerNetworkConfig.setIpVersion("");
        containerNetworkConfig.setLbServiceVPCSubnetID("");
        containerNetworkConfig.setNodePortRangeMin(0);
        containerNetworkConfig.setNodePortRangeMax(0);
        containerNetworkConfig.setClusterPodCIDR("");
        containerNetworkConfig.setClusterIPServiceCIDR("");
        containerNetworkConfig.setMaxPodsPerNode(0);
        containerNetworkConfig.setKubeProxyMode("");

        cluster.setContainerNetworkConfig(containerNetworkConfig);
        K8SCustomConfig k8sCustomConfig = new K8SCustomConfig();
        k8sCustomConfig.setKubeAPIQPS(0);
        k8sCustomConfig.setKubeAPIBurst(0);

        cluster.setK8sCustomConfig(k8sCustomConfig);
        cluster.setPluginsConfig("");
        cluster.setForbidDelete(false);
        cluster.setResourceChargingOption(null);
        cluster.setAuthenticateMode("");
        cluster.setTags(new ArrayList<>());

        CreateClusterOptions options = new CreateClusterOptions();
        options.setSkipNetworkCheck(false);

        CreateAClusterV2Request createAClusterV2Request = new CreateAClusterV2Request();
        createAClusterV2Request.setCluster(cluster);
        createAClusterV2Request.setMasters(new ArrayList<>());
        createAClusterV2Request.setNodes(new ArrayList<>());
        createAClusterV2Request.setOptions(options);
        try {
            CreateAClusterV2Response response = client.createAClusterV2(createAClusterV2Request);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
