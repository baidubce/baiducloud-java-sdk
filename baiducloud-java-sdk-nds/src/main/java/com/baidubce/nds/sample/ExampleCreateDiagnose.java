package com.baidubce.nds.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.nds.NdsClient;
import com.baidubce.nds.models.CreateDiagnoseRequest;
import com.baidubce.nds.models.CreateDiagnoseResponse;

public class ExampleCreateDiagnose {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        NdsClient client = new NdsClient(bceClientConfig);
        CreateDiagnoseRequest createDiagnoseRequest = new CreateDiagnoseRequest();
        createDiagnoseRequest.setClientToken("");
        createDiagnoseRequest.setResourceInstanceId("");
        createDiagnoseRequest.setResourceType("");
        createDiagnoseRequest.setResourceRegion("");
        createDiagnoseRequest.setDescription("");
        try {
            CreateDiagnoseResponse response = client.createDiagnose(createDiagnoseRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
