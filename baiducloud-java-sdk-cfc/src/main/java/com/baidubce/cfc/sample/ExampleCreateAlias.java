package com.baidubce.cfc.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cfc.CfcClient;
import com.baidubce.cfc.models.CreateAliasRequest;
import com.baidubce.cfc.models.CreateAliasResponse;
import java.util.HashMap;

public class ExampleCreateAlias {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CfcClient client = new CfcClient(bceClientConfig);
        CreateAliasRequest createAliasRequest = new CreateAliasRequest();
        createAliasRequest.setFunctionName("");
        createAliasRequest.setName("");
        createAliasRequest.setFunctionVersion("");
        createAliasRequest.setDescription("");
        createAliasRequest.setAdditionalVersionWeights(new HashMap<>());
        try {
            CreateAliasResponse response = client.createAlias(createAliasRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
