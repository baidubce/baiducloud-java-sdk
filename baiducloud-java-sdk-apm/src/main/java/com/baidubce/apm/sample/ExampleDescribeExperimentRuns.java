package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeExperimentRunsRequest;
import com.baidubce.apm.models.DescribeExperimentRunsResponse;
import java.util.ArrayList;

public class ExampleDescribeExperimentRuns {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeExperimentRunsRequest describeExperimentRunsRequest = new DescribeExperimentRunsRequest();
        describeExperimentRunsRequest.setExperimentStrategyId("");
        describeExperimentRunsRequest.setExecuteType("");
        describeExperimentRunsRequest.setDatasetId("");
        describeExperimentRunsRequest.setState("");
        describeExperimentRunsRequest.setName("");
        describeExperimentRunsRequest.setEvaluatorId("");
        describeExperimentRunsRequest.setTargetLlmId("");
        describeExperimentRunsRequest.setTargetAgentId("");
        describeExperimentRunsRequest.setIds(new ArrayList<>());
        describeExperimentRunsRequest.setBeginTimestamp("");
        describeExperimentRunsRequest.setEndTimestamp("");
        describeExperimentRunsRequest.setOrderBy("");
        describeExperimentRunsRequest.setOrder("");
        describeExperimentRunsRequest.setPageNo(0);
        describeExperimentRunsRequest.setPageSize(0);
        try {
            DescribeExperimentRunsResponse response = client.describeExperimentRuns(describeExperimentRunsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
