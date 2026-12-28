package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeAgentApisRequest;
import com.baidubce.apm.models.DescribeAgentApisResponse;

public class ExampleDescribeAgentApis {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeAgentApisRequest describeAgentApisRequest = new DescribeAgentApisRequest();
        describeAgentApisRequest.setName("");
        describeAgentApisRequest.setOrderBy("");
        describeAgentApisRequest.setOrder("");
        describeAgentApisRequest.setPageNo(0);
        describeAgentApisRequest.setPageSize(0);
        try {
            DescribeAgentApisResponse response = client.describeAgentApis(describeAgentApisRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
