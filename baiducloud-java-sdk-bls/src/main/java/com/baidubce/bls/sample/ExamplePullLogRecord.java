package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.PullLogRecordRequest;
import com.baidubce.bls.models.PullLogRecordResponse;

public class ExamplePullLogRecord {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        PullLogRecordRequest pullLogRecordRequest = new PullLogRecordRequest();
        pullLogRecordRequest.setLogStoreName("");
        pullLogRecordRequest.setLogStreamName("");
        pullLogRecordRequest.setStartDateTime("");
        pullLogRecordRequest.setEndDateTime("");
        pullLogRecordRequest.setProject("");
        pullLogRecordRequest.setLogStoreType("");
        pullLogRecordRequest.setLimit(0);
        pullLogRecordRequest.setMarker("");
        try {
            PullLogRecordResponse response = client.pullLogRecord(pullLogRecordRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
