package com.baidubce.cce.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.cce.CceClient;
import com.baidubce.cce.models.ListClustersRequest;
import com.baidubce.cce.models.ListClustersResponse;

public class ExampleListClusters {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        CceClient client = new CceClient(bceClientConfig);
        ListClustersRequest listClustersRequest = new ListClustersRequest();
        listClustersRequest.setKeywordType("");
        listClustersRequest.setKeyword("");
        listClustersRequest.setOrderBy("");
        listClustersRequest.setOrder("");
        listClustersRequest.setPageNo(0);
        listClustersRequest.setPageSize(0);
        try {
            ListClustersResponse response = client.listClusters(listClustersRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
