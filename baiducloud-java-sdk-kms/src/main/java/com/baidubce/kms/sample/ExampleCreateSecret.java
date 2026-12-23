package com.baidubce.kms.sample;

import com.baidubce.kms.models.CreateSecretRequest;
import com.baidubce.kms.models.CreateSecretResponse;

public class ExampleCreateSecret {
    public static void main(String[] args) {
        KmsSample.run(client -> {
            CreateSecretRequest request = new CreateSecretRequest()
                    .setSecreteName(KmsSample.required("KMS_SECRET_NAME"))
                    .setSecretType("Generic")
                    .setSecretData(KmsSample.required("KMS_SECRET_DATA"))
                    .setRotateEnable(false)
                    .setSecretVersion(KmsSample.required("KMS_SECRET_VERSION"));
            CreateSecretResponse response = client.createSecret(request);
            System.out.println(response.getSecretId());
        });
    }
}
