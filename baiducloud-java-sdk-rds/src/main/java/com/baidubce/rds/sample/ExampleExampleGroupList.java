package com.baidubce.rds.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.rds.RdsClient;
import com.baidubce.rds.models.ExampleGroupListRequest;
import com.baidubce.rds.models.ExampleGroupListResponse;

public class ExampleExampleGroupList {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        RdsClient client = new RdsClient(bceClientConfig);
        ExampleGroupListRequest exampleGroupListRequest = new ExampleGroupListRequest();
        exampleGroupListRequest.setManner("");
        exampleGroupListRequest.setOrder("");
        exampleGroupListRequest.setOrderBy("");
        exampleGroupListRequest.setPageNo(0);
        exampleGroupListRequest.setPageSize(0);
        exampleGroupListRequest.setFilterMapStr("");
        exampleGroupListRequest.setDaysToExpiration("");
        try {
            ExampleGroupListResponse response = client.exampleGroupList(exampleGroupListRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
