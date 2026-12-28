package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeExperimentResultsRequest;
import com.baidubce.apm.models.DescribeExperimentResultsResponse;
import java.util.ArrayList;

public class ExampleDescribeExperimentResults {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeExperimentResultsRequest describeExperimentResultsRequest = new DescribeExperimentResultsRequest();
        describeExperimentResultsRequest.setExperimentRunId("");
        describeExperimentResultsRequest.setState("");
        describeExperimentResultsRequest.setEvaluationState("");
        describeExperimentResultsRequest.setEvaluationResults(new ArrayList<>());
        describeExperimentResultsRequest.setDatasetRecords(new ArrayList<>());
        describeExperimentResultsRequest.setMarker("");
        describeExperimentResultsRequest.setDatasetRecordId("");
        try {
            DescribeExperimentResultsResponse response = client.describeExperimentResults(describeExperimentResultsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
