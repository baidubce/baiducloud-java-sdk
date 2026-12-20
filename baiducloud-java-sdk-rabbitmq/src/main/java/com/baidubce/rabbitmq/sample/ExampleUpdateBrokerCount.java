package com.baidubce.rabbitmq.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.BceApiKeyCredentials;
import com.baidubce.rabbitmq.RabbitmqClient;
import com.baidubce.rabbitmq.models.UpdateBrokerCountRequest;
import com.baidubce.rabbitmq.models.UpdateBrokerCountResponse;
import java.util.ArrayList;

public class ExampleUpdateBrokerCount {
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
        UpdateBrokerCountRequest updateBrokerCountRequest = new UpdateBrokerCountRequest();
        updateBrokerCountRequest.setClusterId("");
        updateBrokerCountRequest.setNumberOfBrokerNodes(0);
        updateBrokerCountRequest.setCouponIds(new ArrayList<>());
        updateBrokerCountRequest.setIsAutoPay(false);
        try {
            UpdateBrokerCountResponse response = client.updateBrokerCount(updateBrokerCountRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
