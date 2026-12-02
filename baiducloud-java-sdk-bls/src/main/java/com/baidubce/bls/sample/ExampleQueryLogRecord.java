package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.QueryLogRecordRequest;
import com.baidubce.bls.models.QueryLogRecordResponse;

public class ExampleQueryLogRecord {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        QueryLogRecordRequest queryLogRecordRequest = new QueryLogRecordRequest();
        queryLogRecordRequest.setLogStoreName("");
        queryLogRecordRequest.setQuery("");
        queryLogRecordRequest.setStartDateTime("");
        queryLogRecordRequest.setEndDateTime("");
        queryLogRecordRequest.setProject("");
        queryLogRecordRequest.setLogStreamName("");
        queryLogRecordRequest.setLogStoreType("");
        queryLogRecordRequest.setMarker("");
        queryLogRecordRequest.setLimit(0);
        queryLogRecordRequest.setSort("");
        queryLogRecordRequest.setPageNo(0);
        queryLogRecordRequest.setPageSize(0);
        try {
            QueryLogRecordResponse response = client.queryLogRecord(queryLogRecordRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
