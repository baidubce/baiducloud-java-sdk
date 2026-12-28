package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeExperimentStrategiesRequest;
import com.baidubce.apm.models.DescribeExperimentStrategiesResponse;

public class ExampleDescribeExperimentStrategies {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeExperimentStrategiesRequest describeExperimentStrategiesRequest = new DescribeExperimentStrategiesRequest();
        describeExperimentStrategiesRequest.setName("");
        describeExperimentStrategiesRequest.setDatasetId("");
        describeExperimentStrategiesRequest.setEvaluationLlmApiId("");
        describeExperimentStrategiesRequest.setOrderBy("");
        describeExperimentStrategiesRequest.setOrder("");
        describeExperimentStrategiesRequest.setPageNo(0);
        describeExperimentStrategiesRequest.setPageSize(0);
        try {
            DescribeExperimentStrategiesResponse response = client.describeExperimentStrategies(describeExperimentStrategiesRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
