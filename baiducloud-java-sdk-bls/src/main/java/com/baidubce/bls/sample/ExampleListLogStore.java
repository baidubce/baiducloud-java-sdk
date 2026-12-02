package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.ListLogStoreRequest;
import com.baidubce.bls.models.ListLogStoreResponse;

public class ExampleListLogStore {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        ListLogStoreRequest listLogStoreRequest = new ListLogStoreRequest();
        listLogStoreRequest.setProject("");
        listLogStoreRequest.setNamePattern("");
        listLogStoreRequest.setOrder("");
        listLogStoreRequest.setOrderBy("");
        listLogStoreRequest.setPageNo(0);
        listLogStoreRequest.setPageSize(0);
        try {
            ListLogStoreResponse response = client.listLogStore(listLogStoreRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
