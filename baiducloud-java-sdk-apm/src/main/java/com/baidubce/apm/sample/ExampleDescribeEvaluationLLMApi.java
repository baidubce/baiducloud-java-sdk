package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeEvaluationLLMApiRequest;
import com.baidubce.apm.models.DescribeEvaluationLLMApiResponse;

public class ExampleDescribeEvaluationLLMApi {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeEvaluationLLMApiRequest describeEvaluationLLMApiRequest = new DescribeEvaluationLLMApiRequest();
        describeEvaluationLLMApiRequest.setId("");
        try {
            DescribeEvaluationLLMApiResponse response = client.describeEvaluationLLMApi(describeEvaluationLLMApiRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
