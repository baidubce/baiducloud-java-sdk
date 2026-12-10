package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.ListTaskHostRequest;
import com.baidubce.bls.models.ListTaskHostResponse;

public class ExampleListTaskHost {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        ListTaskHostRequest listTaskHostRequest = new ListTaskHostRequest();
        listTaskHostRequest.setTaskID("");
        listTaskHostRequest.setInstanceIDPattern("");
        listTaskHostRequest.setInstanceNamePattern("");
        listTaskHostRequest.setInstanceIPPattern("");
        listTaskHostRequest.setStatusPattern("");
        listTaskHostRequest.setGroupID("");
        listTaskHostRequest.setOffset(0);
        listTaskHostRequest.setSize(0);
        listTaskHostRequest.setLocale("");
        try {
            ListTaskHostResponse response = client.listTaskHost(listTaskHostRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
