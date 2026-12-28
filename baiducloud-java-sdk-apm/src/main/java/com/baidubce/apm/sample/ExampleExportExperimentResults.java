package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.ExportExperimentResultsRequest;
import java.util.ArrayList;

public class ExampleExportExperimentResults {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        ExportExperimentResultsRequest exportExperimentResultsRequest = new ExportExperimentResultsRequest();
        exportExperimentResultsRequest.setExperimentRunId("");
        exportExperimentResultsRequest.setDatasetRecordId("");
        exportExperimentResultsRequest.setState("");
        exportExperimentResultsRequest.setEvaluationState("");
        exportExperimentResultsRequest.setEvaluationResults(new ArrayList<>());
        exportExperimentResultsRequest.setDatasetRecords(new ArrayList<>());
        exportExperimentResultsRequest.setExportFormat("");
        exportExperimentResultsRequest.setExportContents(new ArrayList<>());
        try {
            client.exportExperimentResults(exportExperimentResultsRequest);
        } catch (BceClientException e) {
            // 此处仅做打印展示，请谨慎对待异常处理，在工程项目中切勿直接忽略异常。
            System.out.println(e.getMessage());
        }
    }
}
