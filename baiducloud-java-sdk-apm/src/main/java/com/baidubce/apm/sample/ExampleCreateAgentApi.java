package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.CreateAgentApiRequest;
import com.baidubce.apm.models.AgentApiPrivateNetwork;
import com.baidubce.apm.models.CreateAgentApiResponse;
import java.util.ArrayList;

public class ExampleCreateAgentApi {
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

        CreateAgentApiRequest createAgentApiRequest = new CreateAgentApiRequest();
        createAgentApiRequest.setName("");
        createAgentApiRequest.setDescription("");
        createAgentApiRequest.setEndpoint("");
        createAgentApiRequest.setNetworkType("");
        createAgentApiRequest.setPrivateNetwork(privateNetwork);
        createAgentApiRequest.setHeaders(new ArrayList<>());
        createAgentApiRequest.setMaxRequestsPerSecond(0L);
        createAgentApiRequest.setTimeoutMilliSeconds(0L);
        createAgentApiRequest.setMaxRetries(0L);
        try {
            CreateAgentApiResponse response = client.createAgentApi(createAgentApiRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
