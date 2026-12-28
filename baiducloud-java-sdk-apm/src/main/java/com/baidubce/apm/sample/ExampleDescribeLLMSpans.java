package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeLLMSpansRequest;
import com.baidubce.apm.models.DescribeLLMSpansResponse;
import java.util.ArrayList;

public class ExampleDescribeLLMSpans {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        DescribeLLMSpansRequest describeLLMSpansRequest = new DescribeLLMSpansRequest();
        describeLLMSpansRequest.setBeginDatetime("");
        describeLLMSpansRequest.setEndDatetime("");
        describeLLMSpansRequest.setParseLLMInputOutput(false);
        describeLLMSpansRequest.setFilters(new ArrayList<>());
        describeLLMSpansRequest.setOrderBy("");
        describeLLMSpansRequest.setOrder("");
        describeLLMSpansRequest.setMarker("");
        try {
            DescribeLLMSpansResponse response = client.describeLLMSpans(describeLLMSpansRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
