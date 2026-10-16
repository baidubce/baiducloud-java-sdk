package com.baidubce.cfc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cfc.CfcClient;
import com.baidubce.cfc.models.GetExecutionHistoryRequest;
import com.baidubce.cfc.models.GetExecutionHistoryResponse;

public class ExampleGetExecutionHistory {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CfcClient client = new CfcClient(bceClientConfig);
        GetExecutionHistoryRequest getExecutionHistoryRequest = new GetExecutionHistoryRequest();
        getExecutionHistoryRequest.setFlowName("");
        getExecutionHistoryRequest.setExecutionName("");
        getExecutionHistoryRequest.setLimit(0);
        try {
            GetExecutionHistoryResponse response = client.getExecutionHistory(getExecutionHistoryRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
