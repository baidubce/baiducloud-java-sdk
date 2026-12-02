package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.UpdateFastQueryRequest;
import com.baidubce.bls.models.UpdateFastQueryResponse;

public class ExampleUpdateFastQuery {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        UpdateFastQueryRequest updateFastQueryRequest = new UpdateFastQueryRequest();
        updateFastQueryRequest.setName("");
        updateFastQueryRequest.setFastQueryName("");
        updateFastQueryRequest.setQuery("");
        updateFastQueryRequest.setDescription("");
        updateFastQueryRequest.setProject("");
        updateFastQueryRequest.setLogStoreName("");
        updateFastQueryRequest.setLogStreamName("");
        try {
            UpdateFastQueryResponse response = client.updateFastQuery(updateFastQueryRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
