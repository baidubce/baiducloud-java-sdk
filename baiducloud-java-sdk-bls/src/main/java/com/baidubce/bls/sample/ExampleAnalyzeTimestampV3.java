package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.AnalyzeTimestampV3Request;
import com.baidubce.bls.models.AnalyzeTimestampV3Response;

public class ExampleAnalyzeTimestampV3 {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        AnalyzeTimestampV3Request analyzeTimestampV3Request = new AnalyzeTimestampV3Request();
        analyzeTimestampV3Request.setTimestampKey("");
        analyzeTimestampV3Request.setDateFormat("");
        analyzeTimestampV3Request.setSampleLog("");
        try {
            AnalyzeTimestampV3Response response = client.analyzeTimestampV3(analyzeTimestampV3Request);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
