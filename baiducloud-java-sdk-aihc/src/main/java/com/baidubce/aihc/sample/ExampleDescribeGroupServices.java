package com.baidubce.aihc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.aihc.AihcClient;
import com.baidubce.aihc.models.DescribeGroupServicesRequest;
import com.baidubce.aihc.models.DescribeGroupServicesResponse;

public class ExampleDescribeGroupServices {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        AihcClient client = new AihcClient(bceClientConfig);
        DescribeGroupServicesRequest describeGroupServicesRequest = new DescribeGroupServicesRequest();
        describeGroupServicesRequest.setDescription("");
        describeGroupServicesRequest.setPageNumber(0);
        describeGroupServicesRequest.setPageSize(0);
        describeGroupServicesRequest.setKeyword("");
        describeGroupServicesRequest.setOrderBy("");
        describeGroupServicesRequest.setOrder("");
        try {
            DescribeGroupServicesResponse response = client.describeGroupServices(describeGroupServicesRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
