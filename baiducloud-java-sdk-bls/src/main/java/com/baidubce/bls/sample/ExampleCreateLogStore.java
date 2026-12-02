package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.CreateLogStoreRequest;
import com.baidubce.bls.models.CreateLogStoreResponse;
import com.baidubce.bls.models.Index;
import java.util.HashMap;
import java.util.ArrayList;

public class ExampleCreateLogStore {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        Index index = new Index();
        index.setFulltext(false);
        index.setCaseSensitive(false);
        index.setIncludeChinese(false);
        index.setSeparators("");
        index.setFields(new HashMap<>());

        CreateLogStoreRequest createLogStoreRequest = new CreateLogStoreRequest();
        createLogStoreRequest.setProject("");
        createLogStoreRequest.setLogStoreName("");
        createLogStoreRequest.setRetention(0);
        createLogStoreRequest.setTags(new ArrayList<>());
        createLogStoreRequest.setIndex(index);
        createLogStoreRequest.setShardCount(0);
        createLogStoreRequest.setMaxShardCount(0);
        createLogStoreRequest.setDisableShardAutoSplit(false);
        createLogStoreRequest.setIndexEnabled(false);
        createLogStoreRequest.setHotRetention(0);
        createLogStoreRequest.setEnableHotRetention(false);
        try {
            CreateLogStoreResponse response = client.createLogStore(createLogStoreRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
