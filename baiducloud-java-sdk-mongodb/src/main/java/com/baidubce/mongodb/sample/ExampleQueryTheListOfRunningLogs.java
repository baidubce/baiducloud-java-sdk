package com.baidubce.mongodb.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.mongodb.MongodbClient;
import com.baidubce.mongodb.models.QueryTheListOfRunningLogsRequest;
import com.baidubce.mongodb.models.QueryTheListOfRunningLogsResponse;

public class ExampleQueryTheListOfRunningLogs {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        MongodbClient client = new MongodbClient(bceClientConfig);
        QueryTheListOfRunningLogsRequest queryTheListOfRunningLogsRequest = new QueryTheListOfRunningLogsRequest();
        queryTheListOfRunningLogsRequest.setDbInstanceId("");
        queryTheListOfRunningLogsRequest.setMemberId("");
        queryTheListOfRunningLogsRequest.setType("");
        queryTheListOfRunningLogsRequest.setStartTime("");
        queryTheListOfRunningLogsRequest.setEndTime("");
        try {
            QueryTheListOfRunningLogsResponse response = client.queryTheListOfRunningLogs(queryTheListOfRunningLogsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
