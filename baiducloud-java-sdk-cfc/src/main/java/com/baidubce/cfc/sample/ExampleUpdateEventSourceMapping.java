package com.baidubce.cfc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cfc.CfcClient;
import com.baidubce.cfc.models.UpdateEventSourceMappingRequest;
import com.baidubce.cfc.models.UpdateEventSourceMappingResponse;

public class ExampleUpdateEventSourceMapping {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CfcClient client = new CfcClient(bceClientConfig);
        UpdateEventSourceMappingRequest updateEventSourceMappingRequest = new UpdateEventSourceMappingRequest();
        updateEventSourceMappingRequest.setUUID("");
        updateEventSourceMappingRequest.setBatchSize(0);
        updateEventSourceMappingRequest.setEnabled(false);
        updateEventSourceMappingRequest.setFunctionName("");
        updateEventSourceMappingRequest.setEventSourceBrn("");
        updateEventSourceMappingRequest.setType("");
        updateEventSourceMappingRequest.setMetaHostEndpoint("");
        updateEventSourceMappingRequest.setMetaHostPort(0);
        updateEventSourceMappingRequest.setClusterName("");
        updateEventSourceMappingRequest.setPipeName("");
        updateEventSourceMappingRequest.setPipeletNum(0);
        updateEventSourceMappingRequest.setStartPoint(0L);
        updateEventSourceMappingRequest.setAcLName("");
        updateEventSourceMappingRequest.setAcLPassword("");
        try {
            UpdateEventSourceMappingResponse response = client.updateEventSourceMapping(updateEventSourceMappingRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
