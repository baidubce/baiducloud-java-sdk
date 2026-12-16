package com.baidubce.mongodb.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.mongodb.MongodbClient;
import com.baidubce.mongodb.models.QueryAuditLogRecordsRequest;
import com.baidubce.mongodb.models.QueryAuditLogRecordsResponse;

public class ExampleQueryAuditLogRecords {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        MongodbClient client = new MongodbClient(bceClientConfig);
        QueryAuditLogRecordsRequest queryAuditLogRecordsRequest = new QueryAuditLogRecordsRequest();
        queryAuditLogRecordsRequest.setInstanceId("");
        queryAuditLogRecordsRequest.setStartTime("");
        queryAuditLogRecordsRequest.setEndTime("");
        queryAuditLogRecordsRequest.setLimit("");
        queryAuditLogRecordsRequest.setOpType("");
        queryAuditLogRecordsRequest.setDatabase("");
        queryAuditLogRecordsRequest.setCollection("");
        queryAuditLogRecordsRequest.setUser("");
        queryAuditLogRecordsRequest.setRemoteIp("");
        try {
            QueryAuditLogRecordsResponse response = client.queryAuditLogRecords(queryAuditLogRecordsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
