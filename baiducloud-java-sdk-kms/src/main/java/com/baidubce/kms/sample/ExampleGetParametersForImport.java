package com.baidubce.kms.sample;

import com.baidubce.kms.models.GetParametersForImportRequest;
import com.baidubce.kms.models.GetParametersForImportResponse;

public class ExampleGetParametersForImport {
    public static void main(String[] args) {
        KmsSample.run(client -> {
            GetParametersForImportRequest request = new GetParametersForImportRequest()
                    .setKeyId(KmsSample.required("KMS_KEY_ID"))
                    .setWrappingAlgorithm("RSAES_PKCS1_V1_5")
                    .setWrappingKeySpec("RSA_2048");
            GetParametersForImportResponse response = client.getParametersForImport(request);
            System.out.println("GetParametersForImport succeeded: " + (response.getPublicKey() != null));
        });
    }
}
