package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExperimentScoreRange {
    /**
     * 评估器 ID。数值条件可省略，此时按综合归一化得分计算。按布尔或枚举值筛选时必填。
     */
    private String id;

    /**
     * 数值评分的归一化下限，含边界。与 maxScore 同时填写，范围为 0 到 1。
     */
    private Double minScore;

    /**
     * 数值评分的归一化上限，含边界，不能小于 minScore。
     */
    private Double maxScore;

    /**
     * 布尔值对应字符串 true 或 false，枚举值使用已定义选项。传 1 到 10 个非空字符串，匹配任一值即可，不能同时指定数值区间。
     */
    private List<String> scoreValues;

    public ExperimentScoreRange setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public ExperimentScoreRange setMinScore(Double minScore) {
        this.minScore = minScore;
        return this;
    }

    public Double getMinScore() {
        return this.minScore;
    }

    public ExperimentScoreRange setMaxScore(Double maxScore) {
        this.maxScore = maxScore;
        return this;
    }

    public Double getMaxScore() {
        return this.maxScore;
    }

    public ExperimentScoreRange setScoreValues(List<String> scoreValues) {
        this.scoreValues = scoreValues;
        return this;
    }

    public List<String> getScoreValues() {
        return this.scoreValues;
    }

    @Override
    public String toString() {
        return "ExperimentScoreRange{" + "id=" + id + "\n" + "minScore=" + minScore + "\n" + "maxScore=" + maxScore + "\n" + "scoreValues=" + scoreValues + "\n" + "}";
    }

}