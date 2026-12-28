package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeLLMTracesRequest;
import com.baidubce.apm.models.DescribeLLMTracesResponse;
import java.util.ArrayList;

public class ExampleDescribeLLMTraces {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeLLMTracesRequest describeLLMTracesRequest = new DescribeLLMTracesRequest();
        describeLLMTracesRequest.setBeginDatetime("");
        describeLLMTracesRequest.setEndDatetime("");
        describeLLMTracesRequest.setFilters(new ArrayList<>());
        describeLLMTracesRequest.setOrderBy("");
        describeLLMTracesRequest.setOrder("");
        describeLLMTracesRequest.setPageNo(0);
        describeLLMTracesRequest.setPageSize(0);
        try {
            DescribeLLMTracesResponse response = client.describeLLMTraces(describeLLMTracesRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
