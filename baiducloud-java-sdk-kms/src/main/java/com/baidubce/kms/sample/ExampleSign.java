package com.baidubce.kms.sample;

import com.baidubce.kms.models.SignRequest;
import com.baidubce.kms.models.SignResponse;

public class ExampleSign {
    public static void main(String[] args) {
        KmsSample.run(client -> {
            SignRequest request = new SignRequest()
                    .setKeyId(KmsSample.required("KMS_KEY_ID"))
                    .setAlgorithm("RSA_PKCS1_SHA_256")
                    .setMessage("dGVzdA==")
                    .setMessageType("RAW");
            SignResponse response = client.sign(request);
            System.out.println("Sign succeeded: " + (response.getSignature() != null));
        });
    }
}
