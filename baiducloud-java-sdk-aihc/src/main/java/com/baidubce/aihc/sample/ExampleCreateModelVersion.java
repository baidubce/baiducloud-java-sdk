package com.baidubce.aihc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.aihc.AihcClient;
import com.baidubce.aihc.models.CreateModelVersionRequest;
import com.baidubce.aihc.models.CreateModelVersionResponse;

public class ExampleCreateModelVersion {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        AihcClient client = new AihcClient(bceClientConfig);
        CreateModelVersionRequest createModelVersionRequest = new CreateModelVersionRequest();
        createModelVersionRequest.setModelId("");
        createModelVersionRequest.setStorageBucket("");
        createModelVersionRequest.setStoragePath("");
        createModelVersionRequest.setDescription("");
        createModelVersionRequest.setSource("");
        createModelVersionRequest.setModelMetrics("");
        try {
            CreateModelVersionResponse response = client.createModelVersion(createModelVersionRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
