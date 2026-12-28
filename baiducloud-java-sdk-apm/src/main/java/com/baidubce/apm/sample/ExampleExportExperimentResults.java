package com.baidubce.apm.sample;

import com.baidubce.BceClientConfiguration;
import com.baidubce.BceClientException;
import com.baidubce.auth.DefaultBceCredentials;
import com.baidubce.apm.ApmClient;
import com.baidubce.apm.models.ExportExperimentResultsRequest;
import com.baidubce.apm.models.ExportExperimentResultsResponse;
import java.util.ArrayList;
import java.io.InputStream;
import java.io.IOException;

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
            ExportExperimentResultsResponse response = client.exportExperimentResults(exportExperimentResultsRequest);
            // 读取响应流数据
            try (InputStream stream = response.getObjectContent()) {
                byte[] buffer = new byte[4096];
                int bytesRead;
                while ((bytesRead = stream.read(buffer)) != -1) {
                    // 处理读取到的数据，此处仅做示例
                    System.out.write(buffer, 0, bytesRead);
                }
            } catch (IOException e) {
                System.out.println("读取响应流失败: " + e.getMessage());
            }
        } catch (BceClientException e) {
            System.out.println(e.getMessage());
        }
    }
}
