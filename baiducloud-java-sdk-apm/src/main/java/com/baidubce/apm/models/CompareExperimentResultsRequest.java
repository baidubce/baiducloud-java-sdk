package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CompareExperimentResultsRequest extends BaseBceRequest {

    /**
    * 基础实验记录ID。
    */
    private String baseExperimentRunId;

    /**
    * 对比实验记录 ID 列表，传入 1 到 4 个。各 ID 互不重复，且不能与基准实验相同。
    */
    private List<String> compareExprimentRunIds;

    /**
    * 按实验状态筛选，可选项为 SUCCESS - 成功 FAILED - 失败。
    */
    private String state;

    /**
    * 按评估状态筛选，可选项为 SUCCESS - 成功 FAILED - 失败。
    */
    private String evaluationState;

    /**
    * 按评估结果筛选。
    */
    private List<ExperimentScoreRange> evaluationResults;

    /**
    * 按基准分差进行筛选。
    */
    private List<ExperimentScoreDelta> evaluationResultsDelta;

    /**
    * 按数据集筛选。
    */
    private List<Filter> datasetRecords;

    /**
    * 页码，从1开始计数。
    */
    private Integer pageNo;

    /**
    * 每页数量，取值[1, 100]。
    */
    private Integer pageSize;

    /**
    * 数据集记录 ID，精确匹配。
    */
    private String datasetRecordId;

    public String getBaseExperimentRunId() {
        return baseExperimentRunId;
    }

    public CompareExperimentResultsRequest setBaseExperimentRunId(String baseExperimentRunId) {
        this.baseExperimentRunId = baseExperimentRunId;
        return this;
    }

    public List<String> getCompareExprimentRunIds() {
        return compareExprimentRunIds;
    }

    public CompareExperimentResultsRequest setCompareExprimentRunIds(List<String> compareExprimentRunIds) {
        this.compareExprimentRunIds = compareExprimentRunIds;
        return this;
    }

    public String getState() {
        return state;
    }

    public CompareExperimentResultsRequest setState(String state) {
        this.state = state;
        return this;
    }

    public String getEvaluationState() {
        return evaluationState;
    }

    public CompareExperimentResultsRequest setEvaluationState(String evaluationState) {
        this.evaluationState = evaluationState;
        return this;
    }

    public List<ExperimentScoreRange> getEvaluationResults() {
        return evaluationResults;
    }

    public CompareExperimentResultsRequest setEvaluationResults(List<ExperimentScoreRange> evaluationResults) {
        this.evaluationResults = evaluationResults;
        return this;
    }

    public List<ExperimentScoreDelta> getEvaluationResultsDelta() {
        return evaluationResultsDelta;
    }

    public CompareExperimentResultsRequest setEvaluationResultsDelta(List<ExperimentScoreDelta> evaluationResultsDelta) {
        this.evaluationResultsDelta = evaluationResultsDelta;
        return this;
    }

    public List<Filter> getDatasetRecords() {
        return datasetRecords;
    }

    public CompareExperimentResultsRequest setDatasetRecords(List<Filter> datasetRecords) {
        this.datasetRecords = datasetRecords;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public CompareExperimentResultsRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public CompareExperimentResultsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public String getDatasetRecordId() {
        return datasetRecordId;
    }

    public CompareExperimentResultsRequest setDatasetRecordId(String datasetRecordId) {
        this.datasetRecordId = datasetRecordId;
        return this;
    }

}
