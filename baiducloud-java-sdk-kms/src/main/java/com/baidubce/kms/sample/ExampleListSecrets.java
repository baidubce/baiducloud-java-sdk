package com.baidubce.kms.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.kms.KmsClient;
import com.baidubce.kms.models.ListSecretsRequest;
import com.baidubce.kms.models.ListSecretsResponse;
import java.util.ArrayList;

public class ExampleListSecrets {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        KmsClient client = new KmsClient(bceClientConfig);
        ListSecretsRequest listSecretsRequest = new ListSecretsRequest();
        listSecretsRequest.setPageNo(0);
        listSecretsRequest.setPageSize(0);
        listSecretsRequest.setFilters(new ArrayList<>());
        listSecretsRequest.setFiltersKeywordType("");
        listSecretsRequest.setFiltersKeyword(new ArrayList<>());
        try {
            ListSecretsResponse response = client.listSecrets(listSecretsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
