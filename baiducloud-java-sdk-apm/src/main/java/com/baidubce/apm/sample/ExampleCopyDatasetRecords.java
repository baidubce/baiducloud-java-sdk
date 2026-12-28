package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.CopyDatasetRecordsRequest;
import com.baidubce.apm.models.CopyDatasetRecordsResponse;
import java.util.ArrayList;

public class ExampleCopyDatasetRecords {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        CopyDatasetRecordsRequest copyDatasetRecordsRequest = new CopyDatasetRecordsRequest();
        copyDatasetRecordsRequest.setSourceDatasetId("");
        copyDatasetRecordsRequest.setTargetDatasetIds(new ArrayList<>());
        copyDatasetRecordsRequest.setRecordIds(new ArrayList<>());
        copyDatasetRecordsRequest.setQuery("");
        try {
            CopyDatasetRecordsResponse response = client.copyDatasetRecords(copyDatasetRecordsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
