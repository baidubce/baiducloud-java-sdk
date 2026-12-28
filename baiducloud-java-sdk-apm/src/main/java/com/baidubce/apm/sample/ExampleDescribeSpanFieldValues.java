package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeSpanFieldValuesRequest;
import com.baidubce.apm.models.DescribeSpanFieldValuesResponse;
import java.util.ArrayList;

public class ExampleDescribeSpanFieldValues {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeSpanFieldValuesRequest describeSpanFieldValuesRequest = new DescribeSpanFieldValuesRequest();
        describeSpanFieldValuesRequest.setAction("");
        describeSpanFieldValuesRequest.setBeginDatetime("");
        describeSpanFieldValuesRequest.setEndDatetime("");
        describeSpanFieldValuesRequest.setKey("");
        describeSpanFieldValuesRequest.setFilters(new ArrayList<>());
        try {
            DescribeSpanFieldValuesResponse response = client.describeSpanFieldValues(describeSpanFieldValuesRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
