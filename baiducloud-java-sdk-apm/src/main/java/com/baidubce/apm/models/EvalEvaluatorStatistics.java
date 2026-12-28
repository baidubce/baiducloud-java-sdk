package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvalEvaluatorStatistics {
    /**
     * 评估器ID。
     */
    private String evaluatorId;

    /**
     * 评估器名称。
     */
    private String evaluatorName;

    /**
     * 评估方法，LLM_AS_A_JUDGE 表示模型评估，AGENT_AS_A_JUDGE 表示智能体评估，CODE_AS_A_JUDGE 表示代码评估。
     */
    private String method;

    /**
     * 评估次数 = 成功次数 + 失败次数。
     */
    private Long totalCount;

    /**
     * 评估成功次数。
     */
    private Long successCount;

    /**
     * 评估失败次数。
     */
    private Long failedCount;

    /**
     * 评估成功率，取值[0, 1]，评估次数为0时返回0。
     */
    private Double successRate;

    /**
     * 得分类型。NUMBER 为数值，BOOLEAN 为布尔，ENUM 为枚举。
     */
    private String scoreType;

    /**
     * scoreRange
     */
    private EvalScoreRange scoreRange;

    /**
     * 原始均分，仅scoreType=NUMBER且successCount>0时返回 = scoreSum / successCount。NUMBER的量纲见scoreRange。
     */
    private Double scoreAvg;

    /**
     * 成功的 NUMBER 评分的归一化平均值，取值为 0 到 1。没有可计分的样本时可省略。
     */
    private Double normalizedScoreAvg;

    /**
     * 平均评估耗时，单位为毫秒 = SUM(durationMsSum) / SUM(totalCount) 注意分母与normalizedScoreAvg不同为失败的评估同样耗时，durationMsSum成败都累加。
     */
    private Double durationMsAvg;

    /**
     * 消耗token统计 输入token总数。
     */
    private Long inputTokenCountSum;

    /**
     * 输出token总数。
     */
    private Long outputTokenCountSum;

    /**
     * 评分分布。数值评分按区间统计，枚举和布尔按值统计。
     */
    private List<EvalScoreDistributionItem> scoreDistribution;

    public EvalEvaluatorStatistics setEvaluatorId(String evaluatorId) {
        this.evaluatorId = evaluatorId;
        return this;
    }

    public String getEvaluatorId() {
        return this.evaluatorId;
    }

    public EvalEvaluatorStatistics setEvaluatorName(String evaluatorName) {
        this.evaluatorName = evaluatorName;
        return this;
    }

    public String getEvaluatorName() {
        return this.evaluatorName;
    }

    public EvalEvaluatorStatistics setMethod(String method) {
        this.method = method;
        return this;
    }

    public String getMethod() {
        return this.method;
    }

    public EvalEvaluatorStatistics setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public Long getTotalCount() {
        return this.totalCount;
    }

    public EvalEvaluatorStatistics setSuccessCount(Long successCount) {
        this.successCount = successCount;
        return this;
    }

    public Long getSuccessCount() {
        return this.successCount;
    }

    public EvalEvaluatorStatistics setFailedCount(Long failedCount) {
        this.failedCount = failedCount;
        return this;
    }

    public Long getFailedCount() {
        return this.failedCount;
    }

    public EvalEvaluatorStatistics setSuccessRate(Double successRate) {
        this.successRate = successRate;
        return this;
    }

    public Double getSuccessRate() {
        return this.successRate;
    }

    public EvalEvaluatorStatistics setScoreType(String scoreType) {
        this.scoreType = scoreType;
        return this;
    }

    public String getScoreType() {
        return this.scoreType;
    }

    public EvalEvaluatorStatistics setScoreRange(EvalScoreRange scoreRange) {
        this.scoreRange = scoreRange;
        return this;
    }

    public EvalScoreRange getScoreRange() {
        return this.scoreRange;
    }

    public EvalEvaluatorStatistics setScoreAvg(Double scoreAvg) {
        this.scoreAvg = scoreAvg;
        return this;
    }

    public Double getScoreAvg() {
        return this.scoreAvg;
    }

    public EvalEvaluatorStatistics setNormalizedScoreAvg(Double normalizedScoreAvg) {
        this.normalizedScoreAvg = normalizedScoreAvg;
        return this;
    }

    public Double getNormalizedScoreAvg() {
        return this.normalizedScoreAvg;
    }

    public EvalEvaluatorStatistics setDurationMsAvg(Double durationMsAvg) {
        this.durationMsAvg = durationMsAvg;
        return this;
    }

    public Double getDurationMsAvg() {
        return this.durationMsAvg;
    }

    public EvalEvaluatorStatistics setInputTokenCountSum(Long inputTokenCountSum) {
        this.inputTokenCountSum = inputTokenCountSum;
        return this;
    }

    public Long getInputTokenCountSum() {
        return this.inputTokenCountSum;
    }

    public EvalEvaluatorStatistics setOutputTokenCountSum(Long outputTokenCountSum) {
        this.outputTokenCountSum = outputTokenCountSum;
        return this;
    }

    public Long getOutputTokenCountSum() {
        return this.outputTokenCountSum;
    }

    public EvalEvaluatorStatistics setScoreDistribution(List<EvalScoreDistributionItem> scoreDistribution) {
        this.scoreDistribution = scoreDistribution;
        return this;
    }

    public List<EvalScoreDistributionItem> getScoreDistribution() {
        return this.scoreDistribution;
    }

    @Override
    public String toString() {
        return "EvalEvaluatorStatistics{" + "evaluatorId=" + evaluatorId + "\n" + "evaluatorName=" + evaluatorName + "\n" + "method=" + method + "\n" + "totalCount=" + totalCount
                + "\n" + "successCount=" + successCount + "\n" + "failedCount=" + failedCount + "\n" + "successRate=" + successRate + "\n" + "scoreType=" + scoreType + "\n"
                + "scoreRange=" + scoreRange + "\n" + "scoreAvg=" + scoreAvg + "\n" + "normalizedScoreAvg=" + normalizedScoreAvg + "\n" + "durationMsAvg=" + durationMsAvg + "\n"
                + "inputTokenCountSum=" + inputTokenCountSum + "\n" + "outputTokenCountSum=" + outputTokenCountSum + "\n" + "scoreDistribution=" + scoreDistribution + "\n" + "}";
    }

}