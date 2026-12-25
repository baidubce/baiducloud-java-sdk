package com.baidubce.cfw.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cfw.CfwClient;
import com.baidubce.cfw.models.ListStatelessCfwRequest;
import com.baidubce.cfw.models.ListStatelessCfwResponse;

public class ExampleListStatelessCfw {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CfwClient client = new CfwClient(bceClientConfig);
        ListStatelessCfwRequest listStatelessCfwRequest = new ListStatelessCfwRequest();
        listStatelessCfwRequest.setMarker("");
        listStatelessCfwRequest.setMaxKeys(0);
        try {
            ListStatelessCfwResponse response = client.listStatelessCfw(listStatelessCfwRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
