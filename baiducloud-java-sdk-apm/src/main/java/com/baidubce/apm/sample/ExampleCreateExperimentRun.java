package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.CreateExperimentRunRequest;
import com.baidubce.apm.models.ExperimentAgent;
import com.baidubce.apm.models.ExperimentModelParameters;
import com.baidubce.apm.models.ExperimentTarget;
import com.baidubce.apm.models.ExperimentLLM;
import com.baidubce.apm.models.CreateExperimentRunResponse;
import java.util.ArrayList;

public class ExampleCreateExperimentRun {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        ExperimentTarget target = new ExperimentTarget();
        ExperimentAgent agent = new ExperimentAgent();
        agent.setId("");
        agent.setMethod("");
        agent.setHeaders(null);
        agent.setBody("");

        target.setAgent(agent);
        ExperimentLLM llm = new ExperimentLLM();
        llm.setId("");
        ExperimentModelParameters modelParameters = new ExperimentModelParameters();
        modelParameters.setTemperature(0.0);
        modelParameters.setTopP(0.0);
        modelParameters.setPresencePenalty(0.0);
        modelParameters.setFrequencyPenalty(0.0);
        modelParameters.setMaxTokens(0);
        modelParameters.setTopK(0);
        modelParameters.setStopSequences(new ArrayList<>());

        llm.setModelParameters(modelParameters);
        llm.setPromptTemplate(new ArrayList<>());

        target.setLlm(llm);

        CreateExperimentRunRequest createExperimentRunRequest = new CreateExperimentRunRequest();
        createExperimentRunRequest.setExperimentStrategyId("");
        createExperimentRunRequest.setName("");
        createExperimentRunRequest.setExecuteType("");
        createExperimentRunRequest.setTarget(target);
        try {
            CreateExperimentRunResponse response = client.createExperimentRun(createExperimentRunRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
