package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.ListAlarmRecordRequest;
import com.baidubce.bls.models.ListAlarmRecordResponse;

public class ExampleListAlarmRecord {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        ListAlarmRecordRequest listAlarmRecordRequest = new ListAlarmRecordRequest();
        listAlarmRecordRequest.setPolicyNamePattern("");
        listAlarmRecordRequest.setPolicyIdPattern("");
        listAlarmRecordRequest.setLogStoreNamePattern("");
        listAlarmRecordRequest.setLevel("");
        listAlarmRecordRequest.setState("");
        listAlarmRecordRequest.setStartDateTime("");
        listAlarmRecordRequest.setEndDateTime("");
        listAlarmRecordRequest.setOrderBy("");
        listAlarmRecordRequest.setOrder("");
        listAlarmRecordRequest.setPageNo(0);
        listAlarmRecordRequest.setPageSize(0);
        try {
            ListAlarmRecordResponse response = client.listAlarmRecord(listAlarmRecordRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
