package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.CreateExperimentStrategyRequest;
import com.baidubce.apm.models.CreateExperimentStrategyResponse;
import com.baidubce.apm.models.ExperimentStrategyEvaluationRequest;
import java.util.ArrayList;

public class ExampleCreateExperimentStrategy {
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

        CreateExperimentStrategyRequest createExperimentStrategyRequest = new CreateExperimentStrategyRequest();
        createExperimentStrategyRequest.setName("");
        createExperimentStrategyRequest.setDescription("");
        createExperimentStrategyRequest.setDatasetId("");
        createExperimentStrategyRequest.setEvaluation(evaluation);
        try {
            CreateExperimentStrategyResponse response = client.createExperimentStrategy(createExperimentStrategyRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
