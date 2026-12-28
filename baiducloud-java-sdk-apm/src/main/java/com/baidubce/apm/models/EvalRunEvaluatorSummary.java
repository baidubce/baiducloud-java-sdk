package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvalRunEvaluatorSummary {
    /**
     * 评估器 ID。
     */
    private String evaluatorId;

    /**
     * 评估器名称。
     */
    private String evaluatorName;

    /**
     * 得分类型。NUMBER 为数值，BOOLEAN 为布尔，ENUM 为枚举。
     */
    private String scoreType;

    /**
     * 统计数据 已评估总数 = successCount + failedCount。
     */
    private Long totalCount;

    /**
     * 成功评估数。
     */
    private Long successCount;

    /**
     * 失败评估数。
     */
    private Long failedCount;

    /**
     * 原始得分之和。
     */
    private Double scoreSum;

    /**
     * 平均原始得分。
     */
    private Double scoreAvg;

    /**
     * 成功的 NUMBER 评分的归一化平均值，取值为 0 到 1。没有可计分的样本时可省略。
     */
    private Double normalizedScoreAvg;

    /**
     * 消耗token总数（输入 + 输出）。
     */
    private Long tokenCountSum;

    /**
     * = tokenCountSum / totalCount。
     */
    private Double tokenCountAvg;

    /**
     * 评估耗时总和，单位为毫秒。
     */
    private Long durationMsSum;

    /**
     * = durationMsSum / totalCount。
     */
    private Double durationMsAvg;

    public EvalRunEvaluatorSummary setEvaluatorId(String evaluatorId) {
        this.evaluatorId = evaluatorId;
        return this;
    }

    public String getEvaluatorId() {
        return this.evaluatorId;
    }

    public EvalRunEvaluatorSummary setEvaluatorName(String evaluatorName) {
        this.evaluatorName = evaluatorName;
        return this;
    }

    public String getEvaluatorName() {
        return this.evaluatorName;
    }

    public EvalRunEvaluatorSummary setScoreType(String scoreType) {
        this.scoreType = scoreType;
        return this;
    }

    public String getScoreType() {
        return this.scoreType;
    }

    public EvalRunEvaluatorSummary setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public Long getTotalCount() {
        return this.totalCount;
    }

    public EvalRunEvaluatorSummary setSuccessCount(Long successCount) {
        this.successCount = successCount;
        return this;
    }

    public Long getSuccessCount() {
        return this.successCount;
    }

    public EvalRunEvaluatorSummary setFailedCount(Long failedCount) {
        this.failedCount = failedCount;
        return this;
    }

    public Long getFailedCount() {
        return this.failedCount;
    }

    public EvalRunEvaluatorSummary setScoreSum(Double scoreSum) {
        this.scoreSum = scoreSum;
        return this;
    }

    public Double getScoreSum() {
        return this.scoreSum;
    }

    public EvalRunEvaluatorSummary setScoreAvg(Double scoreAvg) {
        this.scoreAvg = scoreAvg;
        return this;
    }

    public Double getScoreAvg() {
        return this.scoreAvg;
    }

    public EvalRunEvaluatorSummary setNormalizedScoreAvg(Double normalizedScoreAvg) {
        this.normalizedScoreAvg = normalizedScoreAvg;
        return this;
    }

    public Double getNormalizedScoreAvg() {
        return this.normalizedScoreAvg;
    }

    public EvalRunEvaluatorSummary setTokenCountSum(Long tokenCountSum) {
        this.tokenCountSum = tokenCountSum;
        return this;
    }

    public Long getTokenCountSum() {
        return this.tokenCountSum;
    }

    public EvalRunEvaluatorSummary setTokenCountAvg(Double tokenCountAvg) {
        this.tokenCountAvg = tokenCountAvg;
        return this;
    }

    public Double getTokenCountAvg() {
        return this.tokenCountAvg;
    }

    public EvalRunEvaluatorSummary setDurationMsSum(Long durationMsSum) {
        this.durationMsSum = durationMsSum;
        return this;
    }

    public Long getDurationMsSum() {
        return this.durationMsSum;
    }

    public EvalRunEvaluatorSummary setDurationMsAvg(Double durationMsAvg) {
        this.durationMsAvg = durationMsAvg;
        return this;
    }

    public Double getDurationMsAvg() {
        return this.durationMsAvg;
    }

    @Override
    public String toString() {
        return "EvalRunEvaluatorSummary{" + "evaluatorId=" + evaluatorId + "\n" + "evaluatorName=" + evaluatorName + "\n" + "scoreType=" + scoreType + "\n" + "totalCount="
                + totalCount + "\n" + "successCount=" + successCount + "\n" + "failedCount=" + failedCount + "\n" + "scoreSum=" + scoreSum + "\n" + "scoreAvg=" + scoreAvg + "\n"
                + "normalizedScoreAvg=" + normalizedScoreAvg + "\n" + "tokenCountSum=" + tokenCountSum + "\n" + "tokenCountAvg=" + tokenCountAvg + "\n" + "durationMsSum="
                + durationMsSum + "\n" + "durationMsAvg=" + durationMsAvg + "\n" + "}";
    }

}