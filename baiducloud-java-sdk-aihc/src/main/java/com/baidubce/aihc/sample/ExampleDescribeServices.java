package com.baidubce.aihc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.aihc.AihcClient;
import com.baidubce.aihc.models.DescribeServicesRequest;
import com.baidubce.aihc.models.DescribeServicesResponse;

public class ExampleDescribeServices {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        AihcClient client = new AihcClient(bceClientConfig);
        DescribeServicesRequest describeServicesRequest = new DescribeServicesRequest();
        describeServicesRequest.setPageNumber(0);
        describeServicesRequest.setPageSize(0);
        describeServicesRequest.setOrderBy("");
        describeServicesRequest.setOrder("");
        describeServicesRequest.setKeyword("");
        describeServicesRequest.setDescription("");
        try {
            DescribeServicesResponse response = client.describeServices(describeServicesRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
