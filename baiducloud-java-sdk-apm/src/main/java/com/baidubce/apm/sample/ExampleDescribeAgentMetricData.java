package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeAgentMetricDataRequest;
import com.baidubce.apm.models.DescribeAgentMetricDataResponse;
import java.util.ArrayList;

public class ExampleDescribeAgentMetricData {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeAgentMetricDataRequest describeAgentMetricDataRequest = new DescribeAgentMetricDataRequest();
        describeAgentMetricDataRequest.setBeginDatetime("");
        describeAgentMetricDataRequest.setEndDatetime("");
        describeAgentMetricDataRequest.setMetrics(new ArrayList<>());
        describeAgentMetricDataRequest.setFilters(new ArrayList<>());
        describeAgentMetricDataRequest.setGroupBy(new ArrayList<>());
        describeAgentMetricDataRequest.setPeriodSeconds(0);
        describeAgentMetricDataRequest.setOrderBy("");
        describeAgentMetricDataRequest.setOrder("");
        describeAgentMetricDataRequest.setLimit(0);
        try {
            DescribeAgentMetricDataResponse response = client.describeAgentMetricData(describeAgentMetricDataRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
