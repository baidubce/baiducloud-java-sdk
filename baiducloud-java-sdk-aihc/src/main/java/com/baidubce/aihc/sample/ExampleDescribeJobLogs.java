package com.baidubce.aihc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.aihc.AihcClient;
import com.baidubce.aihc.models.DescribeJobLogsRequest;
import com.baidubce.aihc.models.DescribeJobLogsResponse;

public class ExampleDescribeJobLogs {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        AihcClient client = new AihcClient(bceClientConfig);
        DescribeJobLogsRequest describeJobLogsRequest = new DescribeJobLogsRequest();
        describeJobLogsRequest.setJobId("");
        describeJobLogsRequest.setPodName("");
        describeJobLogsRequest.setKeywords("");
        describeJobLogsRequest.setStartTime("");
        describeJobLogsRequest.setEndTime("");
        describeJobLogsRequest.setMaxLines("");
        describeJobLogsRequest.setChunkSize("");
        describeJobLogsRequest.setMarker("");
        try {
            DescribeJobLogsResponse response = client.describeJobLogs(describeJobLogsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
