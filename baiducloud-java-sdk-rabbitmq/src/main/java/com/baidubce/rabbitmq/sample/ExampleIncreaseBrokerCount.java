package com.baidubce.rabbitmq.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.BceApiKeyCredentials;
import com.baidubce.rabbitmq.RabbitmqClient;
import com.baidubce.rabbitmq.models.IncreaseBrokerCountRequest;
import com.baidubce.rabbitmq.models.IncreaseBrokerCountResponse;
import java.util.ArrayList;

public class ExampleIncreaseBrokerCount {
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
        IncreaseBrokerCountRequest increaseBrokerCountRequest = new IncreaseBrokerCountRequest();
        increaseBrokerCountRequest.setClusterId("");
        increaseBrokerCountRequest.setNumberOfBrokerNodes(0);
        increaseBrokerCountRequest.setCouponIds(new ArrayList<>());
        increaseBrokerCountRequest.setIsAutoPay(false);
        try {
            IncreaseBrokerCountResponse response = client.increaseBrokerCount(increaseBrokerCountRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
