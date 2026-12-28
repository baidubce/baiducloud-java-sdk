package com.baidubce.cce.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cce.CceClient;
import com.baidubce.cce.models.CheckContainerNetworkCIDRRequest;
import com.baidubce.cce.models.CheckContainerNetworkCIDRResponse;

public class ExampleCheckContainerNetworkCIDR {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CceClient client = new CceClient(bceClientConfig);
        CheckContainerNetworkCIDRRequest checkContainerNetworkCIDRRequest = new CheckContainerNetworkCIDRRequest();
        checkContainerNetworkCIDRRequest.setIpVersion("");
        checkContainerNetworkCIDRRequest.setClusterIPCIDR("");
        checkContainerNetworkCIDRRequest.setClusterIPCIDRIPv6("");
        checkContainerNetworkCIDRRequest.setContainerCIDR("");
        checkContainerNetworkCIDRRequest.setContainerCIDRIPv6("");
        checkContainerNetworkCIDRRequest.setMaxPodsPerNode(0);
        checkContainerNetworkCIDRRequest.setVpcID("");
        checkContainerNetworkCIDRRequest.setVpcCIDR("");
        checkContainerNetworkCIDRRequest.setVpcCIDRIPv6("");
        try {
            CheckContainerNetworkCIDRResponse response = client.checkContainerNetworkCIDR(checkContainerNetworkCIDRRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
