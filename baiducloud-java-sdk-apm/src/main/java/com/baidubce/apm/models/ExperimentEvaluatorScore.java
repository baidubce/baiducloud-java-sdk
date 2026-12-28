package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExperimentEvaluatorScore {
    /**
     * 评估器ID。
     */
    private String evaluatorId;

    /**
     * 评估器名称。
     */
    private String evaluatorName;

    /**
     * NUMBER / BOOLEAN / ENUM。
     */
    private String scoreType;

    /**
     * NUMBER 的归一化平均分。
     */
    private Double normalizedScore;

    /**
     * 评分分布。数值评分按区间统计，枚举和布尔按值统计。
     */
    private List<EvalScoreDistributionItem> scoreDistribution;

    /**
     * 原始得分，仅 NUMBER 评估成功时返回。
     */
    private Double score;

    /**
     * 得分取值。失败时为空数组。
     */
    private List<String> scoreValues;

    /**
     * 处于当前状态的原因，评估失败时为失败原因。
     */
    private String stateReason;

    public ExperimentEvaluatorScore setEvaluatorId(String evaluatorId) {
        this.evaluatorId = evaluatorId;
        return this;
    }

    public String getEvaluatorId() {
        return this.evaluatorId;
    }

    public ExperimentEvaluatorScore setEvaluatorName(String evaluatorName) {
        this.evaluatorName = evaluatorName;
        return this;
    }

    public String getEvaluatorName() {
        return this.evaluatorName;
    }

    public ExperimentEvaluatorScore setScoreType(String scoreType) {
        this.scoreType = scoreType;
        return this;
    }

    public String getScoreType() {
        return this.scoreType;
    }

    public ExperimentEvaluatorScore setNormalizedScore(Double normalizedScore) {
        this.normalizedScore = normalizedScore;
        return this;
    }

    public Double getNormalizedScore() {
        return this.normalizedScore;
    }

    public ExperimentEvaluatorScore setScoreDistribution(List<EvalScoreDistributionItem> scoreDistribution) {
        this.scoreDistribution = scoreDistribution;
        return this;
    }

    public List<EvalScoreDistributionItem> getScoreDistribution() {
        return this.scoreDistribution;
    }

    public ExperimentEvaluatorScore setScore(Double score) {
        this.score = score;
        return this;
    }

    public Double getScore() {
        return this.score;
    }

    public ExperimentEvaluatorScore setScoreValues(List<String> scoreValues) {
        this.scoreValues = scoreValues;
        return this;
    }

    public List<String> getScoreValues() {
        return this.scoreValues;
    }

    public ExperimentEvaluatorScore setStateReason(String stateReason) {
        this.stateReason = stateReason;
        return this;
    }

    public String getStateReason() {
        return this.stateReason;
    }

    @Override
    public String toString() {
        return "ExperimentEvaluatorScore{" + "evaluatorId=" + evaluatorId + "\n" + "evaluatorName=" + evaluatorName + "\n" + "scoreType=" + scoreType + "\n" + "normalizedScore="
                + normalizedScore + "\n" + "scoreDistribution=" + scoreDistribution + "\n" + "score=" + score + "\n" + "scoreValues=" + scoreValues + "\n" + "stateReason="
                + stateReason + "\n" + "}";
    }

}