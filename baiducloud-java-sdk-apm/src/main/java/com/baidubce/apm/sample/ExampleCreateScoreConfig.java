package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.CreateScoreConfigRequest;
import com.baidubce.apm.models.CreateScoreConfigResponse;
import java.util.ArrayList;

public class ExampleCreateScoreConfig {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        CreateScoreConfigRequest createScoreConfigRequest = new CreateScoreConfigRequest();
        createScoreConfigRequest.setName("");
        createScoreConfigRequest.setDataType("");
        createScoreConfigRequest.setEnumValues(new ArrayList<>());
        createScoreConfigRequest.setMultiSelect(false);
        createScoreConfigRequest.setMin(0.0);
        createScoreConfigRequest.setMax(0.0);
        createScoreConfigRequest.setDescription("");
        createScoreConfigRequest.setRule("");
        try {
            CreateScoreConfigResponse response = client.createScoreConfig(createScoreConfigRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
