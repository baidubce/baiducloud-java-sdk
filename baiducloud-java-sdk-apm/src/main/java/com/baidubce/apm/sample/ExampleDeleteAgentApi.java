package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DeleteAgentApiRequest;
import com.baidubce.apm.models.DeleteAgentApiResponse;

public class ExampleDeleteAgentApi {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DeleteAgentApiRequest deleteAgentApiRequest = new DeleteAgentApiRequest();
        deleteAgentApiRequest.setId("");
        try {
            DeleteAgentApiResponse response = client.deleteAgentApi(deleteAgentApiRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
