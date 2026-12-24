package com.baidubce.cfc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cfc.CfcClient;
import com.baidubce.cfc.models.UpdateAliasRequest;
import com.baidubce.cfc.models.UpdateAliasResponse;
import java.util.HashMap;

public class ExampleUpdateAlias {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CfcClient client = new CfcClient(bceClientConfig);
        UpdateAliasRequest updateAliasRequest = new UpdateAliasRequest();
        updateAliasRequest.setFunctionName("");
        updateAliasRequest.setAliasName("");
        updateAliasRequest.setFunctionVersion("");
        updateAliasRequest.setDescription("");
        updateAliasRequest.setAdditionalVersionWeights(new HashMap<>());
        try {
            UpdateAliasResponse response = client.updateAlias(updateAliasRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
