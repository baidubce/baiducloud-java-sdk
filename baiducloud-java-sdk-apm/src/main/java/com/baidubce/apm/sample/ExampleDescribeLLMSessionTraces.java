package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeLLMSessionTracesRequest;
import com.baidubce.apm.models.DescribeLLMSessionTracesResponse;

public class ExampleDescribeLLMSessionTraces {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeLLMSessionTracesRequest describeLLMSessionTracesRequest = new DescribeLLMSessionTracesRequest();
        describeLLMSessionTracesRequest.setBeginDatetime("");
        describeLLMSessionTracesRequest.setEndDatetime("");
        describeLLMSessionTracesRequest.setSessionID("");
        describeLLMSessionTracesRequest.setMarker("");
        try {
            DescribeLLMSessionTracesResponse response = client.describeLLMSessionTraces(describeLLMSessionTracesRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
