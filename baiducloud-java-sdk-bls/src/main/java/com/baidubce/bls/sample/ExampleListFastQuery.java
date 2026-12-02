package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.ListFastQueryRequest;
import com.baidubce.bls.models.ListFastQueryResponse;

public class ExampleListFastQuery {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        ListFastQueryRequest listFastQueryRequest = new ListFastQueryRequest();
        listFastQueryRequest.setProject("");
        listFastQueryRequest.setLogStoreName("");
        listFastQueryRequest.setNamePattern("");
        listFastQueryRequest.setLogStoreType("");
        listFastQueryRequest.setOrder("");
        listFastQueryRequest.setOrderBy("");
        listFastQueryRequest.setPageNo(0);
        listFastQueryRequest.setPageSize(0);
        try {
            ListFastQueryResponse response = client.listFastQuery(listFastQueryRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
