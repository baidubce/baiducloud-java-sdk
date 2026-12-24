package com.baidubce.aihc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.aihc.AihcClient;
import com.baidubce.aihc.models.DescribeDatasetsRequest;
import com.baidubce.aihc.models.DescribeDatasetsResponse;

public class ExampleDescribeDatasets {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        AihcClient client = new AihcClient(bceClientConfig);
        DescribeDatasetsRequest describeDatasetsRequest = new DescribeDatasetsRequest();
        describeDatasetsRequest.setKeyword("");
        describeDatasetsRequest.setStorageType("");
        describeDatasetsRequest.setStorageInstances("");
        describeDatasetsRequest.setImportFormat("");
        describeDatasetsRequest.setPageNumber(0);
        describeDatasetsRequest.setPageSize(0);
        try {
            DescribeDatasetsResponse response = client.describeDatasets(describeDatasetsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
