package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.UpdateSkillRequest;
import com.baidubce.apm.models.UpdateSkillResponse;

public class ExampleUpdateSkill {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        UpdateSkillRequest updateSkillRequest = new UpdateSkillRequest();
        updateSkillRequest.setId("");
        updateSkillRequest.setDescription("");
        updateSkillRequest.setApmFile("");
        try {
            UpdateSkillResponse response = client.updateSkill(updateSkillRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
