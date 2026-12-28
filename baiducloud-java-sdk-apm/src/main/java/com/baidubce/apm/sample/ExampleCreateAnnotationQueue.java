package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.CreateAnnotationQueueRequest;
import com.baidubce.apm.models.CreateAnnotationQueueResponse;
import java.util.ArrayList;

public class ExampleCreateAnnotationQueue {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        CreateAnnotationQueueRequest createAnnotationQueueRequest = new CreateAnnotationQueueRequest();
        createAnnotationQueueRequest.setName("");
        createAnnotationQueueRequest.setDescription("");
        createAnnotationQueueRequest.setScoreConfigIds(new ArrayList<>());
        createAnnotationQueueRequest.setRequiredScoreConfigIds(new ArrayList<>());
        createAnnotationQueueRequest.setReasonEnabledScoreConfigIds(new ArrayList<>());
        createAnnotationQueueRequest.setReasonRequiredScoreConfigIds(new ArrayList<>());
        try {
            CreateAnnotationQueueResponse response = client.createAnnotationQueue(createAnnotationQueueRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
