package com.baidubce.kms.sample;

import com.baidubce.kms.models.PutSecretValueRequest;
import com.baidubce.kms.models.PutSecretValueResponse;

public class ExamplePutSecretValue {
    public static void main(String[] args) {
        KmsSample.run(client -> {
            PutSecretValueRequest request = new PutSecretValueRequest()
                    .setSecretId(KmsSample.required("KMS_SECRET_ID"))
                    .setSecretVersion(KmsSample.required("KMS_SECRET_VERSION"))
                    .setSecretData(KmsSample.required("KMS_SECRET_DATA"));
            PutSecretValueResponse response = client.putSecretValue(request);
            System.out.println(response.getSuccess());
        });
    }
}
