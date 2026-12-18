package com.baidubce.rocketmq.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.BceApiKeyCredentials;
import com.baidubce.rocketmq.RocketmqClient;
import com.baidubce.rocketmq.models.QueryClusterListRequest;
import com.baidubce.rocketmq.models.QueryClusterListResponse;

public class ExampleQueryClusterList {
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

        RocketmqClient client = new RocketmqClient(bceClientConfig);
        QueryClusterListRequest queryClusterListRequest = new QueryClusterListRequest();
        queryClusterListRequest.setPayment("");
        queryClusterListRequest.setState("");
        queryClusterListRequest.setClusterName("");
        queryClusterListRequest.setRocketmqVersion("");
        queryClusterListRequest.setArch("");
        queryClusterListRequest.setTagKey("");
        queryClusterListRequest.setTagValue("");
        queryClusterListRequest.setMarker("");
        queryClusterListRequest.setMaxKeys("");
        try {
            QueryClusterListResponse response = client.queryClusterList(queryClusterListRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
