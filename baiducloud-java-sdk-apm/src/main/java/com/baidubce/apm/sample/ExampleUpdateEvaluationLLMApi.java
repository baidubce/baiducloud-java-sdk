package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.UpdateEvaluationLLMApiRequest;
import com.baidubce.apm.models.UpdateEvaluationLLMApiResponse;

public class ExampleUpdateEvaluationLLMApi {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        UpdateEvaluationLLMApiRequest updateEvaluationLLMApiRequest = new UpdateEvaluationLLMApiRequest();
        updateEvaluationLLMApiRequest.setId("");
        updateEvaluationLLMApiRequest.setName("");
        updateEvaluationLLMApiRequest.setDescription("");
        updateEvaluationLLMApiRequest.setProtocol("");
        updateEvaluationLLMApiRequest.setEndpoint("");
        updateEvaluationLLMApiRequest.setApiKey("");
        updateEvaluationLLMApiRequest.setModelName("");
        updateEvaluationLLMApiRequest.setTimeoutSeconds(0.0);
        updateEvaluationLLMApiRequest.setMaxPromptTokenCount(0);
        updateEvaluationLLMApiRequest.setMaxCompletionTokenCount(0);
        try {
            UpdateEvaluationLLMApiResponse response = client.updateEvaluationLLMApi(updateEvaluationLLMApiRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
