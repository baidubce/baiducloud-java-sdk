package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.ValidateEvaluationLLMApiRequest;
import com.baidubce.apm.models.ValidateEvaluationLLMApiResponse;

public class ExampleValidateEvaluationLLMApi {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        ValidateEvaluationLLMApiRequest validateEvaluationLLMApiRequest = new ValidateEvaluationLLMApiRequest();
        validateEvaluationLLMApiRequest.setProtocol("");
        validateEvaluationLLMApiRequest.setEndpoint("");
        validateEvaluationLLMApiRequest.setApiKey("");
        validateEvaluationLLMApiRequest.setModelName("");
        validateEvaluationLLMApiRequest.setTimeoutSeconds(0.0);
        try {
            ValidateEvaluationLLMApiResponse response = client.validateEvaluationLLMApi(validateEvaluationLLMApiRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
