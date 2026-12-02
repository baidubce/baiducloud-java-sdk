package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.CreateIndexRequest;
import com.baidubce.bls.models.CreateIndexResponse;
import java.util.HashMap;

public class ExampleCreateIndex {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        CreateIndexRequest createIndexRequest = new CreateIndexRequest();
        createIndexRequest.setLogStoreName("");
        createIndexRequest.setProject("");
        createIndexRequest.setFulltext(false);
        createIndexRequest.setCaseSensitive(false);
        createIndexRequest.setIncludeChinese(false);
        createIndexRequest.setSeparators("");
        createIndexRequest.setFields(new HashMap<>());
        try {
            CreateIndexResponse response = client.createIndex(createIndexRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
