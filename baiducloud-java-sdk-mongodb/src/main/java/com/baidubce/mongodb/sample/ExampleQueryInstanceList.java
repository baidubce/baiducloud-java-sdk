package com.baidubce.mongodb.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.mongodb.MongodbClient;
import com.baidubce.mongodb.models.QueryInstanceListRequest;
import com.baidubce.mongodb.models.QueryInstanceListResponse;

public class ExampleQueryInstanceList {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        MongodbClient client = new MongodbClient(bceClientConfig);
        QueryInstanceListRequest queryInstanceListRequest = new QueryInstanceListRequest();
        queryInstanceListRequest.setMarker("");
        queryInstanceListRequest.setMaxKeys(0);
        queryInstanceListRequest.setEngineVersion("");
        queryInstanceListRequest.setStorageEngine("");
        queryInstanceListRequest.setDbInstanceType("");
        queryInstanceListRequest.setIp("");
        try {
            QueryInstanceListResponse response = client.queryInstanceList(queryInstanceListRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
