package com.baidubce.mongodb.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.mongodb.MongodbClient;
import com.baidubce.mongodb.models.QueryTheWhitelistGroupingListRequest;
import com.baidubce.mongodb.models.QueryTheWhitelistGroupingListResponse;

public class ExampleQueryTheWhitelistGroupingList {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        MongodbClient client = new MongodbClient(bceClientConfig);
        QueryTheWhitelistGroupingListRequest queryTheWhitelistGroupingListRequest = new QueryTheWhitelistGroupingListRequest();
        queryTheWhitelistGroupingListRequest.setInstanceId("");
        try {
            QueryTheWhitelistGroupingListResponse response = client.queryTheWhitelistGroupingList(queryTheWhitelistGroupingListRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
