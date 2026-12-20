package com.baidubce.rabbitmq.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.BceApiKeyCredentials;
import com.baidubce.rabbitmq.RabbitmqClient;
import com.baidubce.rabbitmq.models.CreateClusterGetPriceRequest;
import com.baidubce.rabbitmq.models.CreateClusterGetPriceResponse;

public class ExampleCreateClusterGetPrice {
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

        RabbitmqClient client = new RabbitmqClient(bceClientConfig);
        CreateClusterGetPriceRequest createClusterGetPriceRequest = new CreateClusterGetPriceRequest();
        createClusterGetPriceRequest.setPayment("");
        createClusterGetPriceRequest.setTimeLength(0);
        createClusterGetPriceRequest.setTimeUnit("");
        createClusterGetPriceRequest.setNodeType("");
        createClusterGetPriceRequest.setNumberOfBrokerNodes(0);
        createClusterGetPriceRequest.setStorageType("");
        createClusterGetPriceRequest.setStorageSize(0);
        try {
            CreateClusterGetPriceResponse response = client.createClusterGetPrice(createClusterGetPriceRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
