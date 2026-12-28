package com.baidubce.cprom.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cprom.CpromClient;
import com.baidubce.cprom.models.UpdateAlertRequest;
import java.util.HashMap;

public class ExampleUpdateAlert {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CpromClient client = new CpromClient(bceClientConfig);
        UpdateAlertRequest updateAlertRequest = new UpdateAlertRequest();
        updateAlertRequest.setAlertingRuleId("");
        updateAlertRequest.setInstanceId("");
        updateAlertRequest.setAlertName("");
        updateAlertRequest.setExpr("");
        updateAlertRequest.setCpromFor("");
        updateAlertRequest.setDescription("");
        updateAlertRequest.setNotifyRuleId("");
        updateAlertRequest.setSeverity("");
        updateAlertRequest.setEnable(false);
        updateAlertRequest.setLabels(new HashMap<>());
        updateAlertRequest.setAnnotations(new HashMap<>());
        try {
            client.updateAlert(updateAlertRequest);
        } catch (BceClientException e) {
            // 此处仅做打印展示，请谨慎对待异常处理，在工程项目中切勿直接忽略异常。
            System.out.println(e.getMessage());
        }
    }
}
