package com.baidubce.kms.sample;

import com.baidubce.kms.models.EnableKeyRequest;

public class ExampleEnableKey {
    public static void main(String[] args) {
        KmsSample.run(client -> {
            EnableKeyRequest request = new EnableKeyRequest()
                    .setKeyId(KmsSample.required("KMS_KEY_ID"));
            client.enableKey(request);
            System.out.println("EnableKey completed");
        });
    }
}
