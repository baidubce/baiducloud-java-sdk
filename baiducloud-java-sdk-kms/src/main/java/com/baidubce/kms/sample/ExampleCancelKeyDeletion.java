package com.baidubce.kms.sample;

import com.baidubce.kms.models.CancelKeyDeletionRequest;

public class ExampleCancelKeyDeletion {
    public static void main(String[] args) {
        KmsSample.run(client -> {
            CancelKeyDeletionRequest request = new CancelKeyDeletionRequest()
                    .setKeyId(KmsSample.required("KMS_KEY_ID"));
            client.cancelKeyDeletion(request);
            System.out.println("CancelKeyDeletion completed");
        });
    }
}
