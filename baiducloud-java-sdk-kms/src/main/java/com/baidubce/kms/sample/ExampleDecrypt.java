package com.baidubce.kms.sample;

import com.baidubce.kms.models.DecryptRequest;
import com.baidubce.kms.models.DecryptResponse;

public class ExampleDecrypt {
    public static void main(String[] args) {
        KmsSample.run(client -> {
            DecryptRequest request = new DecryptRequest()
                    .setKeyId(KmsSample.required("KMS_KEY_ID"))
                    .setCiphertext(KmsSample.required("KMS_CIPHERTEXT"));
            DecryptResponse response = client.decrypt(request);
            System.out.println("Decrypt succeeded: " + (response.getPlaintext() != null));
        });
    }
}
