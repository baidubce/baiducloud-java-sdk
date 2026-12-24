package com.baidubce.aihc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.aihc.AihcClient;
import com.baidubce.aihc.models.DescribeServiceLogsRequest;
import com.baidubce.aihc.models.DescribeServiceLogsResponse;

public class ExampleDescribeServiceLogs {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        AihcClient client = new AihcClient(bceClientConfig);
        DescribeServiceLogsRequest describeServiceLogsRequest = new DescribeServiceLogsRequest();
        describeServiceLogsRequest.setServiceId("");
        describeServiceLogsRequest.setInstanceId("");
        describeServiceLogsRequest.setStartTime("");
        describeServiceLogsRequest.setEndTime("");
        describeServiceLogsRequest.setKeywords("");
        describeServiceLogsRequest.setSort("");
        describeServiceLogsRequest.setMaxLines(0);
        describeServiceLogsRequest.setMarker("");
        try {
            DescribeServiceLogsResponse response = client.describeServiceLogs(describeServiceLogsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
