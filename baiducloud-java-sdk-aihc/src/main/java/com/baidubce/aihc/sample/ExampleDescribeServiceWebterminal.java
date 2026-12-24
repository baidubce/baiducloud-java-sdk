package com.baidubce.aihc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.aihc.AihcClient;
import com.baidubce.aihc.models.DescribeServiceWebterminalRequest;
import com.baidubce.aihc.models.DescribeServiceWebterminalResponse;

public class ExampleDescribeServiceWebterminal {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        AihcClient client = new AihcClient(bceClientConfig);
        DescribeServiceWebterminalRequest describeServiceWebterminalRequest = new DescribeServiceWebterminalRequest();
        describeServiceWebterminalRequest.setServiceId("");
        describeServiceWebterminalRequest.setInstanceId("");
        describeServiceWebterminalRequest.setResourcePoolId("");
        describeServiceWebterminalRequest.setQueue("");
        describeServiceWebterminalRequest.setResourcePoolType("");
        describeServiceWebterminalRequest.setCommandType("");
        describeServiceWebterminalRequest.setHandshakeTimeoutSecond(0);
        describeServiceWebterminalRequest.setPingTimeoutSecond(0);
        try {
            DescribeServiceWebterminalResponse response = client.describeServiceWebterminal(describeServiceWebterminalRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
