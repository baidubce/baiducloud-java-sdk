package com.baidubce.cprom.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cprom.CpromClient;
import com.baidubce.cprom.models.CreateAlertRequest;
import com.baidubce.cprom.models.CreateAlertResponse;
import java.util.HashMap;

public class ExampleCreateAlert {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CpromClient client = new CpromClient(bceClientConfig);
        CreateAlertRequest createAlertRequest = new CreateAlertRequest();
        createAlertRequest.setInstanceId("");
        createAlertRequest.setAlertName("");
        createAlertRequest.setExpr("");
        createAlertRequest.setCpromFor("");
        createAlertRequest.setDescription("");
        createAlertRequest.setNotifyRuleId("");
        createAlertRequest.setEnable(false);
        createAlertRequest.setSeverity("");
        createAlertRequest.setLabels(new HashMap<>());
        createAlertRequest.setAnnotations(new HashMap<>());
        try {
            CreateAlertResponse response = client.createAlert(createAlertRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
