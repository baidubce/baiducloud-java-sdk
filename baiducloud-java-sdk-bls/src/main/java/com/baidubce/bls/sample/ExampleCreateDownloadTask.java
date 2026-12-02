package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.CreateDownloadTaskRequest;
import com.baidubce.bls.models.CreateDownloadTaskResponse;

public class ExampleCreateDownloadTask {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        CreateDownloadTaskRequest createDownloadTaskRequest = new CreateDownloadTaskRequest();
        createDownloadTaskRequest.setName("");
        createDownloadTaskRequest.setProject("");
        createDownloadTaskRequest.setLogStoreName("");
        createDownloadTaskRequest.setLogStreamName("");
        createDownloadTaskRequest.setQuery("");
        createDownloadTaskRequest.setQueryStartTime("");
        createDownloadTaskRequest.setQueryEndTime("");
        createDownloadTaskRequest.setFormat("");
        createDownloadTaskRequest.setLimit(0);
        createDownloadTaskRequest.setOrder("");
        createDownloadTaskRequest.setFileDir("");
        try {
            CreateDownloadTaskResponse response = client.createDownloadTask(createDownloadTaskRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
