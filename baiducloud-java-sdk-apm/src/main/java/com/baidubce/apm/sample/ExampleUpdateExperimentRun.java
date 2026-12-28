package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.UpdateExperimentRunRequest;
import com.baidubce.apm.models.ExperimentRunStatisticsRequest;
import com.baidubce.apm.models.UpdateExperimentRunResponse;

public class ExampleUpdateExperimentRun {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        ExperimentRunStatisticsRequest statistics = new ExperimentRunStatisticsRequest();
        statistics.setSuccessResultCount(0L);
        statistics.setFailedResultCount(0L);
        statistics.setInputTokenCount(0L);
        statistics.setOutputTokenCount(0L);

        UpdateExperimentRunRequest updateExperimentRunRequest = new UpdateExperimentRunRequest();
        updateExperimentRunRequest.setId("");
        updateExperimentRunRequest.setState("");
        updateExperimentRunRequest.setReason("");
        updateExperimentRunRequest.setStatistics(statistics);
        try {
            UpdateExperimentRunResponse response = client.updateExperimentRun(updateExperimentRunRequest);
            System.out.println(response.toJsonString());
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
