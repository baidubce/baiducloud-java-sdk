package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.UpdateLogStoreRequest;
import com.baidubce.bls.models.UpdateLogStoreResponse;
import java.util.ArrayList;

public class ExampleUpdateLogStore {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        UpdateLogStoreRequest updateLogStoreRequest = new UpdateLogStoreRequest();
        updateLogStoreRequest.setLogStoreName("");
        updateLogStoreRequest.setProject("");
        updateLogStoreRequest.setRetention(0);
        updateLogStoreRequest.setTags(new ArrayList<>());
        updateLogStoreRequest.setShardCount(0);
        updateLogStoreRequest.setMaxShardCount(0);
        updateLogStoreRequest.setDisableShardAutoSplit(false);
        updateLogStoreRequest.setIndexEnabled(false);
        updateLogStoreRequest.setHotRetention(0);
        try {
            UpdateLogStoreResponse response = client.updateLogStore(updateLogStoreRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
