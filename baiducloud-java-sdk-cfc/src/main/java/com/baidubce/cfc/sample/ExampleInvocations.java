package com.baidubce.cfc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cfc.CfcClient;
import com.baidubce.cfc.models.InvocationsRequest;
import com.baidubce.cfc.models.InvocationsResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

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
        Map<String, Object> payload = new HashMap<String, Object>();
        payload.put("key1", "value1");
        invocationsRequest.setPayload(payload);
        invocationsRequest.setFunctionName("");
        invocationsRequest.setInvocationType("");
        invocationsRequest.setLogType("");
        invocationsRequest.setQualifier("");
        try (InvocationsResponse response = client.invocations(invocationsRequest)) {
            System.out.println(response.getContentType());
        } catch (BceClientException | IOException e) {
            // 此处仅做打印展示，请谨慎对待异常处理，在工程项目中切勿直接忽略异常。
            System.out.println(e.getMessage());
        }
    }
}
