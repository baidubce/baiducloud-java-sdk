package com.baidubce.cce.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cce.CceClient;
import com.baidubce.cce.models.CheckAuxiliaryIPCIDRRequest;
import com.baidubce.cce.models.CheckAuxiliaryIPCIDRResponse;

public class ExampleCheckAuxiliaryIPCIDR {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CceClient client = new CceClient(bceClientConfig);
        CheckAuxiliaryIPCIDRRequest checkAuxiliaryIPCIDRRequest = new CheckAuxiliaryIPCIDRRequest();
        checkAuxiliaryIPCIDRRequest.setIpVersion("");
        checkAuxiliaryIPCIDRRequest.setContainerCIDR("");
        checkAuxiliaryIPCIDRRequest.setContainerCIDRIPv6("");
        checkAuxiliaryIPCIDRRequest.setVpcID("");
        checkAuxiliaryIPCIDRRequest.setVpcCIDR("");
        checkAuxiliaryIPCIDRRequest.setVpcCIDRIPv6("");
        checkAuxiliaryIPCIDRRequest.setIsEBPF(false);
        try {
            CheckAuxiliaryIPCIDRResponse response = client.checkAuxiliaryIPCIDR(checkAuxiliaryIPCIDRRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
