package com.baidubce.aihc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.aihc.AihcClient;
import com.baidubce.aihc.models.DescribeServiceChangelogsRequest;
import com.baidubce.aihc.models.DescribeServiceChangelogsResponse;

public class ExampleDescribeServiceChangelogs {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        AihcClient client = new AihcClient(bceClientConfig);
        DescribeServiceChangelogsRequest describeServiceChangelogsRequest = new DescribeServiceChangelogsRequest();
        describeServiceChangelogsRequest.setServiceId("");
        describeServiceChangelogsRequest.setChangeType(0);
        describeServiceChangelogsRequest.setOrder("");
        describeServiceChangelogsRequest.setOrderBy("");
        describeServiceChangelogsRequest.setPageNumber(0);
        describeServiceChangelogsRequest.setPageSize(0);
        try {
            DescribeServiceChangelogsResponse response = client.describeServiceChangelogs(describeServiceChangelogsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
