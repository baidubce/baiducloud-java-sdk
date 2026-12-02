package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.TermsEnumRequest;
import com.baidubce.bls.models.TermsEnumResponse;

public class ExampleTermsEnum {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        TermsEnumRequest termsEnumRequest = new TermsEnumRequest();
        termsEnumRequest.setName("");
        termsEnumRequest.setField("");
        termsEnumRequest.setString("");
        termsEnumRequest.setSize(0);
        termsEnumRequest.setIndexFilter(null);
        try {
            TermsEnumResponse response = client.termsEnum(termsEnumRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
