package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.ListLogStreamRequest;
import com.baidubce.bls.models.ListLogStreamResponse;

public class ExampleListLogStream {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        ListLogStreamRequest listLogStreamRequest = new ListLogStreamRequest();
        listLogStreamRequest.setProject("");
        listLogStreamRequest.setLogStoreName("");
        listLogStreamRequest.setNamePattern("");
        listLogStreamRequest.setOrder("");
        listLogStreamRequest.setOrderBy("");
        listLogStreamRequest.setPageNo(0);
        listLogStreamRequest.setPageSize(0);
        try {
            ListLogStreamResponse response = client.listLogStream(listLogStreamRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
