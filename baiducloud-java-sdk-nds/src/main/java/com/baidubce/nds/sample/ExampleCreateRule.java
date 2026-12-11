package com.baidubce.nds.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.nds.NdsClient;
import com.baidubce.nds.models.CreateRuleRequest;
import com.baidubce.nds.models.CreateRuleResponse;

public class ExampleCreateRule {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        NdsClient client = new NdsClient(bceClientConfig);
        CreateRuleRequest createRuleRequest = new CreateRuleRequest();
        createRuleRequest.setTrafficMirrorRuleGroupId("");
        createRuleRequest.setClientToken("");
        createRuleRequest.setStrategy("");
        createRuleRequest.setDescription("");
        createRuleRequest.setDirection("");
        createRuleRequest.setIpVersion(0);
        createRuleRequest.setPriority(0);
        createRuleRequest.setProtocol("");
        createRuleRequest.setSrcIp("");
        createRuleRequest.setSrcPortRange("");
        createRuleRequest.setDestIp("");
        createRuleRequest.setDestPortRange("");
        try {
            CreateRuleResponse response = client.createRule(createRuleRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
