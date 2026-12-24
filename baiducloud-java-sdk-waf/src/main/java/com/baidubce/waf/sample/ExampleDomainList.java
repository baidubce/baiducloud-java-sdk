package com.baidubce.waf.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.waf.WafClient;
import com.baidubce.waf.models.DomainListRequest;
import com.baidubce.waf.models.DomainListResponse;

public class ExampleDomainList {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        WafClient client = new WafClient(bceClientConfig);
        DomainListRequest domainListRequest = new DomainListRequest();
        domainListRequest.setPageNo(0);
        domainListRequest.setPageSize(0);
        domainListRequest.setWafType("");
        domainListRequest.setInstanceName("");
        domainListRequest.setInstanceID("");
        domainListRequest.setSubdomain("");
        domainListRequest.setDefenseSwitch(0);
        domainListRequest.setHcStatus(0);
        try {
            DomainListResponse response = client.domainList(domainListRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
