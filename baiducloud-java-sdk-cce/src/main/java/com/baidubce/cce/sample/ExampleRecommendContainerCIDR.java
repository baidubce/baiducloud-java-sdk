package com.baidubce.cce.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cce.CceClient;
import com.baidubce.cce.models.RecommendContainerCIDRRequest;
import com.baidubce.cce.models.RecommendContainerCIDRResponse;
import java.util.ArrayList;

public class ExampleRecommendContainerCIDR {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CceClient client = new CceClient(bceClientConfig);
        RecommendContainerCIDRRequest recommendContainerCIDRRequest = new RecommendContainerCIDRRequest();
        recommendContainerCIDRRequest.setClusterMaxNodeNum(0);
        recommendContainerCIDRRequest.setIpVersion("");
        recommendContainerCIDRRequest.setK8sVersion("");
        recommendContainerCIDRRequest.setMaxPodsPerNode(0);
        recommendContainerCIDRRequest.setPrivateNetCIDRs(new ArrayList<>());
        recommendContainerCIDRRequest.setPrivateNetCIDRIPv6s(new ArrayList<>());
        recommendContainerCIDRRequest.setVpcID("");
        recommendContainerCIDRRequest.setVpcCIDR("");
        recommendContainerCIDRRequest.setVpcCIDRIPv6("");
        try {
            RecommendContainerCIDRResponse response = client.recommendContainerCIDR(recommendContainerCIDRRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
