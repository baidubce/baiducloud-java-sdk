package com.baidubce.waf.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.waf.WafClient;
import com.baidubce.waf.models.InstanceListRequest;
import com.baidubce.waf.models.InstanceListResponse;

public class ExampleInstanceList {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        WafClient client = new WafClient(bceClientConfig);
        InstanceListRequest instanceListRequest = new InstanceListRequest();
        instanceListRequest.setDomain("");
        instanceListRequest.setPageNo("");
        instanceListRequest.setPageSize("");
        instanceListRequest.setStatus(0);
        instanceListRequest.setInstanceName("");
        instanceListRequest.setInstanceId("");
        instanceListRequest.setWafType("");
        try {
            InstanceListResponse response = client.instanceList(instanceListRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
