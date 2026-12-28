package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.ExportCompareExperimentResultsRequest;
import java.util.ArrayList;

public class ExampleExportCompareExperimentResults {
    public static void main(String[] args) {
        String endpoint = "Your Endpoint";
        BceClientConfiguration bceClientConfig = new BceClientConfiguration();
        bceClientConfig.setEndpoint(endpoint);

        // ==== AK/SK 鉴权 ====
        String ak = "Your Ak";
        String sk = "Your Sk";
        bceClientConfig.setCredentials(new DefaultBceCredentials(ak, sk));

        ApmClient client = new ApmClient(bceClientConfig);
        ExportCompareExperimentResultsRequest exportCompareExperimentResultsRequest = new ExportCompareExperimentResultsRequest();
        exportCompareExperimentResultsRequest.setBaseExperimentRunId("");
        exportCompareExperimentResultsRequest.setCompareExprimentRunIds(new ArrayList<>());
        exportCompareExperimentResultsRequest.setDatasetRecordId("");
        exportCompareExperimentResultsRequest.setState("");
        exportCompareExperimentResultsRequest.setEvaluationState("");
        exportCompareExperimentResultsRequest.setEvaluationResults(new ArrayList<>());
        exportCompareExperimentResultsRequest.setEvaluationResultsDelta(new ArrayList<>());
        exportCompareExperimentResultsRequest.setDatasetRecords(new ArrayList<>());
        exportCompareExperimentResultsRequest.setExportFormat("");
        exportCompareExperimentResultsRequest.setExportContents(new ArrayList<>());
        try {
            client.exportCompareExperimentResults(exportCompareExperimentResultsRequest);
        } catch (BceClientException e) {
            // 此处仅做打印展示，请谨慎对待异常处理，在工程项目中切勿直接忽略异常。
            System.out.println(e.getMessage());
        }
    }
}
