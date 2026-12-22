package com.baidubce.agentworks.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.BceApiKeyCredentials;
import com.baidubce.agentworks.AgentworksClient;
import com.baidubce.agentworks.models.UploadFileRequest;
import com.baidubce.agentworks.models.UploadFileResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;

public class ExampleUploadFile {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        // String ak = "Your Ak";
        // String sk = "Your Sk";
        // bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        // ==== AccessToken 鉴权（API Key / Secret Key 换取 AccessToken）====
        // String apiKey = "Your ApiKey";
        // String secretKey = "Your SecretKey";
        // bceClientConfig.setCredentials(new BceAccessTokenCredentials(apiKey, secretKey));

        // ==== API Key 鉴权 ====
        String apiKey = "Your ApiKey";
        bceClientConfig.setCredentials(new BceApiKeyCredentials(apiKey));

        AgentworksClient client = new AgentworksClient(bceClientConfig);
        UploadFileRequest uploadFileRequest = new UploadFileRequest();
        try {
            // 文件流上传示例
            File fileBody = new File("/path/to/your/file");
            uploadFileRequest.setAgentworksFile(new FileInputStream(fileBody));
            uploadFileRequest.setFileName(fileBody.getName());
            UploadFileResponse response = client.uploadFile(uploadFileRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException | FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
