package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.ListLogShipperRequest;
import com.baidubce.bls.models.ListLogShipperResponse;

public class ExampleListLogShipper {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        ListLogShipperRequest listLogShipperRequest = new ListLogShipperRequest();
        listLogShipperRequest.setLogShipperID("");
        listLogShipperRequest.setLogShipperName("");
        listLogShipperRequest.setProject("");
        listLogShipperRequest.setLogStoreName("");
        listLogShipperRequest.setDestType("");
        listLogShipperRequest.setStatus("");
        listLogShipperRequest.setOrderBy("");
        listLogShipperRequest.setOrder("");
        listLogShipperRequest.setPageNo(0);
        listLogShipperRequest.setPageSize(0);
        try {
            ListLogShipperResponse response = client.listLogShipper(listLogShipperRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
