package com.baidubce.waf.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.waf.WafClient;
import com.baidubce.waf.models.CustomRuleListRequest;
import com.baidubce.waf.models.CustomRuleListResponse;
import java.util.ArrayList;

public class ExampleCustomRuleList {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        WafClient client = new WafClient(bceClientConfig);
        CustomRuleListRequest customRuleListRequest = new CustomRuleListRequest();
        customRuleListRequest.setPageNo(0);
        customRuleListRequest.setPageSize(0);
        customRuleListRequest.setAction("");
        customRuleListRequest.setWafSwitch(0);
        customRuleListRequest.setSubdomain(new ArrayList<>());
        customRuleListRequest.setRuleID("");
        customRuleListRequest.setRuleName("");
        try {
            CustomRuleListResponse response = client.customRuleList(customRuleListRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
