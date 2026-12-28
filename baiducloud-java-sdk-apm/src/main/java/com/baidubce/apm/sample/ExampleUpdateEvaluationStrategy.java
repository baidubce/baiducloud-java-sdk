package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.UpdateEvaluationStrategyRequest;
import com.baidubce.apm.models.Datasource;
import com.baidubce.apm.models.UpdateEvaluationStrategyResponse;
import java.util.ArrayList;

public class ExampleUpdateEvaluationStrategy {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        Datasource datasource = new Datasource();
        datasource.setServices(new ArrayList<>());
        datasource.setFilter("");

        UpdateEvaluationStrategyRequest updateEvaluationStrategyRequest = new UpdateEvaluationStrategyRequest();
        updateEvaluationStrategyRequest.setId("");
        updateEvaluationStrategyRequest.setDatasource(datasource);
        try {
            UpdateEvaluationStrategyResponse response = client.updateEvaluationStrategy(updateEvaluationStrategyRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
