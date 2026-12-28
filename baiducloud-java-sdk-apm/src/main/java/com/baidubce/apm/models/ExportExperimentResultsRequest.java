package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExportExperimentResultsRequest extends BaseBceRequest {

    /**
    * 实验记录 ID。
    */
    private String experimentRunId;

    /**
    * 数据集记录 ID，精确匹配。
    */
    private String datasetRecordId;

    /**
    * 实验执行状态，SUCCESS / FAILED。
    */
    private String state;

    /**
    * 评估状态，SUCCESS / FAILED。
    */
    private String evaluationState;

    /**
    * 按评估得分筛选。多个条件需同时满足。
    */
    private List<ExperimentScoreRange> evaluationResults;

    /**
    * 按数据集字段筛选。多个条件需同时满足。
    */
    private List<Filter> datasetRecords;

    /**
    * 下载文件格式。支持 CSV 和 JSONL，区分大小写。
    */
    private String exportFormat;

    /**
    * 按需选取 DATASET、EXPERIMENT_INPUT_OUTPUT、EVALUATION_RESULTS，依次为数据集、实验输入输出、评估结果。请勿重复，省略时导出全部。
    */
    private List<String> exportContents;

    public String getExperimentRunId() {
        return experimentRunId;
    }

    public ExportExperimentResultsRequest setExperimentRunId(String experimentRunId) {
        this.experimentRunId = experimentRunId;
        return this;
    }

    public String getDatasetRecordId() {
        return datasetRecordId;
    }

    public ExportExperimentResultsRequest setDatasetRecordId(String datasetRecordId) {
        this.datasetRecordId = datasetRecordId;
        return this;
    }

    public String getState() {
        return state;
    }

    public ExportExperimentResultsRequest setState(String state) {
        this.state = state;
        return this;
    }

    public String getEvaluationState() {
        return evaluationState;
    }

    public ExportExperimentResultsRequest setEvaluationState(String evaluationState) {
        this.evaluationState = evaluationState;
        return this;
    }

    public List<ExperimentScoreRange> getEvaluationResults() {
        return evaluationResults;
    }

    public ExportExperimentResultsRequest setEvaluationResults(List<ExperimentScoreRange> evaluationResults) {
        this.evaluationResults = evaluationResults;
        return this;
    }

    public List<Filter> getDatasetRecords() {
        return datasetRecords;
    }

    public ExportExperimentResultsRequest setDatasetRecords(List<Filter> datasetRecords) {
        this.datasetRecords = datasetRecords;
        return this;
    }

    public String getExportFormat() {
        return exportFormat;
    }

    public ExportExperimentResultsRequest setExportFormat(String exportFormat) {
        this.exportFormat = exportFormat;
        return this;
    }

    public List<String> getExportContents() {
        return exportContents;
    }

    public ExportExperimentResultsRequest setExportContents(List<String> exportContents) {
        this.exportContents = exportContents;
        return this;
    }

}
