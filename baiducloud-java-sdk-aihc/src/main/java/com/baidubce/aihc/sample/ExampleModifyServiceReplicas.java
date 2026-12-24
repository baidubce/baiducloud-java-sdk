package com.baidubce.aihc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.aihc.AihcClient;
import com.baidubce.aihc.models.ModifyServiceReplicasRequest;
import com.baidubce.aihc.models.ModifyServiceReplicasResponse;

public class ExampleModifyServiceReplicas {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        AihcClient client = new AihcClient(bceClientConfig);
        ModifyServiceReplicasRequest modifyServiceReplicasRequest = new ModifyServiceReplicasRequest();
        modifyServiceReplicasRequest.setServiceId("");
        modifyServiceReplicasRequest.setInstanceCount(0);
        try {
            ModifyServiceReplicasResponse response = client.modifyServiceReplicas(modifyServiceReplicasRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
