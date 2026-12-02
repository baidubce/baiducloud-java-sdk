package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.DescribeLogReduceSampleRequest;
import com.baidubce.bls.models.DescribeLogReduceSampleResponse;

public class ExampleDescribeLogReduceSample {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        DescribeLogReduceSampleRequest describeLogReduceSampleRequest = new DescribeLogReduceSampleRequest();
        describeLogReduceSampleRequest.setId("");
        describeLogReduceSampleRequest.setPattern("");
        describeLogReduceSampleRequest.setPatternRegexp("");
        describeLogReduceSampleRequest.setStartDateTime("");
        describeLogReduceSampleRequest.setEndDateTime("");
        describeLogReduceSampleRequest.setLimit(0);
        try {
            DescribeLogReduceSampleResponse response = client.describeLogReduceSample(describeLogReduceSampleRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
