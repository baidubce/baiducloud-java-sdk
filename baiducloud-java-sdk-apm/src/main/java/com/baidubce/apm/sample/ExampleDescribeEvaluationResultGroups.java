package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeEvaluationResultGroupsRequest;
import com.baidubce.apm.models.DescribeEvaluationResultGroupsResponse;
import java.util.ArrayList;

public class ExampleDescribeEvaluationResultGroups {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeEvaluationResultGroupsRequest describeEvaluationResultGroupsRequest = new DescribeEvaluationResultGroupsRequest();
        describeEvaluationResultGroupsRequest.setEvaluationRunId("");
        describeEvaluationResultGroupsRequest.setService("");
        describeEvaluationResultGroupsRequest.setEvaluatorName("");
        describeEvaluationResultGroupsRequest.setSessionId("");
        describeEvaluationResultGroupsRequest.setTraceId("");
        describeEvaluationResultGroupsRequest.setDatasetRecordId("");
        describeEvaluationResultGroupsRequest.setDataInput("");
        describeEvaluationResultGroupsRequest.setScoreValues(new ArrayList<>());
        describeEvaluationResultGroupsRequest.setState("");
        describeEvaluationResultGroupsRequest.setBeginTimestamp(0L);
        describeEvaluationResultGroupsRequest.setEndTimestamp(0L);
        describeEvaluationResultGroupsRequest.setMinNormalizedScore(0.0);
        describeEvaluationResultGroupsRequest.setMaxNormalizedScore(0.0);
        describeEvaluationResultGroupsRequest.setMinNormalizedScoreAvg(0.0);
        describeEvaluationResultGroupsRequest.setMaxNormalizedScoreAvg(0.0);
        describeEvaluationResultGroupsRequest.setPageNo(0);
        describeEvaluationResultGroupsRequest.setPageSize(0);
        try {
            DescribeEvaluationResultGroupsResponse response = client.describeEvaluationResultGroups(describeEvaluationResultGroupsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
