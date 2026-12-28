package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeAnnotationQueueItemsRequest;
import com.baidubce.apm.models.DescribeAnnotationQueueItemsResponse;
import java.util.ArrayList;

public class ExampleDescribeAnnotationQueueItems {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeAnnotationQueueItemsRequest describeAnnotationQueueItemsRequest = new DescribeAnnotationQueueItemsRequest();
        describeAnnotationQueueItemsRequest.setQueueId("");
        describeAnnotationQueueItemsRequest.setStatus("");
        describeAnnotationQueueItemsRequest.setTraceIds(new ArrayList<>());
        describeAnnotationQueueItemsRequest.setAnnotator("");
        describeAnnotationQueueItemsRequest.setInputOutputKeyword("");
        describeAnnotationQueueItemsRequest.setMinNormalizedScoreAvg(0.0);
        describeAnnotationQueueItemsRequest.setMaxNormalizedScoreAvg(0.0);
        describeAnnotationQueueItemsRequest.setScoreFilters(new ArrayList<>());
        describeAnnotationQueueItemsRequest.setOrderBy("");
        describeAnnotationQueueItemsRequest.setOrder("");
        describeAnnotationQueueItemsRequest.setPageNo(0);
        describeAnnotationQueueItemsRequest.setPageSize(0);
        try {
            DescribeAnnotationQueueItemsResponse response = client.describeAnnotationQueueItems(describeAnnotationQueueItemsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
