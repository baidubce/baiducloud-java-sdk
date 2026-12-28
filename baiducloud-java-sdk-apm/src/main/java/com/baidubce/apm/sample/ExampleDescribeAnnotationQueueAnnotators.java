package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeAnnotationQueueAnnotatorsRequest;
import com.baidubce.apm.models.DescribeAnnotationQueueAnnotatorsResponse;

public class ExampleDescribeAnnotationQueueAnnotators {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeAnnotationQueueAnnotatorsRequest describeAnnotationQueueAnnotatorsRequest = new DescribeAnnotationQueueAnnotatorsRequest();
        describeAnnotationQueueAnnotatorsRequest.setQueueId("");
        try {
            DescribeAnnotationQueueAnnotatorsResponse response = client.describeAnnotationQueueAnnotators(describeAnnotationQueueAnnotatorsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
