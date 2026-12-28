package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeEvaluationLLMApisRequest;
import com.baidubce.apm.models.DescribeEvaluationLLMApisResponse;

public class ExampleDescribeEvaluationLLMApis {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeEvaluationLLMApisRequest describeEvaluationLLMApisRequest = new DescribeEvaluationLLMApisRequest();
        describeEvaluationLLMApisRequest.setName("");
        describeEvaluationLLMApisRequest.setSource("");
        describeEvaluationLLMApisRequest.setModelName("");
        describeEvaluationLLMApisRequest.setOrderBy("");
        describeEvaluationLLMApisRequest.setOrder("");
        describeEvaluationLLMApisRequest.setPageNo(0);
        describeEvaluationLLMApisRequest.setPageSize(0);
        try {
            DescribeEvaluationLLMApisResponse response = client.describeEvaluationLLMApis(describeEvaluationLLMApisRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
