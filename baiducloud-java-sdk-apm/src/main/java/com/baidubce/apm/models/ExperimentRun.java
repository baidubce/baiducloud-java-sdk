package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExperimentRun {
    /**
     * 实验记录 ID。
     */
    private String id;

    /**
     * 实验记录名称。
     */
    private String name;

    /**
     * 创建时间，使用 UTC 时间。
     */
    private String createdTimestamp;

    /**
     * 最近更新时间，使用 UTC 时间。
     */
    private String updatedTimestamp;

    /**
     * 结束时间，UTC时间。
     */
    private String completedTimestamp;

    /**
     * 执行状态，可选项为 PENDING - 待运行 RUNNING - 运行中 COMPLETED - 已完成 FAILED - 失败 CANCELED - 已取消。
     */
    private String state;

    /**
     * 处于当前状态的原因。
     */
    private String reason;

    /**
     * experimentStrategy
     */
    private ExperimentRunStrategy experimentStrategy;

    /**
     * dataset
     */
    private ExperimentRunDataset dataset;

    /**
     * 执行方式，可选项为 PLATFORM - 平台执行 LOCAL - 本地执行。
     */
    private String executeType;

    /**
     * target
     */
    private ExperimentRunTarget target;

    /**
     * 执行结果统计信息 成功执行结果数。
     */
    private Long successResultCount;

    /**
     * 失败执行结果数。
     */
    private Long failedResultCount;

    /**
     * 总token数。
     */
    private Long totalTokenCount;

    /**
     * 总归一化得分，只统计成功的 NUMBER 评估结果 总归一化得分。
     */
    private Double evaluationNormalizedScore;

    /**
     * 评估结果。NUMBER 返回归一化平均分，BOOLEAN 和 ENUM 返回 scoreDistribution。 评估结果。
     */
    private List<ExperimentEvaluatorScore> evaluationResults;

    public ExperimentRun setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public ExperimentRun setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public ExperimentRun setCreatedTimestamp(String createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
        return this;
    }

    public String getCreatedTimestamp() {
        return this.createdTimestamp;
    }

    public ExperimentRun setUpdatedTimestamp(String updatedTimestamp) {
        this.updatedTimestamp = updatedTimestamp;
        return this;
    }

    public String getUpdatedTimestamp() {
        return this.updatedTimestamp;
    }

    public ExperimentRun setCompletedTimestamp(String completedTimestamp) {
        this.completedTimestamp = completedTimestamp;
        return this;
    }

    public String getCompletedTimestamp() {
        return this.completedTimestamp;
    }

    public ExperimentRun setState(String state) {
        this.state = state;
        return this;
    }

    public String getState() {
        return this.state;
    }

    public ExperimentRun setReason(String reason) {
        this.reason = reason;
        return this;
    }

    public String getReason() {
        return this.reason;
    }

    public ExperimentRun setExperimentStrategy(ExperimentRunStrategy experimentStrategy) {
        this.experimentStrategy = experimentStrategy;
        return this;
    }

    public ExperimentRunStrategy getExperimentStrategy() {
        return this.experimentStrategy;
    }

    public ExperimentRun setDataset(ExperimentRunDataset dataset) {
        this.dataset = dataset;
        return this;
    }

    public ExperimentRunDataset getDataset() {
        return this.dataset;
    }

    public ExperimentRun setExecuteType(String executeType) {
        this.executeType = executeType;
        return this;
    }

    public String getExecuteType() {
        return this.executeType;
    }

    public ExperimentRun setTarget(ExperimentRunTarget target) {
        this.target = target;
        return this;
    }

    public ExperimentRunTarget getTarget() {
        return this.target;
    }

    public ExperimentRun setSuccessResultCount(Long successResultCount) {
        this.successResultCount = successResultCount;
        return this;
    }

    public Long getSuccessResultCount() {
        return this.successResultCount;
    }

    public ExperimentRun setFailedResultCount(Long failedResultCount) {
        this.failedResultCount = failedResultCount;
        return this;
    }

    public Long getFailedResultCount() {
        return this.failedResultCount;
    }

    public ExperimentRun setTotalTokenCount(Long totalTokenCount) {
        this.totalTokenCount = totalTokenCount;
        return this;
    }

    public Long getTotalTokenCount() {
        return this.totalTokenCount;
    }

    public ExperimentRun setEvaluationNormalizedScore(Double evaluationNormalizedScore) {
        this.evaluationNormalizedScore = evaluationNormalizedScore;
        return this;
    }

    public Double getEvaluationNormalizedScore() {
        return this.evaluationNormalizedScore;
    }

    public ExperimentRun setEvaluationResults(List<ExperimentEvaluatorScore> evaluationResults) {
        this.evaluationResults = evaluationResults;
        return this;
    }

    public List<ExperimentEvaluatorScore> getEvaluationResults() {
        return this.evaluationResults;
    }

    @Override
    public String toString() {
        return "ExperimentRun{" + "id=" + id + "\n" + "name=" + name + "\n" + "createdTimestamp=" + createdTimestamp + "\n" + "updatedTimestamp=" + updatedTimestamp + "\n"
                + "completedTimestamp=" + completedTimestamp + "\n" + "state=" + state + "\n" + "reason=" + reason + "\n" + "experimentStrategy=" + experimentStrategy + "\n"
                + "dataset=" + dataset + "\n" + "executeType=" + executeType + "\n" + "target=" + target + "\n" + "successResultCount=" + successResultCount + "\n"
                + "failedResultCount=" + failedResultCount + "\n" + "totalTokenCount=" + totalTokenCount + "\n" + "evaluationNormalizedScore=" + evaluationNormalizedScore + "\n"
                + "evaluationResults=" + evaluationResults + "\n" + "}";
    }

}