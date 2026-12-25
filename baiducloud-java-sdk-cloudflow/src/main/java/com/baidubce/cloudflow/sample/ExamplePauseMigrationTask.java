package com.baidubce.cloudflow.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cloudflow.CloudflowClient;
import com.baidubce.cloudflow.models.PauseMigrationTaskRequest;
import com.baidubce.cloudflow.models.PauseMigrationTaskResponse;

public class ExamplePauseMigrationTask {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CloudflowClient client = new CloudflowClient(bceClientConfig);
        PauseMigrationTaskRequest pauseMigrationTaskRequest = new PauseMigrationTaskRequest();
        pauseMigrationTaskRequest.setTaskID("");
        try {
            PauseMigrationTaskResponse response = client.pauseMigrationTask(pauseMigrationTaskRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
