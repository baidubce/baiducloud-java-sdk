package com.baidubce.cce.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cce.CceClient;
import com.baidubce.cce.models.RecommendClusterIPCIDRRequest;
import com.baidubce.cce.models.RecommendClusterIPCIDRResponse;
import java.util.ArrayList;

public class ExampleRecommendClusterIPCIDR {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CceClient client = new CceClient(bceClientConfig);
        RecommendClusterIPCIDRRequest recommendClusterIPCIDRRequest = new RecommendClusterIPCIDRRequest();
        recommendClusterIPCIDRRequest.setClusterMaxServiceNum(0);
        recommendClusterIPCIDRRequest.setIpVersion("");
        recommendClusterIPCIDRRequest.setContainerCIDR("");
        recommendClusterIPCIDRRequest.setContainerCIDRIPv6("");
        recommendClusterIPCIDRRequest.setPrivateNetCIDRs(new ArrayList<>());
        recommendClusterIPCIDRRequest.setPrivateNetCIDRIPv6s(new ArrayList<>());
        recommendClusterIPCIDRRequest.setVpcID("");
        recommendClusterIPCIDRRequest.setVpcCIDR("");
        recommendClusterIPCIDRRequest.setVpcCIDRIPv6("");
        try {
            RecommendClusterIPCIDRResponse response = client.recommendClusterIPCIDR(recommendClusterIPCIDRRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
