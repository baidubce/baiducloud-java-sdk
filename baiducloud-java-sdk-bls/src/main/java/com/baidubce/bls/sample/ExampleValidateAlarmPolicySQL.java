package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.ValidateAlarmPolicySQLRequest;
import com.baidubce.bls.models.ValidateAlarmPolicySQLResponse;
import java.util.ArrayList;

public class ExampleValidateAlarmPolicySQL {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        ValidateAlarmPolicySQLRequest validateAlarmPolicySQLRequest = new ValidateAlarmPolicySQLRequest();
        validateAlarmPolicySQLRequest.setLogStores(new ArrayList<>());
        validateAlarmPolicySQLRequest.setQuery("");
        try {
            ValidateAlarmPolicySQLResponse response = client.validateAlarmPolicySQL(validateAlarmPolicySQLRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
