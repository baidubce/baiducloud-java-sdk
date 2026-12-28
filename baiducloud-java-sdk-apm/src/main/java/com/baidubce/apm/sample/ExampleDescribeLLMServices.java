package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.DescribeLLMServicesRequest;
import com.baidubce.apm.models.DescribeLLMServicesResponse;
import com.baidubce.apm.models.Tag;

public class ExampleDescribeLLMServices {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        Tag tag = new Tag();
        tag.setKey("");
        tag.setValue("");

        DescribeLLMServicesRequest describeLLMServicesRequest = new DescribeLLMServicesRequest();
        describeLLMServicesRequest.setBeginDatetime("");
        describeLLMServicesRequest.setEndDatetime("");
        describeLLMServicesRequest.setServiceName("");
        describeLLMServicesRequest.setServiceId("");
        describeLLMServicesRequest.setEnv("");
        describeLLMServicesRequest.setTag(tag);
        describeLLMServicesRequest.setOrderBy("");
        describeLLMServicesRequest.setOrder("");
        try {
            DescribeLLMServicesResponse response = client.describeLLMServices(describeLLMServicesRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
