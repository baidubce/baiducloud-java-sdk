package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeEvaluationRunsRequest;
import com.baidubce.apm.models.DescribeEvaluationRunsResponse;
import java.util.ArrayList;

public class ExampleDescribeEvaluationRuns {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeEvaluationRunsRequest describeEvaluationRunsRequest = new DescribeEvaluationRunsRequest();
        describeEvaluationRunsRequest.setEvaluationStrategyId("");
        describeEvaluationRunsRequest.setName("");
        describeEvaluationRunsRequest.setState("");
        describeEvaluationRunsRequest.setLlmApiIds(new ArrayList<>());
        describeEvaluationRunsRequest.setMode("");
        describeEvaluationRunsRequest.setOrderBy("");
        describeEvaluationRunsRequest.setOrder("");
        describeEvaluationRunsRequest.setPageNo(0);
        describeEvaluationRunsRequest.setPageSize(0);
        try {
            DescribeEvaluationRunsResponse response = client.describeEvaluationRuns(describeEvaluationRunsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
