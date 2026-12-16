package com.baidubce.mongodb.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.mongodb.MongodbClient;
import com.baidubce.mongodb.models.QueryParameterTemplateApplicationRecordsRequest;
import com.baidubce.mongodb.models.QueryParameterTemplateApplicationRecordsResponse;

public class ExampleQueryParameterTemplateApplicationRecords {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        MongodbClient client = new MongodbClient(bceClientConfig);
        QueryParameterTemplateApplicationRecordsRequest queryParameterTemplateApplicationRecordsRequest = new QueryParameterTemplateApplicationRecordsRequest();
        queryParameterTemplateApplicationRecordsRequest.setTemplateId("");
        queryParameterTemplateApplicationRecordsRequest.setPageNo(0);
        queryParameterTemplateApplicationRecordsRequest.setPageSize(0);
        try {
            QueryParameterTemplateApplicationRecordsResponse response = client.queryParameterTemplateApplicationRecords(queryParameterTemplateApplicationRecordsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
