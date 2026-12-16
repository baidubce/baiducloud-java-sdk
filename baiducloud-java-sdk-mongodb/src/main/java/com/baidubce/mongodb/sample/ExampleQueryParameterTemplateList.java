package com.baidubce.mongodb.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.mongodb.MongodbClient;
import com.baidubce.mongodb.models.QueryParameterTemplateListRequest;
import com.baidubce.mongodb.models.QueryParameterTemplateListResponse;

public class ExampleQueryParameterTemplateList {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        MongodbClient client = new MongodbClient(bceClientConfig);
        QueryParameterTemplateListRequest queryParameterTemplateListRequest = new QueryParameterTemplateListRequest();
        queryParameterTemplateListRequest.setType("");
        queryParameterTemplateListRequest.setClusterType("");
        queryParameterTemplateListRequest.setEngineVersion("");
        try {
            QueryParameterTemplateListResponse response = client.queryParameterTemplateList(queryParameterTemplateListRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
