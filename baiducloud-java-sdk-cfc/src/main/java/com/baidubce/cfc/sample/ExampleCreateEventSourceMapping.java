package com.baidubce.cfc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cfc.CfcClient;
import com.baidubce.cfc.models.CreateEventSourceMappingRequest;
import com.baidubce.cfc.models.CreateEventSourceMappingResponse;

public class ExampleCreateEventSourceMapping {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CfcClient client = new CfcClient(bceClientConfig);
        CreateEventSourceMappingRequest createEventSourceMappingRequest = new CreateEventSourceMappingRequest();
        createEventSourceMappingRequest.setFunctionName("");
        createEventSourceMappingRequest.setEventSourceBrn("");
        createEventSourceMappingRequest.setStartingPosition("");
        createEventSourceMappingRequest.setBatchSize(0);
        createEventSourceMappingRequest.setEnabled(false);
        createEventSourceMappingRequest.setType("");
        createEventSourceMappingRequest.setStartingPositionTimestamp("");
        createEventSourceMappingRequest.setClusterID("");
        createEventSourceMappingRequest.setConsumerGroupId("");
        createEventSourceMappingRequest.setUserName("");
        createEventSourceMappingRequest.setPassword("");
        createEventSourceMappingRequest.setMetaHostEndpoint("");
        createEventSourceMappingRequest.setMetaHostPort(0);
        createEventSourceMappingRequest.setClusterName("");
        createEventSourceMappingRequest.setPipeName("");
        createEventSourceMappingRequest.setPipeletNum(0);
        createEventSourceMappingRequest.setStartPoint(0L);
        createEventSourceMappingRequest.setAcLName("");
        createEventSourceMappingRequest.setAcLPassword("");
        try {
            CreateEventSourceMappingResponse response = client.createEventSourceMapping(createEventSourceMappingRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
