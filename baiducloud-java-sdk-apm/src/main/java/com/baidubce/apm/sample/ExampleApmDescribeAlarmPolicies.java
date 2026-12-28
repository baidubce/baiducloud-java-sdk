package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.ApmDescribeAlarmPoliciesRequest;
import com.baidubce.apm.models.ApmDescribeAlarmPoliciesResponse;

public class ExampleApmDescribeAlarmPolicies {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        ApmDescribeAlarmPoliciesRequest apmDescribeAlarmPoliciesRequest = new ApmDescribeAlarmPoliciesRequest();
        apmDescribeAlarmPoliciesRequest.setPolicyName("");
        apmDescribeAlarmPoliciesRequest.setPolicyId("");
        apmDescribeAlarmPoliciesRequest.setState("");
        apmDescribeAlarmPoliciesRequest.setLevel("");
        apmDescribeAlarmPoliciesRequest.setMetricKind("");
        apmDescribeAlarmPoliciesRequest.setOrderBy("");
        apmDescribeAlarmPoliciesRequest.setOrder("");
        apmDescribeAlarmPoliciesRequest.setPageNo(0);
        apmDescribeAlarmPoliciesRequest.setPageSize(0);
        try {
            ApmDescribeAlarmPoliciesResponse response = client.apmDescribeAlarmPolicies(apmDescribeAlarmPoliciesRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
