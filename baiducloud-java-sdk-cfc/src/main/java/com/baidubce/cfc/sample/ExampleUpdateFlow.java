package com.baidubce.cfc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cfc.CfcClient;
import com.baidubce.cfc.models.UpdateFlowRequest;
import com.baidubce.cfc.models.UpdateFlowResponse;

public class ExampleUpdateFlow {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CfcClient client = new CfcClient(bceClientConfig);
        UpdateFlowRequest updateFlowRequest = new UpdateFlowRequest();
        updateFlowRequest.setName("");
        updateFlowRequest.setType("");
        updateFlowRequest.setDefinition("");
        updateFlowRequest.setDescription("");
        try {
            UpdateFlowResponse response = client.updateFlow(updateFlowRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
