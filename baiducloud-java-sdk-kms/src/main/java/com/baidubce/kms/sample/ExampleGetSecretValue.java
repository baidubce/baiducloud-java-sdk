package com.baidubce.kms.sample;

import com.baidubce.kms.models.GetSecretValueRequest;
import com.baidubce.kms.models.GetSecretValueResponse;

public class ExampleGetSecretValue {
    public static void main(String[] args) {
        KmsSample.run(client -> {
            GetSecretValueRequest request = new GetSecretValueRequest()
                    .setSecretId(KmsSample.required("KMS_SECRET_ID"));
            GetSecretValueResponse response = client.getSecretValue(request);
            System.out.println(response.getSecretVersion());
        });
    }
}
