package com.baidubce.kms.sample;

import com.baidubce.kms.models.EnableRotationRequest;
import com.baidubce.kms.models.EnableRotationResponse;

public class ExampleEnableRotation {
    public static void main(String[] args) {
        KmsSample.run(client -> {
            EnableRotationRequest request = new EnableRotationRequest()
                    .setKeyId(KmsSample.required("KMS_KEY_ID"))
                    .setRotateCycle(30);
            EnableRotationResponse response = client.enableRotation(request);
            System.out.println(response.getSuccess());
        });
    }
}
