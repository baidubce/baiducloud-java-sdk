package com.baidubce.agentworks.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.BceApiKeyCredentials;
import com.baidubce.agentworks.AgentworksClient;
import com.baidubce.agentworks.models.UpdateModelServiceRequest;
import com.baidubce.agentworks.models.UpdateModelServiceResponse;

public class ExampleUpdateModelService {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        // String ak = "Your Ak";
        // String sk = "Your Sk";
        // bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        // ==== AccessToken 鉴权（API Key / Secret Key 换取 AccessToken）====
        // String apiKey = "Your ApiKey";
        // String secretKey = "Your SecretKey";
        // bceClientConfig.setCredentials(new BceAccessTokenCredentials(apiKey, secretKey));

        // ==== API Key 鉴权 ====
        String apiKey = "Your ApiKey";
        bceClientConfig.setCredentials(new BceApiKeyCredentials(apiKey));

        AgentworksClient client = new AgentworksClient(bceClientConfig);
        UpdateModelServiceRequest updateModelServiceRequest = new UpdateModelServiceRequest();
        updateModelServiceRequest.setServiceId("");
        updateModelServiceRequest.setDownstreamModelId("");
        updateModelServiceRequest.setBaseURL("");
        updateModelServiceRequest.setApiKey("");
        updateModelServiceRequest.setContextWindow(0);
        updateModelServiceRequest.setMaxOutput(0);
        try {
            UpdateModelServiceResponse response = client.updateModelService(updateModelServiceRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
