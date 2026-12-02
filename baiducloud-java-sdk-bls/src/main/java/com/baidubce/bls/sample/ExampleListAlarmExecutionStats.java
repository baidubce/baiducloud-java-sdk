package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.ListAlarmExecutionStatsRequest;
import com.baidubce.bls.models.ListAlarmExecutionStatsResponse;
import java.util.ArrayList;

public class ExampleListAlarmExecutionStats {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        ListAlarmExecutionStatsRequest listAlarmExecutionStatsRequest = new ListAlarmExecutionStatsRequest();
        listAlarmExecutionStatsRequest.setPolicyId("");
        listAlarmExecutionStatsRequest.setPolicyName("");
        listAlarmExecutionStatsRequest.setLogStoreName("");
        listAlarmExecutionStatsRequest.setStates(new ArrayList<>());
        listAlarmExecutionStatsRequest.setStartDateTime("");
        listAlarmExecutionStatsRequest.setEndDateTime("");
        listAlarmExecutionStatsRequest.setOrderBy("");
        listAlarmExecutionStatsRequest.setOrder("");
        listAlarmExecutionStatsRequest.setPageNo(0);
        listAlarmExecutionStatsRequest.setPageSize(0);
        try {
            ListAlarmExecutionStatsResponse response = client.listAlarmExecutionStats(listAlarmExecutionStatsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
