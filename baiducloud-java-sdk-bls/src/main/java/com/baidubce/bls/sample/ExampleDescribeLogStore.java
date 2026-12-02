package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.DescribeLogStoreRequest;
import com.baidubce.bls.models.DescribeLogStoreResponse;

public class ExampleDescribeLogStore {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        DescribeLogStoreRequest describeLogStoreRequest = new DescribeLogStoreRequest();
        describeLogStoreRequest.setLogStoreName("");
        describeLogStoreRequest.setProject("");
        try {
            DescribeLogStoreResponse response = client.describeLogStore(describeLogStoreRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
