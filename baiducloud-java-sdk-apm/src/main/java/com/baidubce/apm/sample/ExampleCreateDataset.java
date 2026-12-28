package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.CreateDatasetRequest;
import com.baidubce.apm.models.CreatePipelineReq;
import com.baidubce.apm.models.CreateDatasetResponse;
import com.baidubce.apm.models.Mapping;
import java.util.ArrayList;

public class ExampleCreateDataset {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        CreatePipelineReq pipeline = new CreatePipelineReq();
        pipeline.setName("");
        pipeline.setGranule("");
        pipeline.setServiceNames(new ArrayList<>());
        pipeline.setQuery("");
        pipeline.setMode("");
        pipeline.setBeginTimestamp("");
        pipeline.setEndTimestamp("");
        Mapping columnMapping = new Mapping();
        columnMapping.setInput(new ArrayList<>());
        columnMapping.setExpectedOutput(new ArrayList<>());
        columnMapping.setMetadata(new ArrayList<>());

        pipeline.setColumnMapping(columnMapping);

        CreateDatasetRequest createDatasetRequest = new CreateDatasetRequest();
        createDatasetRequest.setName("");
        createDatasetRequest.setDescription("");
        createDatasetRequest.setPipeline(pipeline);
        try {
            CreateDatasetResponse response = client.createDataset(createDatasetRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
