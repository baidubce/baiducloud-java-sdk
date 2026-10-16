package com.baidubce.cfc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cfc.CfcClient;
import com.baidubce.cfc.models.CreateTriggerRequest;
import com.baidubce.cfc.models.CreateTriggerResponse;
import com.baidubce.cfc.models.RelationConfiguration;

public class ExampleCreateTrigger {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CfcClient client = new CfcClient(bceClientConfig);
        CreateTriggerRequest createTriggerRequest = new CreateTriggerRequest();
        createTriggerRequest.setTarget("");
        createTriggerRequest.setSource("");
        createTriggerRequest.setData(new RelationConfiguration());
        try {
            CreateTriggerResponse response = client.createTrigger(createTriggerRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
