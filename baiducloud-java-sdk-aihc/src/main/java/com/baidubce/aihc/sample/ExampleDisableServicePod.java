package com.baidubce.aihc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.aihc.AihcClient;
import com.baidubce.aihc.models.DisableServicePodRequest;
import com.baidubce.aihc.models.DisableServicePodResponse;

public class ExampleDisableServicePod {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        AihcClient client = new AihcClient(bceClientConfig);
        DisableServicePodRequest disableServicePodRequest = new DisableServicePodRequest();
        disableServicePodRequest.setServiceId("");
        disableServicePodRequest.setInstanceId("");
        disableServicePodRequest.setBlock(false);
        try {
            DisableServicePodResponse response = client.disableServicePod(disableServicePodRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
