package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeTraceRequest;
import com.baidubce.apm.models.DescribeTraceResponse;
import java.util.ArrayList;

public class ExampleDescribeTrace {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeTraceRequest describeTraceRequest = new DescribeTraceRequest();
        describeTraceRequest.setAction("");
        describeTraceRequest.setSpanDatetime("");
        describeTraceRequest.setBeginDatetime("");
        describeTraceRequest.setEndDatetime("");
        describeTraceRequest.setTraceId("");
        describeTraceRequest.setFilters(new ArrayList<>());
        describeTraceRequest.setReturnHeight(false);
        try {
            DescribeTraceResponse response = client.describeTrace(describeTraceRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
