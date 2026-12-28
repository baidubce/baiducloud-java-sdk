package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeEvaluatorsRequest;
import com.baidubce.apm.models.DescribeEvaluatorsResponse;
import java.util.ArrayList;

public class ExampleDescribeEvaluators {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeEvaluatorsRequest describeEvaluatorsRequest = new DescribeEvaluatorsRequest();
        describeEvaluatorsRequest.setName("");
        describeEvaluatorsRequest.setSource("");
        describeEvaluatorsRequest.setTag("");
        describeEvaluatorsRequest.setGranules(new ArrayList<>());
        describeEvaluatorsRequest.setSkillIds(new ArrayList<>());
        describeEvaluatorsRequest.setMethod("");
        describeEvaluatorsRequest.setScoreTypes("");
        describeEvaluatorsRequest.setOrderBy("");
        describeEvaluatorsRequest.setOrder("");
        describeEvaluatorsRequest.setPageNo(0);
        describeEvaluatorsRequest.setPageSize(0);
        try {
            DescribeEvaluatorsResponse response = client.describeEvaluators(describeEvaluatorsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
