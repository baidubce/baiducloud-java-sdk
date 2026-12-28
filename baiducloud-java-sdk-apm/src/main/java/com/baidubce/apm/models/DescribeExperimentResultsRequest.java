package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeExperimentResultsRequest extends BaseBceRequest {

    /**
    * 实验记录ID。
    */
    private String experimentRunId;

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
    * 按数据集筛选。
    */
    private List<Filter> datasetRecords;

    /**
    * 翻页游标，首次请求可省略，后续请求原样传入上一页的 nextMarker。
    */
    private String marker;

    /**
    * 数据集记录 ID，精确匹配。
    */
    private String datasetRecordId;

    public String getExperimentRunId() {
        return experimentRunId;
    }

    public DescribeExperimentResultsRequest setExperimentRunId(String experimentRunId) {
        this.experimentRunId = experimentRunId;
        return this;
    }

    public String getState() {
        return state;
    }

    public DescribeExperimentResultsRequest setState(String state) {
        this.state = state;
        return this;
    }

    public String getEvaluationState() {
        return evaluationState;
    }

    public DescribeExperimentResultsRequest setEvaluationState(String evaluationState) {
        this.evaluationState = evaluationState;
        return this;
    }

    public List<ExperimentScoreRange> getEvaluationResults() {
        return evaluationResults;
    }

    public DescribeExperimentResultsRequest setEvaluationResults(List<ExperimentScoreRange> evaluationResults) {
        this.evaluationResults = evaluationResults;
        return this;
    }

    public List<Filter> getDatasetRecords() {
        return datasetRecords;
    }

    public DescribeExperimentResultsRequest setDatasetRecords(List<Filter> datasetRecords) {
        this.datasetRecords = datasetRecords;
        return this;
    }

    public String getMarker() {
        return marker;
    }

    public DescribeExperimentResultsRequest setMarker(String marker) {
        this.marker = marker;
        return this;
    }

    public String getDatasetRecordId() {
        return datasetRecordId;
    }

    public DescribeExperimentResultsRequest setDatasetRecordId(String datasetRecordId) {
        this.datasetRecordId = datasetRecordId;
        return this;
    }

}
