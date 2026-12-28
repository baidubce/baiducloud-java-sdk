package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeMetricDataRequest;
import com.baidubce.apm.models.DescribeMetricDataResponse;
import java.util.ArrayList;

public class ExampleDescribeMetricData {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeMetricDataRequest describeMetricDataRequest = new DescribeMetricDataRequest();
        describeMetricDataRequest.setAction("");
        describeMetricDataRequest.setMetrics(new ArrayList<>());
        describeMetricDataRequest.setMetricsName("");
        describeMetricDataRequest.setMetricsCompareTo(new ArrayList<>());
        describeMetricDataRequest.setMetricsFilters(new ArrayList<>());
        describeMetricDataRequest.setBeginDatetime("");
        describeMetricDataRequest.setEndDatetime("");
        describeMetricDataRequest.setFilters(new ArrayList<>());
        describeMetricDataRequest.setGroupBy(new ArrayList<>());
        describeMetricDataRequest.setOrderBy("");
        describeMetricDataRequest.setOrder("");
        describeMetricDataRequest.setLimit(0);
        describeMetricDataRequest.setPeriodSeconds(0);
        describeMetricDataRequest.setReserveEmptyDimensions(false);
        try {
            DescribeMetricDataResponse response = client.describeMetricData(describeMetricDataRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
