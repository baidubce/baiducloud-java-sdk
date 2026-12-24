package com.baidubce.kms.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.kms.KmsClient;
import com.baidubce.kms.models.CalculateDigestRequest;
import com.baidubce.kms.models.CalculateDigestResponse;

public class ExampleCalculateDigest {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        KmsClient client = new KmsClient(bceClientConfig);
        CalculateDigestRequest calculateDigestRequest = new CalculateDigestRequest();
        calculateDigestRequest.setKeyId("");
        calculateDigestRequest.setMessage("");
        calculateDigestRequest.setAlgorithm("");
        calculateDigestRequest.setMessageNum(0);
        calculateDigestRequest.setMessageSum(0);
        calculateDigestRequest.setHashContextIn("");
        try {
            CalculateDigestResponse response = client.calculateDigest(calculateDigestRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
