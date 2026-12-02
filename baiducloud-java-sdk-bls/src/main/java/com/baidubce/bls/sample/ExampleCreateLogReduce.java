package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.CreateLogReduceRequest;
import com.baidubce.bls.models.CreateLogReduceResponse;
import java.util.ArrayList;

public class ExampleCreateLogReduce {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        CreateLogReduceRequest createLogReduceRequest = new CreateLogReduceRequest();
        createLogReduceRequest.setProject("");
        createLogReduceRequest.setLogstoreName("");
        createLogReduceRequest.setLogStreamName("");
        createLogReduceRequest.setQuery("");
        createLogReduceRequest.setSourceFields(new ArrayList<>());
        createLogReduceRequest.setAggFields(new ArrayList<>());
        createLogReduceRequest.setFrom("");
        createLogReduceRequest.setTo("");
        createLogReduceRequest.setParams(null);
        try {
            CreateLogReduceResponse response = client.createLogReduce(createLogReduceRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
