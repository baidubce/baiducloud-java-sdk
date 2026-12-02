package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.DescribeLogStoreTemplatesRequest;
import com.baidubce.bls.models.DescribeLogStoreTemplatesResponse;

public class ExampleDescribeLogStoreTemplates {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        DescribeLogStoreTemplatesRequest describeLogStoreTemplatesRequest = new DescribeLogStoreTemplatesRequest();
        describeLogStoreTemplatesRequest.setName("");
        describeLogStoreTemplatesRequest.setOrderBy("");
        describeLogStoreTemplatesRequest.setOrder("");
        describeLogStoreTemplatesRequest.setPageNo(0);
        describeLogStoreTemplatesRequest.setPageSize(0);
        try {
            DescribeLogStoreTemplatesResponse response = client.describeLogStoreTemplates(describeLogStoreTemplatesRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
