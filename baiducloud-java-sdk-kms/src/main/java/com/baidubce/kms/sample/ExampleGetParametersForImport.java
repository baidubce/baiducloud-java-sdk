package com.baidubce.kms.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.kms.KmsClient;
import com.baidubce.kms.models.GetParametersForImportRequest;
import com.baidubce.kms.models.GetParametersForImportResponse;

public class ExampleGetParametersForImport {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        KmsClient client = new KmsClient(bceClientConfig);
        GetParametersForImportRequest getParametersForImportRequest = new GetParametersForImportRequest();
        getParametersForImportRequest.setKeyId("");
        getParametersForImportRequest.setWrappingAlgorithm("");
        getParametersForImportRequest.setWrappingKeySpec("");
        getParametersForImportRequest.setPublicKeyEncoding("");
        try {
            GetParametersForImportResponse response = client.getParametersForImport(getParametersForImportRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
