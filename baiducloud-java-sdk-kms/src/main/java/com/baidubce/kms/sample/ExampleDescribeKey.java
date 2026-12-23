package com.baidubce.kms.sample;

import com.baidubce.kms.models.DescribeKeyRequest;
import com.baidubce.kms.models.DescribeKeyResponse;

public class ExampleDescribeKey {
    public static void main(String[] args) {
        KmsSample.run(client -> {
            DescribeKeyRequest request = new DescribeKeyRequest()
                    .setKeyId(KmsSample.required("KMS_KEY_ID"));
            DescribeKeyResponse response = client.describeKey(request);
            System.out.println(response.getKeyMetadata().getKeyState());
        });
    }
}
