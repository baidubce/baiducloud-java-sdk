package com.baidubce.kms.sample;

import com.baidubce.kms.models.GenerateDataKeyRequest;
import com.baidubce.kms.models.GenerateDataKeyResponse;

public class ExampleGenerateDataKey {
    public static void main(String[] args) {
        KmsSample.run(client -> {
            GenerateDataKeyRequest request = new GenerateDataKeyRequest()
                    .setKeyId(KmsSample.required("KMS_KEY_ID"))
                    .setNumberOfBytes(16);
            GenerateDataKeyResponse response = client.generateDataKey(request);
            System.out.println("GenerateDataKey succeeded: " + (response.getCiphertext() != null));
        });
    }
}
