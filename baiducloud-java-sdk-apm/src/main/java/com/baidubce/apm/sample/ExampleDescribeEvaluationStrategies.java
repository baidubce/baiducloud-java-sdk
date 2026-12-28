package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeEvaluationStrategiesRequest;
import com.baidubce.apm.models.DescribeEvaluationStrategiesResponse;
import com.baidubce.apm.models.ListEvalStrategyDatasourceFilter;

public class ExampleDescribeEvaluationStrategies {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        ListEvalStrategyDatasourceFilter datasource = new ListEvalStrategyDatasourceFilter();
        datasource.setGranule("");

        DescribeEvaluationStrategiesRequest describeEvaluationStrategiesRequest = new DescribeEvaluationStrategiesRequest();
        describeEvaluationStrategiesRequest.setName("");
        describeEvaluationStrategiesRequest.setDatasource(datasource);
        describeEvaluationStrategiesRequest.setOrderBy("");
        describeEvaluationStrategiesRequest.setOrder("");
        describeEvaluationStrategiesRequest.setPageNo(0);
        describeEvaluationStrategiesRequest.setPageSize(0);
        try {
            DescribeEvaluationStrategiesResponse response = client.describeEvaluationStrategies(describeEvaluationStrategiesRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
