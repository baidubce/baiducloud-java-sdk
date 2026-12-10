package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.ListTaskRequest;
import com.baidubce.bls.models.ListTaskResponse;

public class ExampleListTask {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        ListTaskRequest listTaskRequest = new ListTaskRequest();
        listTaskRequest.setTaskIDPattern("");
        listTaskRequest.setTaskNamePattern("");
        listTaskRequest.setLogStoreNamePattern("");
        listTaskRequest.setLogStoreName("");
        listTaskRequest.setProject("");
        listTaskRequest.setTaskStatus("");
        listTaskRequest.setOnlyTaskStatus(false);
        listTaskRequest.setOrderBy("");
        listTaskRequest.setOrderDir("");
        listTaskRequest.setOffset(0);
        listTaskRequest.setSize(0);
        listTaskRequest.setTagKey("");
        listTaskRequest.setTagValue("");
        try {
            ListTaskResponse response = client.listTask(listTaskRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
