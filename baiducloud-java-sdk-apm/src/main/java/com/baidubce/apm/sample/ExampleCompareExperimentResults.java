package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.CompareExperimentResultsRequest;
import com.baidubce.apm.models.CompareExperimentResultsResponse;
import java.util.ArrayList;

public class ExampleCompareExperimentResults {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        CompareExperimentResultsRequest compareExperimentResultsRequest = new CompareExperimentResultsRequest();
        compareExperimentResultsRequest.setBaseExperimentRunId("");
        compareExperimentResultsRequest.setCompareExprimentRunIds(new ArrayList<>());
        compareExperimentResultsRequest.setState("");
        compareExperimentResultsRequest.setEvaluationState("");
        compareExperimentResultsRequest.setEvaluationResults(new ArrayList<>());
        compareExperimentResultsRequest.setEvaluationResultsDelta(new ArrayList<>());
        compareExperimentResultsRequest.setDatasetRecords(new ArrayList<>());
        compareExperimentResultsRequest.setPageNo(0);
        compareExperimentResultsRequest.setPageSize(0);
        compareExperimentResultsRequest.setDatasetRecordId("");
        try {
            CompareExperimentResultsResponse response = client.compareExperimentResults(compareExperimentResultsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
