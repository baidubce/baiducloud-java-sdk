package com.baidubce.bls.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.bls.BlsClient;
import com.baidubce.bls.models.ListLogStoreViewRequest;
import com.baidubce.bls.models.ListLogStoreViewResponse;

public class ExampleListLogStoreView {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        BlsClient client = new BlsClient(bceClientConfig);
        ListLogStoreViewRequest listLogStoreViewRequest = new ListLogStoreViewRequest();
        listLogStoreViewRequest.setProject("");
        listLogStoreViewRequest.setName("");
        listLogStoreViewRequest.setOrder("");
        listLogStoreViewRequest.setOrderBy("");
        listLogStoreViewRequest.setPageNo(0);
        listLogStoreViewRequest.setPageSize(0);
        try {
            ListLogStoreViewResponse response = client.listLogStoreView(listLogStoreViewRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
