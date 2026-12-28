package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExperimentResult {
    /**
     * datasetRecord
     */
    private ExperimentDatasetRecord datasetRecord;

    /**
     * 实验状态，可选项为 SUCCESS - 成功 FAILED - 失败。
     */
    private String state;

    /**
     * 实验输出。
     */
    private String output;

    /**
     * 输入token数。
     */
    private Long inputTokens;

    /**
     * 输出token数。
     */
    private Long outputTokens;

    /**
     * 大模型TTFT，单位为秒。
     */
    private Double ttft;

    /**
     * 总归一化得分。
     */
    private Double evaluationNormalizedScore;

    /**
     * 开始时间，Unix 毫秒时间戳。
     */
    private Long beginTimestamp;

    /**
     * 结束时间，Unix 毫秒时间戳。
     */
    private Long endTimestamp;

    /**
     * traceId。
     */
    private String traceId;

    /**
     * 评估结果。
     */
    private List<ExperimentEvaluatorScore> evaluationResults;

    public ExperimentResult setDatasetRecord(ExperimentDatasetRecord datasetRecord) {
        this.datasetRecord = datasetRecord;
        return this;
    }

    public ExperimentDatasetRecord getDatasetRecord() {
        return this.datasetRecord;
    }

    public ExperimentResult setState(String state) {
        this.state = state;
        return this;
    }

    public String getState() {
        return this.state;
    }

    public ExperimentResult setOutput(String output) {
        this.output = output;
        return this;
    }

    public String getOutput() {
        return this.output;
    }

    public ExperimentResult setInputTokens(Long inputTokens) {
        this.inputTokens = inputTokens;
        return this;
    }

    public Long getInputTokens() {
        return this.inputTokens;
    }

    public ExperimentResult setOutputTokens(Long outputTokens) {
        this.outputTokens = outputTokens;
        return this;
    }

    public Long getOutputTokens() {
        return this.outputTokens;
    }

    public ExperimentResult setTtft(Double ttft) {
        this.ttft = ttft;
        return this;
    }

    public Double getTtft() {
        return this.ttft;
    }

    public ExperimentResult setEvaluationNormalizedScore(Double evaluationNormalizedScore) {
        this.evaluationNormalizedScore = evaluationNormalizedScore;
        return this;
    }

    public Double getEvaluationNormalizedScore() {
        return this.evaluationNormalizedScore;
    }

    public ExperimentResult setBeginTimestamp(Long beginTimestamp) {
        this.beginTimestamp = beginTimestamp;
        return this;
    }

    public Long getBeginTimestamp() {
        return this.beginTimestamp;
    }

    public ExperimentResult setEndTimestamp(Long endTimestamp) {
        this.endTimestamp = endTimestamp;
        return this;
    }

    public Long getEndTimestamp() {
        return this.endTimestamp;
    }

    public ExperimentResult setTraceId(String traceId) {
        this.traceId = traceId;
        return this;
    }

    public String getTraceId() {
        return this.traceId;
    }

    public ExperimentResult setEvaluationResults(List<ExperimentEvaluatorScore> evaluationResults) {
        this.evaluationResults = evaluationResults;
        return this;
    }

    public List<ExperimentEvaluatorScore> getEvaluationResults() {
        return this.evaluationResults;
    }

    @Override
    public String toString() {
        return "ExperimentResult{" + "datasetRecord=" + datasetRecord + "\n" + "state=" + state + "\n" + "output=" + output + "\n" + "inputTokens=" + inputTokens + "\n"
                + "outputTokens=" + outputTokens + "\n" + "ttft=" + ttft + "\n" + "evaluationNormalizedScore=" + evaluationNormalizedScore + "\n" + "beginTimestamp="
                + beginTimestamp + "\n" + "endTimestamp=" + endTimestamp + "\n" + "traceId=" + traceId + "\n" + "evaluationResults=" + evaluationResults + "\n" + "}";
    }

}