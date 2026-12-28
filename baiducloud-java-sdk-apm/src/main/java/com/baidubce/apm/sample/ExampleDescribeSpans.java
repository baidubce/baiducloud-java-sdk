package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeSpansRequest;
import com.baidubce.apm.models.DescribeSpansResponse;
import java.util.ArrayList;

public class ExampleDescribeSpans {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeSpansRequest describeSpansRequest = new DescribeSpansRequest();
        describeSpansRequest.setAction("");
        describeSpansRequest.setBeginDatetime("");
        describeSpansRequest.setEndDatetime("");
        describeSpansRequest.setFilters(new ArrayList<>());
        describeSpansRequest.setOrderBy("");
        describeSpansRequest.setOrder("");
        describeSpansRequest.setMarker("");
        try {
            DescribeSpansResponse response = client.describeSpans(describeSpansRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
