package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeScoreConfigsRequest;
import com.baidubce.apm.models.DescribeScoreConfigsResponse;

public class ExampleDescribeScoreConfigs {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeScoreConfigsRequest describeScoreConfigsRequest = new DescribeScoreConfigsRequest();
        describeScoreConfigsRequest.setSource("");
        describeScoreConfigsRequest.setState("");
        describeScoreConfigsRequest.setDataType("");
        describeScoreConfigsRequest.setName("");
        describeScoreConfigsRequest.setKeyword("");
        describeScoreConfigsRequest.setOrderBy("");
        describeScoreConfigsRequest.setOrder("");
        describeScoreConfigsRequest.setPageNo(0);
        describeScoreConfigsRequest.setPageSize(0);
        try {
            DescribeScoreConfigsResponse response = client.describeScoreConfigs(describeScoreConfigsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
