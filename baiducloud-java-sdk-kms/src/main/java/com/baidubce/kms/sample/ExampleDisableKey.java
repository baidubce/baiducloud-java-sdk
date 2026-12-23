package com.baidubce.kms.sample;

import com.baidubce.kms.models.DisableKeyRequest;

public class ExampleDisableKey {
    public static void main(String[] args) {
        KmsSample.run(client -> {
            DisableKeyRequest request = new DisableKeyRequest()
                    .setKeyId(KmsSample.required("KMS_KEY_ID"));
            client.disableKey(request);
            System.out.println("DisableKey completed");
        });
    }
}
