package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeEvaluatorTagsRequest;
import com.baidubce.apm.models.DescribeEvaluatorTagsResponse;

public class ExampleDescribeEvaluatorTags {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeEvaluatorTagsRequest describeEvaluatorTagsRequest = new DescribeEvaluatorTagsRequest();
        describeEvaluatorTagsRequest.setName("");
        describeEvaluatorTagsRequest.setEvaluatorName("");
        describeEvaluatorTagsRequest.setSource("");
        describeEvaluatorTagsRequest.setPageNo(0);
        describeEvaluatorTagsRequest.setPageSize(0);
        try {
            DescribeEvaluatorTagsResponse response = client.describeEvaluatorTags(describeEvaluatorTagsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
