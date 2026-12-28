package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.CreateSkillRequest;
import com.baidubce.apm.models.CreateSkillResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class ExampleCreateSkill {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        CreateSkillRequest createSkillRequest = new CreateSkillRequest();
        createSkillRequest.setName("order-check");
        createSkillRequest.setDescription("Validate orders");
        File archive = new File("skill.zip");
        try (InputStream file = new FileInputStream(archive)) {
            createSkillRequest.setFileName(archive.getName()).setApmFile(file);
            CreateSkillResponse response = client.createSkill(createSkillRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException | IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
