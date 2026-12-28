package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.ApmExportAlarmPoliciesRequest;
import java.util.ArrayList;

public class ExampleApmExportAlarmPolicies {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        ApmExportAlarmPoliciesRequest apmExportAlarmPoliciesRequest = new ApmExportAlarmPoliciesRequest();
        apmExportAlarmPoliciesRequest.setPolicyName("");
        apmExportAlarmPoliciesRequest.setPolicyIds(new ArrayList<>());
        apmExportAlarmPoliciesRequest.setState("");
        apmExportAlarmPoliciesRequest.setLevel("");
        apmExportAlarmPoliciesRequest.setMetricKind("");
        apmExportAlarmPoliciesRequest.setScope("");
        apmExportAlarmPoliciesRequest.setNotifyId("");
        apmExportAlarmPoliciesRequest.setFormat("");
        try {
            client.apmExportAlarmPolicies(apmExportAlarmPoliciesRequest);
        } catch (BceClientException e) {
            // 此处仅做打印展示，请谨慎对待异常处理，在工程项目中切勿直接忽略异常。
            System.out.println(e.getMessage());
        }
    }
}
