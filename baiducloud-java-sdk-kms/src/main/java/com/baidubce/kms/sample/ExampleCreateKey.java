package com.baidubce.kms.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.kms.KmsClient;
import com.baidubce.kms.models.CreateKeyRequest;
import com.baidubce.kms.models.CreateKeyResponse;

public class ExampleCreateKey {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        KmsClient client = new KmsClient(bceClientConfig);
        CreateKeyRequest createKeyRequest = new CreateKeyRequest();
        createKeyRequest.setKeySpec("");
        createKeyRequest.setProtectedBy("");
        createKeyRequest.setOrigin("");
        createKeyRequest.setDescription("");
        createKeyRequest.setKeyUsage("");
        createKeyRequest.setRotateCycle(0);
        try {
            CreateKeyResponse response = client.createKey(createKeyRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
