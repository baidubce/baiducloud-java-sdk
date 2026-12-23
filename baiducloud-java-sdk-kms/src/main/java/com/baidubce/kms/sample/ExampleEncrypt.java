package com.baidubce.kms.sample;

import com.baidubce.kms.models.EncryptRequest;
import com.baidubce.kms.models.EncryptResponse;

public class ExampleEncrypt {
    public static void main(String[] args) {
        KmsSample.run(client -> {
            EncryptRequest request = new EncryptRequest()
                    .setKeyId(KmsSample.required("KMS_KEY_ID"))
                    .setPlaintext("dGVzdA==")
                    .setAlgorithmMode("GCM");
            EncryptResponse response = client.encrypt(request);
            System.out.println("Encrypt succeeded: " + (response.getCiphertext() != null));
        });
    }
}
