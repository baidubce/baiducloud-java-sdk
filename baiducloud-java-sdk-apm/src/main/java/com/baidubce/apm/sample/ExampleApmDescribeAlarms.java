package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.ApmDescribeAlarmsRequest;
import com.baidubce.apm.models.ApmDescribeAlarmsResponse;

public class ExampleApmDescribeAlarms {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        ApmDescribeAlarmsRequest apmDescribeAlarmsRequest = new ApmDescribeAlarmsRequest();
        apmDescribeAlarmsRequest.setBeginDatetime("");
        apmDescribeAlarmsRequest.setEndDatetime("");
        apmDescribeAlarmsRequest.setPolicyName("");
        apmDescribeAlarmsRequest.setLevel("");
        apmDescribeAlarmsRequest.setMetricKind("");
        apmDescribeAlarmsRequest.setState("");
        apmDescribeAlarmsRequest.setOrderBy("");
        apmDescribeAlarmsRequest.setOrder("");
        apmDescribeAlarmsRequest.setPageNo(0);
        apmDescribeAlarmsRequest.setPageSize(0);
        try {
            ApmDescribeAlarmsResponse response = client.apmDescribeAlarms(apmDescribeAlarmsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
