package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.CreateEvaluationRunRequest;
import com.baidubce.apm.models.EvalRunStrategy;
import com.baidubce.apm.models.CreateEvaluationRunResponse;

public class ExampleCreateEvaluationRun {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        EvalRunStrategy runStrategy = new EvalRunStrategy();
        runStrategy.setMode("");
        runStrategy.setSampleRate(0.0);
        runStrategy.setTotalSampleCount(0);
        runStrategy.setSampleCount(0);
        runStrategy.setSamplePeriodSeconds(0);
        runStrategy.setBeginTimestamp("");
        runStrategy.setEndTimestamp("");

        CreateEvaluationRunRequest createEvaluationRunRequest = new CreateEvaluationRunRequest();
        createEvaluationRunRequest.setName("");
        createEvaluationRunRequest.setEvaluationStrategyId("");
        createEvaluationRunRequest.setLlmApiId("");
        createEvaluationRunRequest.setRunStrategy(runStrategy);
        try {
            CreateEvaluationRunResponse response = client.createEvaluationRun(createEvaluationRunRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
