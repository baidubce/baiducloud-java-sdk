package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.PreviewDatasetRecordsRequest;
import com.baidubce.apm.models.PreviewDatasetRecordsResponse;
import com.baidubce.apm.models.Mapping;
import java.util.ArrayList;

public class ExamplePreviewDatasetRecords {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        Mapping columnMapping = new Mapping();
        columnMapping.setInput(new ArrayList<>());
        columnMapping.setExpectedOutput(new ArrayList<>());
        columnMapping.setMetadata(new ArrayList<>());

        PreviewDatasetRecordsRequest previewDatasetRecordsRequest = new PreviewDatasetRecordsRequest();
        previewDatasetRecordsRequest.setServiceNames(new ArrayList<>());
        previewDatasetRecordsRequest.setQuery("");
        previewDatasetRecordsRequest.setGranule("");
        previewDatasetRecordsRequest.setBeginTimestamp("");
        previewDatasetRecordsRequest.setEndTimestamp("");
        previewDatasetRecordsRequest.setColumnMapping(columnMapping);
        previewDatasetRecordsRequest.setLimit(0);
        previewDatasetRecordsRequest.setTraceId("");
        previewDatasetRecordsRequest.setTraceStartTimestamp("");
        try {
            PreviewDatasetRecordsResponse response = client.previewDatasetRecords(previewDatasetRecordsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
