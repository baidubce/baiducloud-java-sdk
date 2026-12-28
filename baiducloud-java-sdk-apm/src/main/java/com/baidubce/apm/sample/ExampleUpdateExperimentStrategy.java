package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.UpdateExperimentStrategyRequest;
import com.baidubce.apm.models.ExperimentStrategyEvaluationRequest;
import com.baidubce.apm.models.UpdateExperimentStrategyResponse;
import java.util.ArrayList;

public class ExampleUpdateExperimentStrategy {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        ExperimentStrategyEvaluationRequest evaluation = new ExperimentStrategyEvaluationRequest();
        evaluation.setEvaluators(new ArrayList<>());
        evaluation.setLlmApiId("");

        UpdateExperimentStrategyRequest updateExperimentStrategyRequest = new UpdateExperimentStrategyRequest();
        updateExperimentStrategyRequest.setId("");
        updateExperimentStrategyRequest.setName("");
        updateExperimentStrategyRequest.setDescription("");
        updateExperimentStrategyRequest.setDatasetId("");
        updateExperimentStrategyRequest.setEvaluation(evaluation);
        try {
            UpdateExperimentStrategyResponse response = client.updateExperimentStrategy(updateExperimentStrategyRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
