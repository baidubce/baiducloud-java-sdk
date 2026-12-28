package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeLLMSessionsRequest;
import com.baidubce.apm.models.DescribeLLMSessionsResponse;
import java.util.ArrayList;

public class ExampleDescribeLLMSessions {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeLLMSessionsRequest describeLLMSessionsRequest = new DescribeLLMSessionsRequest();
        describeLLMSessionsRequest.setBeginDatetime("");
        describeLLMSessionsRequest.setEndDatetime("");
        describeLLMSessionsRequest.setFilters(new ArrayList<>());
        describeLLMSessionsRequest.setOrderBy("");
        describeLLMSessionsRequest.setOrder("");
        describeLLMSessionsRequest.setPageNo(0);
        describeLLMSessionsRequest.setPageSize(0);
        try {
            DescribeLLMSessionsResponse response = client.describeLLMSessions(describeLLMSessionsRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
