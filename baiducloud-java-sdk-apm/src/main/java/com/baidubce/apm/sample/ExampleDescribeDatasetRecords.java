package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeDatasetRecordsRequest;
import com.baidubce.apm.models.DescribeDatasetRecordsResponse;

public class ExampleDescribeDatasetRecords {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeDatasetRecordsRequest describeDatasetRecordsRequest = new DescribeDatasetRecordsRequest();
        describeDatasetRecordsRequest.setId("");
        describeDatasetRecordsRequest.setQuery("");
        describeDatasetRecordsRequest.setLimit(0);
        describeDatasetRecordsRequest.setMarker("");
        try {
            DescribeDatasetRecordsResponse response = client.describeDatasetRecords(describeDatasetRecordsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
