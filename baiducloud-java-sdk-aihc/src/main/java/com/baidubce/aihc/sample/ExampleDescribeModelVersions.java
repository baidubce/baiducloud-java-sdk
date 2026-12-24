package com.baidubce.aihc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.aihc.AihcClient;
import com.baidubce.aihc.models.DescribeModelVersionsRequest;
import com.baidubce.aihc.models.DescribeModelVersionsResponse;

public class ExampleDescribeModelVersions {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        AihcClient client = new AihcClient(bceClientConfig);
        DescribeModelVersionsRequest describeModelVersionsRequest = new DescribeModelVersionsRequest();
        describeModelVersionsRequest.setModelId("");
        describeModelVersionsRequest.setPageNumber(0);
        describeModelVersionsRequest.setPageSize(0);
        try {
            DescribeModelVersionsResponse response = client.describeModelVersions(describeModelVersionsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
