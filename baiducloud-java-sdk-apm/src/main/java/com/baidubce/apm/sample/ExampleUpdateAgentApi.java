package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.UpdateAgentApiRequest;
import com.baidubce.apm.models.AgentApiPrivateNetwork;
import com.baidubce.apm.models.UpdateAgentApiResponse;
import java.util.ArrayList;

public class ExampleUpdateAgentApi {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        AgentApiPrivateNetwork privateNetwork = new AgentApiPrivateNetwork();
        privateNetwork.setRegion("");
        privateNetwork.setVpcId("");

        UpdateAgentApiRequest updateAgentApiRequest = new UpdateAgentApiRequest();
        updateAgentApiRequest.setId("");
        updateAgentApiRequest.setName("");
        updateAgentApiRequest.setDescription("");
        updateAgentApiRequest.setEndpoint("");
        updateAgentApiRequest.setNetworkType("");
        updateAgentApiRequest.setPrivateNetwork(privateNetwork);
        updateAgentApiRequest.setHeaders(new ArrayList<>());
        updateAgentApiRequest.setMaxRequestsPerSecond(0L);
        updateAgentApiRequest.setTimeoutMilliSeconds(0L);
        updateAgentApiRequest.setMaxRetries(0L);
        try {
            UpdateAgentApiResponse response = client.updateAgentApi(updateAgentApiRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
