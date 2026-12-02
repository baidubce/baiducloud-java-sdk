package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.DeleteLogStoreViewRequest;
import com.baidubce.bls.models.DeleteLogStoreViewResponse;

public class ExampleDeleteLogStoreView {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        DeleteLogStoreViewRequest deleteLogStoreViewRequest = new DeleteLogStoreViewRequest();
        deleteLogStoreViewRequest.setName("");
        deleteLogStoreViewRequest.setProject("");
        try {
            DeleteLogStoreViewResponse response = client.deleteLogStoreView(deleteLogStoreViewRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
