package com.baidubce.kms.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.kms.KmsClient;
import com.baidubce.kms.models.VerifyRequest;
import com.baidubce.kms.models.VerifyResponse;

public class ExampleVerify {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        KmsClient client = new KmsClient(bceClientConfig);
        VerifyRequest verifyRequest = new VerifyRequest();
        verifyRequest.setKeyId("");
        verifyRequest.setAlgorithm("");
        verifyRequest.setSignature("");
        verifyRequest.setMessage("");
        verifyRequest.setKeyVersion("");
        verifyRequest.setMessageType("");
        try {
            VerifyResponse response = client.verify(verifyRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
