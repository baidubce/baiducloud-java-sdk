package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.ListDownloadTaskRequest;
import com.baidubce.bls.models.ListDownloadTaskResponse;

public class ExampleListDownloadTask {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        ListDownloadTaskRequest listDownloadTaskRequest = new ListDownloadTaskRequest();
        listDownloadTaskRequest.setProject("");
        listDownloadTaskRequest.setLogStoreName("");
        listDownloadTaskRequest.setOrderBy("");
        listDownloadTaskRequest.setOrder("");
        listDownloadTaskRequest.setPageNo(0);
        listDownloadTaskRequest.setPageSize(0);
        try {
            ListDownloadTaskResponse response = client.listDownloadTask(listDownloadTaskRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
