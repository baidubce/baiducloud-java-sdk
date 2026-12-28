package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ComparedExperimentRun {
    /**
     * 实验记录 ID。
     */
    private String id;

    /**
     * 实验记录名称。
     */
    private String name;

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
     * 评估结果。
     */
    private List<ExperimentEvaluatorScore> evaluationResults;

    /**
     * 链路 ID。
     */
    private String traceId;

    public ComparedExperimentRun setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public ComparedExperimentRun setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public ComparedExperimentRun setState(String state) {
        this.state = state;
        return this;
    }

    public String getState() {
        return this.state;
    }

    public ComparedExperimentRun setOutput(String output) {
        this.output = output;
        return this;
    }

    public String getOutput() {
        return this.output;
    }

    public ComparedExperimentRun setInputTokens(Long inputTokens) {
        this.inputTokens = inputTokens;
        return this;
    }

    public Long getInputTokens() {
        return this.inputTokens;
    }

    public ComparedExperimentRun setOutputTokens(Long outputTokens) {
        this.outputTokens = outputTokens;
        return this;
    }

    public Long getOutputTokens() {
        return this.outputTokens;
    }

    public ComparedExperimentRun setTtft(Double ttft) {
        this.ttft = ttft;
        return this;
    }

    public Double getTtft() {
        return this.ttft;
    }

    public ComparedExperimentRun setEvaluationNormalizedScore(Double evaluationNormalizedScore) {
        this.evaluationNormalizedScore = evaluationNormalizedScore;
        return this;
    }

    public Double getEvaluationNormalizedScore() {
        return this.evaluationNormalizedScore;
    }

    public ComparedExperimentRun setBeginTimestamp(Long beginTimestamp) {
        this.beginTimestamp = beginTimestamp;
        return this;
    }

    public Long getBeginTimestamp() {
        return this.beginTimestamp;
    }

    public ComparedExperimentRun setEndTimestamp(Long endTimestamp) {
        this.endTimestamp = endTimestamp;
        return this;
    }

    public Long getEndTimestamp() {
        return this.endTimestamp;
    }

    public ComparedExperimentRun setEvaluationResults(List<ExperimentEvaluatorScore> evaluationResults) {
        this.evaluationResults = evaluationResults;
        return this;
    }

    public List<ExperimentEvaluatorScore> getEvaluationResults() {
        return this.evaluationResults;
    }

    public ComparedExperimentRun setTraceId(String traceId) {
        this.traceId = traceId;
        return this;
    }

    public String getTraceId() {
        return this.traceId;
    }

    @Override
    public String toString() {
        return "ComparedExperimentRun{" + "id=" + id + "\n" + "name=" + name + "\n" + "state=" + state + "\n" + "output=" + output + "\n" + "inputTokens=" + inputTokens + "\n"
                + "outputTokens=" + outputTokens + "\n" + "ttft=" + ttft + "\n" + "evaluationNormalizedScore=" + evaluationNormalizedScore + "\n" + "beginTimestamp="
                + beginTimestamp + "\n" + "endTimestamp=" + endTimestamp + "\n" + "evaluationResults=" + evaluationResults + "\n" + "traceId=" + traceId + "\n" + "}";
    }

}