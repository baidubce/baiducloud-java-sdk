package com.baidubce.nds.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.nds.NdsClient;
import com.baidubce.nds.models.GetDiagnosisDetailRequest;
import com.baidubce.nds.models.GetDiagnosisDetailResponse;

public class ExampleGetDiagnosisDetail {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        NdsClient client = new NdsClient(bceClientConfig);
        GetDiagnosisDetailRequest getDiagnosisDetailRequest = new GetDiagnosisDetailRequest();
        getDiagnosisDetailRequest.setDiagnosisInstanceId("");
        try {
            GetDiagnosisDetailResponse response = client.getDiagnosisDetail(getDiagnosisDetailRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
