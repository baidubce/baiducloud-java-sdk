package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.CreateFastQueryRequest;
import com.baidubce.bls.models.CreateFastQueryResponse;

public class ExampleCreateFastQuery {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        CreateFastQueryRequest createFastQueryRequest = new CreateFastQueryRequest();
        createFastQueryRequest.setFastQueryName("");
        createFastQueryRequest.setQuery("");
        createFastQueryRequest.setDescription("");
        createFastQueryRequest.setProject("");
        createFastQueryRequest.setLogStoreName("");
        createFastQueryRequest.setLogStreamName("");
        createFastQueryRequest.setLogStoreType("");
        try {
            CreateFastQueryResponse response = client.createFastQuery(createFastQueryRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
