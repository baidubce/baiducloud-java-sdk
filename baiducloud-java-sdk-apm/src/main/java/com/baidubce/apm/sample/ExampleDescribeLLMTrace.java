package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeLLMTraceRequest;
import com.baidubce.apm.models.DescribeLLMTraceResponse;
import java.util.ArrayList;

public class ExampleDescribeLLMTrace {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeLLMTraceRequest describeLLMTraceRequest = new DescribeLLMTraceRequest();
        describeLLMTraceRequest.setBeginDatetime("");
        describeLLMTraceRequest.setEndDatetime("");
        describeLLMTraceRequest.setTraceId("");
        describeLLMTraceRequest.setFilters(new ArrayList<>());
        describeLLMTraceRequest.setReturnHeight(false);
        try {
            DescribeLLMTraceResponse response = client.describeLLMTrace(describeLLMTraceRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
