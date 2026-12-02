package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.ListPipelineTaskRequest;
import com.baidubce.bls.models.ListPipelineTaskResponse;

public class ExampleListPipelineTask {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        ListPipelineTaskRequest listPipelineTaskRequest = new ListPipelineTaskRequest();
        listPipelineTaskRequest.setProject("");
        listPipelineTaskRequest.setPipelineNamePattern("");
        listPipelineTaskRequest.setPipelineIdPattern("");
        listPipelineTaskRequest.setLogStoreNamePattern("");
        listPipelineTaskRequest.setState("");
        listPipelineTaskRequest.setOrder("");
        listPipelineTaskRequest.setOrderBy("");
        listPipelineTaskRequest.setPageNo(0);
        listPipelineTaskRequest.setPageSize(0);
        try {
            ListPipelineTaskResponse response = client.listPipelineTask(listPipelineTaskRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
