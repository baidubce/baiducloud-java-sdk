package com.baidubce.nds.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.nds.NdsClient;
import com.baidubce.nds.models.UpdateRuleRequest;

public class ExampleUpdateRule {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        NdsClient client = new NdsClient(bceClientConfig);
        UpdateRuleRequest updateRuleRequest = new UpdateRuleRequest();
        updateRuleRequest.setTrafficMirrorRuleId("");
        updateRuleRequest.setAction("");
        updateRuleRequest.setClientToken("");
        updateRuleRequest.setStrategy("");
        updateRuleRequest.setDescription("");
        updateRuleRequest.setDirection("");
        updateRuleRequest.setPriority(0);
        updateRuleRequest.setProtocol("");
        updateRuleRequest.setSrcIp("");
        updateRuleRequest.setSrcPortRange("");
        updateRuleRequest.setDestIp("");
        updateRuleRequest.setDestPortRange("");
        try {
            client.updateRule(updateRuleRequest);
        } catch (BceClientException e) {
            // 此处仅做打印展示，请谨慎对待异常处理，在工程项目中切勿直接忽略异常。
            System.out.println(e.getMessage());
        }
    }
}
