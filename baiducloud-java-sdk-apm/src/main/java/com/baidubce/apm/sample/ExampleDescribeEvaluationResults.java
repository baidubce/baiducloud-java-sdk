package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeEvaluationResultsRequest;
import com.baidubce.apm.models.DescribeEvaluationResultsResponse;
import java.util.ArrayList;

public class ExampleDescribeEvaluationResults {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeEvaluationResultsRequest describeEvaluationResultsRequest = new DescribeEvaluationResultsRequest();
        describeEvaluationResultsRequest.setEvaluationRunId("");
        describeEvaluationResultsRequest.setService("");
        describeEvaluationResultsRequest.setEvaluatorName("");
        describeEvaluationResultsRequest.setSessionId("");
        describeEvaluationResultsRequest.setTraceId("");
        describeEvaluationResultsRequest.setDatasetRecordId("");
        describeEvaluationResultsRequest.setDataInput("");
        describeEvaluationResultsRequest.setScoreValues(new ArrayList<>());
        describeEvaluationResultsRequest.setState("");
        describeEvaluationResultsRequest.setBeginTimestamp(0L);
        describeEvaluationResultsRequest.setEndTimestamp(0L);
        describeEvaluationResultsRequest.setMinNormalizedScore(0.0);
        describeEvaluationResultsRequest.setMaxNormalizedScore(0.0);
        describeEvaluationResultsRequest.setLimit(0);
        describeEvaluationResultsRequest.setMarker("");
        try {
            DescribeEvaluationResultsResponse response = client.describeEvaluationResults(describeEvaluationResultsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
