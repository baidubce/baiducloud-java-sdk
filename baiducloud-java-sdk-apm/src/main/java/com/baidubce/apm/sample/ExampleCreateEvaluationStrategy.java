package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.CreateEvaluationStrategyRequest;
import com.baidubce.apm.models.CreateEvaluationStrategyResponse;
import com.baidubce.apm.models.EvalDatasource;
import java.util.ArrayList;

public class ExampleCreateEvaluationStrategy {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        EvalDatasource datasource = new EvalDatasource();
        datasource.setGranule("");
        datasource.setSessionIdleTimeoutSeconds(0);
        datasource.setServices(new ArrayList<>());
        datasource.setFilter("");
        datasource.setFilterTarget("");

        CreateEvaluationStrategyRequest createEvaluationStrategyRequest = new CreateEvaluationStrategyRequest();
        createEvaluationStrategyRequest.setName("");
        createEvaluationStrategyRequest.setDescription("");
        createEvaluationStrategyRequest.setDatasource(datasource);
        createEvaluationStrategyRequest.setEvaluators(new ArrayList<>());
        try {
            CreateEvaluationStrategyResponse response = client.createEvaluationStrategy(createEvaluationStrategyRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
