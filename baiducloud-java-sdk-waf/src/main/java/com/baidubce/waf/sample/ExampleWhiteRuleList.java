package com.baidubce.waf.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.waf.WafClient;
import com.baidubce.waf.models.WhiteRuleListRequest;
import com.baidubce.waf.models.WhiteRuleListResponse;
import java.util.ArrayList;

public class ExampleWhiteRuleList {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        WafClient client = new WafClient(bceClientConfig);
        WhiteRuleListRequest whiteRuleListRequest = new WhiteRuleListRequest();
        whiteRuleListRequest.setPageNo(0);
        whiteRuleListRequest.setPageSize(0);
        whiteRuleListRequest.setWafSwitch(0);
        whiteRuleListRequest.setSubdomain(new ArrayList<>());
        whiteRuleListRequest.setRuleID("");
        whiteRuleListRequest.setRuleName("");
        try {
            WhiteRuleListResponse response = client.whiteRuleList(whiteRuleListRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
