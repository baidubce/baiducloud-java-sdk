package com.baidubce.kms.sample;

import com.baidubce.kms.models.VerifyRequest;
import com.baidubce.kms.models.VerifyResponse;

public class ExampleVerify {
    public static void main(String[] args) {
        KmsSample.run(client -> {
            VerifyRequest request = new VerifyRequest()
                    .setKeyId(KmsSample.required("KMS_KEY_ID"))
                    .setAlgorithm("RSA_PKCS1_SHA_256")
                    .setMessage("dGVzdA==")
                    .setMessageType("RAW")
                    .setSignature(KmsSample.required("KMS_SIGNATURE"));
            VerifyResponse response = client.verify(request);
            System.out.println(response.getSignatureValid());
        });
    }
}
