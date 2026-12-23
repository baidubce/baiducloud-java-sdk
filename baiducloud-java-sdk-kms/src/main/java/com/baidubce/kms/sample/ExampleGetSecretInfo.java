package com.baidubce.kms.sample;

import com.baidubce.kms.models.GetSecretInfoRequest;
import com.baidubce.kms.models.GetSecretInfoResponse;

public class ExampleGetSecretInfo {
    public static void main(String[] args) {
        KmsSample.run(client -> {
            GetSecretInfoRequest request = new GetSecretInfoRequest()
                    .setSecretId(KmsSample.required("KMS_SECRET_ID"));
            GetSecretInfoResponse response = client.getSecretInfo(request);
            System.out.println(response.getSecretStatus());
        });
    }
}
