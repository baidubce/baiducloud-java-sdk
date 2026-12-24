package com.baidubce.aihc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.aihc.AihcClient;
import com.baidubce.aihc.models.DescribeJobsRequest;
import com.baidubce.aihc.models.DescribeJobsResponse;

public class ExampleDescribeJobs {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        AihcClient client = new AihcClient(bceClientConfig);
        DescribeJobsRequest describeJobsRequest = new DescribeJobsRequest();
        describeJobsRequest.setQueueID("");
        describeJobsRequest.setQueue("");
        describeJobsRequest.setStatus("");
        describeJobsRequest.setKeywordType("");
        describeJobsRequest.setKeyword("");
        describeJobsRequest.setOrderBy("");
        describeJobsRequest.setOrder("");
        describeJobsRequest.setPageNumber(0);
        describeJobsRequest.setPageSize(0);
        try {
            DescribeJobsResponse response = client.describeJobs(describeJobsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
