package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.DebugPipelineDSLRequest;
import com.baidubce.bls.models.DebugPipelineDSLResponse;
import java.util.ArrayList;

public class ExampleDebugPipelineDSL {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        DebugPipelineDSLRequest debugPipelineDSLRequest = new DebugPipelineDSLRequest();
        debugPipelineDSLRequest.setDsl("");
        debugPipelineDSLRequest.setSampleLogs(new ArrayList<>());
        try {
            DebugPipelineDSLResponse response = client.debugPipelineDSL(debugPipelineDSLRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
