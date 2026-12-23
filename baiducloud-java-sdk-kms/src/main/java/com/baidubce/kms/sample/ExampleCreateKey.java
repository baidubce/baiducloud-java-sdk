package com.baidubce.kms.sample;

import com.baidubce.kms.models.CreateKeyRequest;
import com.baidubce.kms.models.CreateKeyResponse;

public class ExampleCreateKey {
    public static void main(String[] args) {
        KmsSample.run(client -> {
            CreateKeyRequest request = new CreateKeyRequest()
                    .setKeySpec("AES_256")
                    .setProtectedBy("HSM")
                    .setOrigin("BAIDU_KMS")
                    .setKeyUsage("ENCRYPT_DECRYPT")
                    .setDescription(KmsSample.required("KMS_KEY_DESCRIPTION"));
            CreateKeyResponse response = client.createKey(request);
            System.out.println(response.getKeyMetadata().getKeyId());
        });
    }
}
