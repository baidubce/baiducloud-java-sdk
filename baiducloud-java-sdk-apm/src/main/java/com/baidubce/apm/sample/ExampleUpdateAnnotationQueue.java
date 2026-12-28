package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.UpdateAnnotationQueueRequest;
import com.baidubce.apm.models.UpdateAnnotationQueueResponse;
import java.util.ArrayList;

public class ExampleUpdateAnnotationQueue {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        UpdateAnnotationQueueRequest updateAnnotationQueueRequest = new UpdateAnnotationQueueRequest();
        updateAnnotationQueueRequest.setQueueId("");
        updateAnnotationQueueRequest.setName("");
        updateAnnotationQueueRequest.setDescription("");
        updateAnnotationQueueRequest.setScoreConfigIds(new ArrayList<>());
        updateAnnotationQueueRequest.setRequiredScoreConfigIds(new ArrayList<>());
        updateAnnotationQueueRequest.setReasonEnabledScoreConfigIds(new ArrayList<>());
        updateAnnotationQueueRequest.setReasonRequiredScoreConfigIds(new ArrayList<>());
        try {
            UpdateAnnotationQueueResponse response = client.updateAnnotationQueue(updateAnnotationQueueRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
