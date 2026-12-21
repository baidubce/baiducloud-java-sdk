package com.baidubce.agentworks.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.BceApiKeyCredentials;
import com.baidubce.agentworks.AgentworksClient;
import com.baidubce.agentworks.models.UpdateMcpRequest;
import com.baidubce.agentworks.models.McpRemote;
import com.baidubce.agentworks.models.McpLocal;
import com.baidubce.agentworks.models.UpdateMcpResponse;
import java.util.ArrayList;

public class ExampleUpdateMcp {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        // String ak = "Your Ak";
        // String sk = "Your Sk";
        // bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        // ==== AccessToken 鉴权（API Key / Secret Key 换取 AccessToken）====
        // String apiKey = "Your ApiKey";
        // String secretKey = "Your SecretKey";
        // bceClientConfig.setCredentials(new BceAccessTokenCredentials(apiKey, secretKey));

        // ==== API Key 鉴权 ====
        String apiKey = "Your ApiKey";
        bceClientConfig.setCredentials(new BceApiKeyCredentials(apiKey));

        AgentworksClient client = new AgentworksClient(bceClientConfig);
        McpRemote remote = new McpRemote();
        remote.setTransport("");
        remote.setUrl("");
        remote.setHeaders(new ArrayList<>());

        McpLocal local = new McpLocal();
        local.setCommand("");
        local.setArgs(new ArrayList<>());
        local.setEnv(new ArrayList<>());

        UpdateMcpRequest updateMcpRequest = new UpdateMcpRequest();
        updateMcpRequest.setMcpId("");
        updateMcpRequest.setVersion(0L);
        updateMcpRequest.setDescription("");
        updateMcpRequest.setEnabled(false);
        updateMcpRequest.setRemote(remote);
        updateMcpRequest.setLocal(local);
        try {
            UpdateMcpResponse response = client.updateMcp(updateMcpRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
