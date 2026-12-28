package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeAnnotationQueuesRequest;
import com.baidubce.apm.models.DescribeAnnotationQueuesResponse;
import java.util.ArrayList;

public class ExampleDescribeAnnotationQueues {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeAnnotationQueuesRequest describeAnnotationQueuesRequest = new DescribeAnnotationQueuesRequest();
        describeAnnotationQueuesRequest.setQueueId("");
        describeAnnotationQueuesRequest.setName("");
        describeAnnotationQueuesRequest.setScoreConfigIds(new ArrayList<>());
        describeAnnotationQueuesRequest.setOrderBy("");
        describeAnnotationQueuesRequest.setOrder("");
        describeAnnotationQueuesRequest.setPageNo(0);
        describeAnnotationQueuesRequest.setPageSize(0);
        try {
            DescribeAnnotationQueuesResponse response = client.describeAnnotationQueues(describeAnnotationQueuesRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
