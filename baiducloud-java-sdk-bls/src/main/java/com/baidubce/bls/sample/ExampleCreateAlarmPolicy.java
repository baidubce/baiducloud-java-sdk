package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.CreateAlarmPolicyRequest;
import com.baidubce.bls.models.Schedule;
import com.baidubce.bls.models.CreateAlarmPolicyResponse;
import java.util.ArrayList;

public class ExampleCreateAlarmPolicy {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        Schedule schedule = new Schedule();
        schedule.setIntervalMinute(0);
        schedule.setFixTimeMinute(0);
        schedule.setDayOfWeek(0);

        CreateAlarmPolicyRequest createAlarmPolicyRequest = new CreateAlarmPolicyRequest();
        createAlarmPolicyRequest.setName("");
        createAlarmPolicyRequest.setObjects(new ArrayList<>());
        createAlarmPolicyRequest.setTargets(new ArrayList<>());
        createAlarmPolicyRequest.setTriggerConditions(new ArrayList<>());
        createAlarmPolicyRequest.setGroups(new ArrayList<>());
        createAlarmPolicyRequest.setSchedule(schedule);
        createAlarmPolicyRequest.setPendingCount(0);
        createAlarmPolicyRequest.setRepeatIntervalMinute(0);
        createAlarmPolicyRequest.setRecoverWithoutNotice(false);
        createAlarmPolicyRequest.setState("");
        createAlarmPolicyRequest.setNoticeState("");
        createAlarmPolicyRequest.setNotices(new ArrayList<>());
        createAlarmPolicyRequest.setNoticeRawLogs(new ArrayList<>());
        try {
            CreateAlarmPolicyResponse response = client.createAlarmPolicy(createAlarmPolicyRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
