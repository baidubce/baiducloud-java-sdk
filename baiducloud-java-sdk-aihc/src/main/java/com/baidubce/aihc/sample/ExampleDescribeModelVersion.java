package com.baidubce.aihc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.aihc.AihcClient;
import com.baidubce.aihc.models.DescribeModelVersionRequest;
import com.baidubce.aihc.models.DescribeModelVersionResponse;

public class ExampleDescribeModelVersion {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        AihcClient client = new AihcClient(bceClientConfig);
        DescribeModelVersionRequest describeModelVersionRequest = new DescribeModelVersionRequest();
        describeModelVersionRequest.setModelId("");
        describeModelVersionRequest.setVersionId("");
        try {
            DescribeModelVersionResponse response = client.describeModelVersion(describeModelVersionRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
