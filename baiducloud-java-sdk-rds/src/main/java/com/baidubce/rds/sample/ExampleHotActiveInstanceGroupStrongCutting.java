package com.baidubce.rds.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.rds.RdsClient;
import com.baidubce.rds.models.HotActiveInstanceGroupStrongCuttingRequest;
import com.baidubce.rds.models.HotActiveInstanceGroupStrongCuttingResponse;

public class ExampleHotActiveInstanceGroupStrongCutting {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        RdsClient client = new RdsClient(bceClientConfig);
        HotActiveInstanceGroupStrongCuttingRequest hotActiveInstanceGroupStrongCuttingRequest = new HotActiveInstanceGroupStrongCuttingRequest();
        hotActiveInstanceGroupStrongCuttingRequest.setGroupId("");
        hotActiveInstanceGroupStrongCuttingRequest.setLeaderId("");
        hotActiveInstanceGroupStrongCuttingRequest.setForce(0);
        hotActiveInstanceGroupStrongCuttingRequest.setMaxBehind(0);
        try {
            HotActiveInstanceGroupStrongCuttingResponse response = client.hotActiveInstanceGroupStrongCutting(hotActiveInstanceGroupStrongCuttingRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
