package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExportCompareExperimentResultsRequest extends BaseBceRequest {

    /**
    * 基准实验记录 ID。
    */
    private String baseExperimentRunId;

    /**
    * 对比实验记录 ID 列表，传入 1 到 4 个。各 ID 互不重复，且不能与基准实验相同。
    */
    private List<String> compareExprimentRunIds;

    /**
    * 数据集记录 ID，精确匹配。
    */
    private String datasetRecordId;

    /**
    * 基准实验执行状态，SUCCESS / FAILED。
    */
    private String state;

    /**
    * 基准实验评估状态，SUCCESS / FAILED。
    */
    private String evaluationState;

    /**
    * 基准实验评估得分筛选。多个条件需同时满足。
    */
    private List<ExperimentScoreRange> evaluationResults;

    /**
    * 数值型归一化分差筛选。至少一个对比实验同时满足全部分差条件，整条对比结果才命中。
    */
    private List<ExperimentScoreDelta> evaluationResultsDelta;

    /**
    * 按基准实验的数据集字段筛选。多个条件需同时满足。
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

    public String getBaseExperimentRunId() {
        return baseExperimentRunId;
    }

    public ExportCompareExperimentResultsRequest setBaseExperimentRunId(String baseExperimentRunId) {
        this.baseExperimentRunId = baseExperimentRunId;
        return this;
    }

    public List<String> getCompareExprimentRunIds() {
        return compareExprimentRunIds;
    }

    public ExportCompareExperimentResultsRequest setCompareExprimentRunIds(List<String> compareExprimentRunIds) {
        this.compareExprimentRunIds = compareExprimentRunIds;
        return this;
    }

    public String getDatasetRecordId() {
        return datasetRecordId;
    }

    public ExportCompareExperimentResultsRequest setDatasetRecordId(String datasetRecordId) {
        this.datasetRecordId = datasetRecordId;
        return this;
    }

    public String getState() {
        return state;
    }

    public ExportCompareExperimentResultsRequest setState(String state) {
        this.state = state;
        return this;
    }

    public String getEvaluationState() {
        return evaluationState;
    }

    public ExportCompareExperimentResultsRequest setEvaluationState(String evaluationState) {
        this.evaluationState = evaluationState;
        return this;
    }

    public List<ExperimentScoreRange> getEvaluationResults() {
        return evaluationResults;
    }

    public ExportCompareExperimentResultsRequest setEvaluationResults(List<ExperimentScoreRange> evaluationResults) {
        this.evaluationResults = evaluationResults;
        return this;
    }

    public List<ExperimentScoreDelta> getEvaluationResultsDelta() {
        return evaluationResultsDelta;
    }

    public ExportCompareExperimentResultsRequest setEvaluationResultsDelta(List<ExperimentScoreDelta> evaluationResultsDelta) {
        this.evaluationResultsDelta = evaluationResultsDelta;
        return this;
    }

    public List<Filter> getDatasetRecords() {
        return datasetRecords;
    }

    public ExportCompareExperimentResultsRequest setDatasetRecords(List<Filter> datasetRecords) {
        this.datasetRecords = datasetRecords;
        return this;
    }

    public String getExportFormat() {
        return exportFormat;
    }

    public ExportCompareExperimentResultsRequest setExportFormat(String exportFormat) {
        this.exportFormat = exportFormat;
        return this;
    }

    public List<String> getExportContents() {
        return exportContents;
    }

    public ExportCompareExperimentResultsRequest setExportContents(List<String> exportContents) {
        this.exportContents = exportContents;
        return this;
    }

}
