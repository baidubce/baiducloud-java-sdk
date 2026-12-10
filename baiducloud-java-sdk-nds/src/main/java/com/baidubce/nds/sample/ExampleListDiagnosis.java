package com.baidubce.nds.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.nds.NdsClient;
import com.baidubce.nds.models.ListDiagnosisRequest;
import com.baidubce.nds.models.ListDiagnosisResponse;

public class ExampleListDiagnosis {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        NdsClient client = new NdsClient(bceClientConfig);
        ListDiagnosisRequest listDiagnosisRequest = new ListDiagnosisRequest();
        listDiagnosisRequest.setMarker("");
        listDiagnosisRequest.setMaxKeys(0);
        listDiagnosisRequest.setResourceType("");
        listDiagnosisRequest.setDiagnosisInstanceStatus("");
        try {
            ListDiagnosisResponse response = client.listDiagnosis(listDiagnosisRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
