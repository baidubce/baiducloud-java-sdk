package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeServicesMetricsRequest;
import com.baidubce.apm.models.DescribeServicesMetricsResponse;
import java.util.ArrayList;

public class ExampleDescribeServicesMetrics {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeServicesMetricsRequest describeServicesMetricsRequest = new DescribeServicesMetricsRequest();
        describeServicesMetricsRequest.setBeginDatetime("");
        describeServicesMetricsRequest.setEndDatetime("");
        describeServicesMetricsRequest.setServices(new ArrayList<>());
        describeServicesMetricsRequest.setMetrics(new ArrayList<>());
        describeServicesMetricsRequest.setMetricFilters(new ArrayList<>());
        try {
            DescribeServicesMetricsResponse response = client.describeServicesMetrics(describeServicesMetricsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
