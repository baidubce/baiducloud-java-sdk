package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.CreateEvaluationLLMApiRequest;
import com.baidubce.apm.models.CreateEvaluationLLMApiResponse;

public class ExampleCreateEvaluationLLMApi {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        CreateEvaluationLLMApiRequest createEvaluationLLMApiRequest = new CreateEvaluationLLMApiRequest();
        createEvaluationLLMApiRequest.setName("");
        createEvaluationLLMApiRequest.setDescription("");
        createEvaluationLLMApiRequest.setProtocol("");
        createEvaluationLLMApiRequest.setEndpoint("");
        createEvaluationLLMApiRequest.setApiKey("");
        createEvaluationLLMApiRequest.setModelName("");
        createEvaluationLLMApiRequest.setTimeoutSeconds(0.0);
        createEvaluationLLMApiRequest.setMaxPromptTokenCount(0);
        createEvaluationLLMApiRequest.setMaxCompletionTokenCount(0);
        try {
            CreateEvaluationLLMApiResponse response = client.createEvaluationLLMApi(createEvaluationLLMApiRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
