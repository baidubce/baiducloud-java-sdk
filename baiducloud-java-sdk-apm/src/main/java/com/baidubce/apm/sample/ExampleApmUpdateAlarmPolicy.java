package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.ApmUpdateAlarmPolicyRequest;
import com.baidubce.apm.models.AlarmRule;
import com.baidubce.apm.models.ApmUpdateAlarmPolicyResponse;
import com.baidubce.apm.models.AlarmTarget;
import java.util.ArrayList;

public class ExampleApmUpdateAlarmPolicy {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        AlarmTarget target = new AlarmTarget();
        target.setType("");
        target.setTags(new ArrayList<>());
        target.setServices(new ArrayList<>());

        AlarmRule rule = new AlarmRule();
        rule.setOperator("");
        rule.setRules(new ArrayList<>());
        rule.setMetric("");
        rule.setWindowInSeconds(0);
        rule.setAggregate("");
        rule.setDisplayValue(0.0f);
        rule.setDisplayUnit("");

        ApmUpdateAlarmPolicyRequest apmUpdateAlarmPolicyRequest = new ApmUpdateAlarmPolicyRequest();
        apmUpdateAlarmPolicyRequest.setId("");
        apmUpdateAlarmPolicyRequest.setName("");
        apmUpdateAlarmPolicyRequest.setTarget(target);
        apmUpdateAlarmPolicyRequest.setMetricKind("");
        apmUpdateAlarmPolicyRequest.setRule(rule);
        apmUpdateAlarmPolicyRequest.setFilters(new ArrayList<>());
        apmUpdateAlarmPolicyRequest.setPendingCount(0);
        apmUpdateAlarmPolicyRequest.setRenotifyIntervalInMinutes(0);
        apmUpdateAlarmPolicyRequest.setRenotifyCount(0);
        apmUpdateAlarmPolicyRequest.setNotifyRecovery(false);
        apmUpdateAlarmPolicyRequest.setOnMissingData("");
        apmUpdateAlarmPolicyRequest.setNoDataNotifyPendingIntervalInMinutes(0);
        apmUpdateAlarmPolicyRequest.setLevel("");
        apmUpdateAlarmPolicyRequest.setActions(new ArrayList<>());
        try {
            ApmUpdateAlarmPolicyResponse response = client.apmUpdateAlarmPolicy(apmUpdateAlarmPolicyRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
