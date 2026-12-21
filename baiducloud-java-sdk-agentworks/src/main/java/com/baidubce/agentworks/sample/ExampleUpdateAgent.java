package com.baidubce.agentworks.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.BceApiKeyCredentials;
import com.baidubce.agentworks.AgentworksClient;
import com.baidubce.agentworks.models.UpdateAgentRequest;
import com.baidubce.agentworks.models.CrossVPC;
import com.baidubce.agentworks.models.UpdateAgentResponse;
import com.baidubce.agentworks.models.Limits;
import com.baidubce.agentworks.models.ToolsConfig;
import com.baidubce.agentworks.models.HarnessConfig;
import com.baidubce.agentworks.models.Network;
import com.baidubce.agentworks.models.Metadata;
import com.baidubce.agentworks.models.Model;
import com.baidubce.agentworks.models.ModelParams;
import com.baidubce.agentworks.models.Spec;
import java.util.ArrayList;

public class ExampleUpdateAgent {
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
        Metadata metadata = new Metadata();
        metadata.setName("");
        metadata.setDescription("");

        Spec spec = new Spec();
        spec.setHarnessType("");
        spec.setHarnessVersion("");
        Model model = new Model();
        model.setModelId("");
        ModelParams params = new ModelParams();
        params.setTemperature(0.0);
        params.setTopP(0.0);

        model.setParams(params);

        spec.setModel(model);
        spec.setSystemPrompt("");
        spec.setSkills(new ArrayList<>());
        spec.setSetupScript("");
        spec.setCapabilities(new ArrayList<>());
        Limits limits = new Limits();
        limits.setMaxLifetime("");
        limits.setIdleTimeout("");
        limits.setMaxTurns(0);

        spec.setLimits(limits);
        Network network = new Network();
        network.setAllowInternetAccess(false);
        network.setAllowOut(new ArrayList<>());
        network.setDenyOut(new ArrayList<>());
        CrossVPC crossVpc = new CrossVPC();
        crossVpc.setVpcId("");
        crossVpc.setSubnetId("");
        crossVpc.setSecurityGroupId("");
        crossVpc.setRouteAllTraffic(false);

        network.setCrossVpc(crossVpc);

        spec.setNetwork(network);
        spec.setMemorySpaces(new ArrayList<>());
        spec.setMcpServers(new ArrayList<>());
        HarnessConfig harnessConfig = new HarnessConfig();
        ToolsConfig tools = new ToolsConfig();
        tools.setBuiltin(new ArrayList<>());
        tools.setDeny(new ArrayList<>());
        tools.setBash(java.util.Collections.singletonMap("key", ""));

        harnessConfig.setTools(tools);

        spec.setHarnessConfig(harnessConfig);

        UpdateAgentRequest updateAgentRequest = new UpdateAgentRequest();
        updateAgentRequest.setAgentId("");
        updateAgentRequest.setMetadata(metadata);
        updateAgentRequest.setSpec(spec);
        try {
            UpdateAgentResponse response = client.updateAgent(updateAgentRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
