package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.UpdateSkillRequest;
import com.baidubce.apm.models.UpdateSkillResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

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
        updateSkillRequest.setId("sk-example");
        updateSkillRequest.setDescription("Validate orders");
        File archive = new File("skill.zip");
        try (InputStream file = new FileInputStream(archive)) {
            updateSkillRequest.setFileName(archive.getName()).setApmFile(file);
            UpdateSkillResponse response = client.updateSkill(updateSkillRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException | IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
