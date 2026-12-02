package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.UpdatePipelineTaskRequest;
import com.baidubce.bls.models.UpdatePipelineTaskResponse;
import java.util.ArrayList;

public class ExampleUpdatePipelineTask {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        UpdatePipelineTaskRequest updatePipelineTaskRequest = new UpdatePipelineTaskRequest();
        updatePipelineTaskRequest.setPipelineId("");
        updatePipelineTaskRequest.setName("");
        updatePipelineTaskRequest.setSrc(new ArrayList<>());
        updatePipelineTaskRequest.setDsl("");
        updatePipelineTaskRequest.setDest(new ArrayList<>());
        updatePipelineTaskRequest.setPostMode(0);
        updatePipelineTaskRequest.setKeepFailureLog(false);
        updatePipelineTaskRequest.setFailureLogKey("");
        try {
            UpdatePipelineTaskResponse response = client.updatePipelineTask(updatePipelineTaskRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
