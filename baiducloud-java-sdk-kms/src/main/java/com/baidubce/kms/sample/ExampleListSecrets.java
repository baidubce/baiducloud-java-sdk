package com.baidubce.kms.sample;

import com.baidubce.kms.models.ListSecretsRequest;
import com.baidubce.kms.models.ListSecretsResponse;

public class ExampleListSecrets {
    public static void main(String[] args) {
        KmsSample.run(client -> {
            ListSecretsRequest request = new ListSecretsRequest()
                    .setPageNo(1)
                    .setPageSize(1);
            ListSecretsResponse response = client.listSecrets(request);
            System.out.println(response.getTotalCount());
        });
    }
}
