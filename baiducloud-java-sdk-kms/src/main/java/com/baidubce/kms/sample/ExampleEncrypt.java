package com.baidubce.kms.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.kms.KmsClient;
import com.baidubce.kms.models.EncryptRequest;
import com.baidubce.kms.models.EncryptResponse;

public class ExampleEncrypt {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        KmsClient client = new KmsClient(bceClientConfig);
        EncryptRequest encryptRequest = new EncryptRequest();
        encryptRequest.setKeyId("");
        encryptRequest.setPlaintext("");
        encryptRequest.setAlgorithmMode("");
        try {
            EncryptResponse response = client.encrypt(encryptRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
