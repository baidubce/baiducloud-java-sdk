package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.ApmCreateAlarmPolicyRequest;
import com.baidubce.apm.models.ApmCreateAlarmPolicyResponse;
import com.baidubce.apm.models.AlarmRule;
import com.baidubce.apm.models.AlarmTarget;
import java.util.ArrayList;

public class ExampleApmCreateAlarmPolicy {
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

        ApmCreateAlarmPolicyRequest apmCreateAlarmPolicyRequest = new ApmCreateAlarmPolicyRequest();
        apmCreateAlarmPolicyRequest.setName("");
        apmCreateAlarmPolicyRequest.setState("");
        apmCreateAlarmPolicyRequest.setTarget(target);
        apmCreateAlarmPolicyRequest.setMetricKind("");
        apmCreateAlarmPolicyRequest.setRule(rule);
        apmCreateAlarmPolicyRequest.setFilters(new ArrayList<>());
        apmCreateAlarmPolicyRequest.setPendingCount(0);
        apmCreateAlarmPolicyRequest.setRenotifyIntervalInMinutes(0);
        apmCreateAlarmPolicyRequest.setRenotifyCount(0);
        apmCreateAlarmPolicyRequest.setNotifyRecovery(false);
        apmCreateAlarmPolicyRequest.setOnMissingData("");
        apmCreateAlarmPolicyRequest.setNoDataNotifyPendingIntervalInMinutes(0);
        apmCreateAlarmPolicyRequest.setLevel("");
        apmCreateAlarmPolicyRequest.setActions(new ArrayList<>());
        try {
            ApmCreateAlarmPolicyResponse response = client.apmCreateAlarmPolicy(apmCreateAlarmPolicyRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
