package com.baidubce.kms.sample;

import com.baidubce.kms.models.CalculateDigestRequest;
import com.baidubce.kms.models.CalculateDigestResponse;

public class ExampleCalculateDigest {
    public static void main(String[] args) {
        KmsSample.run(client -> {
            CalculateDigestRequest request = new CalculateDigestRequest()
                    .setKeyId(KmsSample.required("KMS_KEY_ID"))
                    .setMessage("dGVzdA==")
                    .setAlgorithm("SM3")
                    .setMessageNum(1)
                    .setMessageSum(1);
            CalculateDigestResponse response = client.calculateDigest(request);
            System.out.println("CalculateDigest succeeded: " + (response.getDigest() != null));
        });
    }
}
