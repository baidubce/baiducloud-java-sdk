package com.baidubce.mongodb.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.mongodb.MongodbClient;
import com.baidubce.mongodb.models.QueryErrorLogsRequest;
import com.baidubce.mongodb.models.QueryErrorLogsResponse;

public class ExampleQueryErrorLogs {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        MongodbClient client = new MongodbClient(bceClientConfig);
        QueryErrorLogsRequest queryErrorLogsRequest = new QueryErrorLogsRequest();
        queryErrorLogsRequest.setInstanceId("");
        queryErrorLogsRequest.setQueryErrorLogRecords("");
        queryErrorLogsRequest.setMemberId("");
        queryErrorLogsRequest.setStartTime("");
        queryErrorLogsRequest.setEndTime("");
        queryErrorLogsRequest.setLimit(0);
        queryErrorLogsRequest.setMarker("");
        try {
            QueryErrorLogsResponse response = client.queryErrorLogs(queryErrorLogsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
