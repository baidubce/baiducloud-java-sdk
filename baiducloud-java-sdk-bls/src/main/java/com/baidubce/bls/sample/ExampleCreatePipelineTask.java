package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.CreatePipelineTaskRequest;
import com.baidubce.bls.models.CreatePipelineTaskResponse;
import java.util.ArrayList;

public class ExampleCreatePipelineTask {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        CreatePipelineTaskRequest createPipelineTaskRequest = new CreatePipelineTaskRequest();
        createPipelineTaskRequest.setName("");
        createPipelineTaskRequest.setSrc(new ArrayList<>());
        createPipelineTaskRequest.setDsl("");
        createPipelineTaskRequest.setDest(new ArrayList<>());
        createPipelineTaskRequest.setIsPreprocessor(false);
        createPipelineTaskRequest.setPostMode(0);
        createPipelineTaskRequest.setKeepFailureLog(false);
        createPipelineTaskRequest.setFailureLogKey("");
        try {
            CreatePipelineTaskResponse response = client.createPipelineTask(createPipelineTaskRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
