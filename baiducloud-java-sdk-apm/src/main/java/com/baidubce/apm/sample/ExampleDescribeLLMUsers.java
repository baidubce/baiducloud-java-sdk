package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeLLMUsersRequest;
import com.baidubce.apm.models.DescribeLLMUsersResponse;
import java.util.ArrayList;

public class ExampleDescribeLLMUsers {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeLLMUsersRequest describeLLMUsersRequest = new DescribeLLMUsersRequest();
        describeLLMUsersRequest.setBeginDatetime("");
        describeLLMUsersRequest.setEndDatetime("");
        describeLLMUsersRequest.setFilters(new ArrayList<>());
        describeLLMUsersRequest.setOrderBy("");
        describeLLMUsersRequest.setOrder("");
        describeLLMUsersRequest.setPageNo(0);
        describeLLMUsersRequest.setPageSize(0);
        try {
            DescribeLLMUsersResponse response = client.describeLLMUsers(describeLLMUsersRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
