package com.baidubce.mongodb.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.mongodb.MongodbClient;
import com.baidubce.mongodb.models.ViewUserDatabaseListRequest;
import com.baidubce.mongodb.models.ViewUserDatabaseListResponse;

public class ExampleViewUserDatabaseList {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        MongodbClient client = new MongodbClient(bceClientConfig);
        ViewUserDatabaseListRequest viewUserDatabaseListRequest = new ViewUserDatabaseListRequest();
        viewUserDatabaseListRequest.setInstanceId("");
        viewUserDatabaseListRequest.setMarker("");
        viewUserDatabaseListRequest.setMaxKeys(0);
        try {
            ViewUserDatabaseListResponse response = client.viewUserDatabaseList(viewUserDatabaseListRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
