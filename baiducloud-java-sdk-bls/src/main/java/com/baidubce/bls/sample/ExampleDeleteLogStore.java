package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.DeleteLogStoreRequest;
import com.baidubce.bls.models.DeleteLogStoreResponse;

public class ExampleDeleteLogStore {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        DeleteLogStoreRequest deleteLogStoreRequest = new DeleteLogStoreRequest();
        deleteLogStoreRequest.setLogStoreName("");
        deleteLogStoreRequest.setProject("");
        try {
            DeleteLogStoreResponse response = client.deleteLogStore(deleteLogStoreRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
