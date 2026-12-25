package com.baidubce.cloudflow.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cloudflow.CloudflowClient;
import com.baidubce.cloudflow.models.GetMigrationResultRequest;
import com.baidubce.cloudflow.models.GetMigrationResultResponse;

public class ExampleGetMigrationResult {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CloudflowClient client = new CloudflowClient(bceClientConfig);
        GetMigrationResultRequest getMigrationResultRequest = new GetMigrationResultRequest();
        getMigrationResultRequest.setTaskID("");
        try {
            GetMigrationResultResponse response = client.getMigrationResult(getMigrationResultRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
