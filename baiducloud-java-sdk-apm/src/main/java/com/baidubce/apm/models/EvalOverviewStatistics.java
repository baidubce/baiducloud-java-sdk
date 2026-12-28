package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvalOverviewStatistics {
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
     * 成功的 NUMBER 评分的归一化平均值，取值为 0 到 1。没有可计分的样本时可省略。
     */
    private Double normalizedScoreAvg;

    /**
     * 平均评估耗时，单位为毫秒 = SUM(durationMsSum) / SUM(totalCount) 注意分母与normalizedScoreAvg不同为失败的评估同样耗时，durationMsSum成败都累加。
     */
    private Double durationMsAvg;

    public EvalOverviewStatistics setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public Long getTotalCount() {
        return this.totalCount;
    }

    public EvalOverviewStatistics setSuccessCount(Long successCount) {
        this.successCount = successCount;
        return this;
    }

    public Long getSuccessCount() {
        return this.successCount;
    }

    public EvalOverviewStatistics setFailedCount(Long failedCount) {
        this.failedCount = failedCount;
        return this;
    }

    public Long getFailedCount() {
        return this.failedCount;
    }

    public EvalOverviewStatistics setSuccessRate(Double successRate) {
        this.successRate = successRate;
        return this;
    }

    public Double getSuccessRate() {
        return this.successRate;
    }

    public EvalOverviewStatistics setNormalizedScoreAvg(Double normalizedScoreAvg) {
        this.normalizedScoreAvg = normalizedScoreAvg;
        return this;
    }

    public Double getNormalizedScoreAvg() {
        return this.normalizedScoreAvg;
    }

    public EvalOverviewStatistics setDurationMsAvg(Double durationMsAvg) {
        this.durationMsAvg = durationMsAvg;
        return this;
    }

    public Double getDurationMsAvg() {
        return this.durationMsAvg;
    }

    @Override
    public String toString() {
        return "EvalOverviewStatistics{" + "totalCount=" + totalCount + "\n" + "successCount=" + successCount + "\n" + "failedCount=" + failedCount + "\n" + "successRate="
                + successRate + "\n" + "normalizedScoreAvg=" + normalizedScoreAvg + "\n" + "durationMsAvg=" + durationMsAvg + "\n" + "}";
    }

}