package com.baidubce.nds.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.nds.NdsClient;
import com.baidubce.nds.models.CreateAnalysisPathRequest;
import com.baidubce.nds.models.CreateAnalysisPathResponse;

public class ExampleCreateAnalysisPath {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        NdsClient client = new NdsClient(bceClientConfig);
        CreateAnalysisPathRequest createAnalysisPathRequest = new CreateAnalysisPathRequest();
        createAnalysisPathRequest.setClientToken("");
        createAnalysisPathRequest.setName("");
        createAnalysisPathRequest.setDescription("");
        createAnalysisPathRequest.setSourceType("");
        createAnalysisPathRequest.setSourceRegion("");
        createAnalysisPathRequest.setSourceVpcId("");
        createAnalysisPathRequest.setSourceIp("");
        createAnalysisPathRequest.setSourcePort(0);
        createAnalysisPathRequest.setSourceId("");
        createAnalysisPathRequest.setDestType("");
        createAnalysisPathRequest.setDestRegion("");
        createAnalysisPathRequest.setDestVpcId("");
        createAnalysisPathRequest.setDestIp("");
        createAnalysisPathRequest.setDestPort(0);
        createAnalysisPathRequest.setDestId("");
        createAnalysisPathRequest.setProtocol("");
        try {
            CreateAnalysisPathResponse response = client.createAnalysisPath(createAnalysisPathRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
