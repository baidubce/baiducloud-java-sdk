package com.baidubce.cfc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cfc.CfcClient;
import com.baidubce.cfc.models.InvocationsRequest;
import com.baidubce.cfc.models.InvocationsResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.InputStream;
import java.io.IOException;

public class ExampleInvocations {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CfcClient client = new CfcClient(bceClientConfig);
        InvocationsRequest invocationsRequest = new InvocationsRequest();
        invocationsRequest.setFunctionName("");
        invocationsRequest.setInvocationType("");
        invocationsRequest.setLogType("");
        invocationsRequest.setQualifier("");
        try {
            // 文件流上传示例
            File fileBody = new File("/path/to/your/file");
            invocationsRequest.setBody(new FileInputStream(fileBody));
            InvocationsResponse response = client.invocations(invocationsRequest);
            // 读取响应流数据
            try (InputStream stream = response.getObjectContent()) {
                byte[] buffer = new byte[4096];
                int bytesRead;
                while ((bytesRead = stream.read(buffer)) != -1) {
                    // 处理读取到的数据，此处仅做示例
                    System.out.write(buffer, 0, bytesRead);
                }
            } catch (IOException e) {
                System.out.println("读取响应流失败: " + e.getMessage());
            }
        } catch (BceClientException | FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
