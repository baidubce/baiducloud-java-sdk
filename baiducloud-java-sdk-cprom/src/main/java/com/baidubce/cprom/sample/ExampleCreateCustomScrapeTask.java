package com.baidubce.cprom.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cprom.CpromClient;
import com.baidubce.cprom.models.CreateCustomScrapeTaskRequest;
import com.baidubce.cprom.models.CreateCustomScrapeTaskResponse;

public class ExampleCreateCustomScrapeTask {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CpromClient client = new CpromClient(bceClientConfig);
        CreateCustomScrapeTaskRequest createCustomScrapeTaskRequest = new CreateCustomScrapeTaskRequest();
        createCustomScrapeTaskRequest.setInstanceId("");
        createCustomScrapeTaskRequest.setAgentId("");
        createCustomScrapeTaskRequest.setConfig("");
        try {
            CreateCustomScrapeTaskResponse response = client.createCustomScrapeTask(createCustomScrapeTaskRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
