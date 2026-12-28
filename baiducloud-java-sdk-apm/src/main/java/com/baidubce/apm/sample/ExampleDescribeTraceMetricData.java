package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeTraceMetricDataRequest;
import com.baidubce.apm.models.DescribeTraceMetricDataResponse;
import java.util.ArrayList;

public class ExampleDescribeTraceMetricData {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeTraceMetricDataRequest describeTraceMetricDataRequest = new DescribeTraceMetricDataRequest();
        describeTraceMetricDataRequest.setAction("");
        describeTraceMetricDataRequest.setBeginDatetime("");
        describeTraceMetricDataRequest.setEndDatetime("");
        describeTraceMetricDataRequest.setMetrics(new ArrayList<>());
        describeTraceMetricDataRequest.setMetricsName("");
        describeTraceMetricDataRequest.setFilters(new ArrayList<>());
        describeTraceMetricDataRequest.setGroupBy(new ArrayList<>());
        describeTraceMetricDataRequest.setPeriodSeconds(0);
        describeTraceMetricDataRequest.setAggregate(new ArrayList<>());
        try {
            DescribeTraceMetricDataResponse response = client.describeTraceMetricData(describeTraceMetricDataRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
