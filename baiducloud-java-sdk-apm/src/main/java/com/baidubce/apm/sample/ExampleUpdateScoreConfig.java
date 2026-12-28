package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.UpdateScoreConfigRequest;
import com.baidubce.apm.models.UpdateScoreConfigResponse;
import java.util.ArrayList;

public class ExampleUpdateScoreConfig {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        UpdateScoreConfigRequest updateScoreConfigRequest = new UpdateScoreConfigRequest();
        updateScoreConfigRequest.setScoreConfigId("");
        updateScoreConfigRequest.setState("");
        updateScoreConfigRequest.setName("");
        updateScoreConfigRequest.setDescription("");
        updateScoreConfigRequest.setRule("");
        updateScoreConfigRequest.setEnumValues(new ArrayList<>());
        updateScoreConfigRequest.setMultiSelect(false);
        updateScoreConfigRequest.setMin(0.0);
        updateScoreConfigRequest.setMax(0.0);
        try {
            UpdateScoreConfigResponse response = client.updateScoreConfig(updateScoreConfigRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
