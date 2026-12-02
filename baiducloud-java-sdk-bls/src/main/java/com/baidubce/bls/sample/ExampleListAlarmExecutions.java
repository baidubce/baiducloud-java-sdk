package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.ListAlarmExecutionsRequest;
import com.baidubce.bls.models.ListAlarmExecutionsResponse;
import java.util.ArrayList;

public class ExampleListAlarmExecutions {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        ListAlarmExecutionsRequest listAlarmExecutionsRequest = new ListAlarmExecutionsRequest();
        listAlarmExecutionsRequest.setPolicyId("");
        listAlarmExecutionsRequest.setLogStoreName("");
        listAlarmExecutionsRequest.setState("");
        listAlarmExecutionsRequest.setNoticeStates(new ArrayList<>());
        listAlarmExecutionsRequest.setStartDateTime("");
        listAlarmExecutionsRequest.setEndDateTime("");
        listAlarmExecutionsRequest.setOrderBy("");
        listAlarmExecutionsRequest.setOrder("");
        listAlarmExecutionsRequest.setPageNo(0);
        listAlarmExecutionsRequest.setPageSize(0);
        try {
            ListAlarmExecutionsResponse response = client.listAlarmExecutions(listAlarmExecutionsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
