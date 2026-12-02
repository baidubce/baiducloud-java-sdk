package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.ListLogShipperRecordRequest;
import com.baidubce.bls.models.ListLogShipperRecordResponse;

public class ExampleListLogShipperRecord {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        ListLogShipperRecordRequest listLogShipperRecordRequest = new ListLogShipperRecordRequest();
        listLogShipperRecordRequest.setLogShipperID("");
        listLogShipperRecordRequest.setSinceHours(0);
        listLogShipperRecordRequest.setPageNo(0);
        listLogShipperRecordRequest.setPageSize(0);
        try {
            ListLogShipperRecordResponse response = client.listLogShipperRecord(listLogShipperRecordRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
