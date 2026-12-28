package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AnnotationScoreFilter {
    /**
     * 评分项配置 ID。
     */
    private String scoreConfigId;

    /**
     * 选填，数值项原始分值下限，含此值。上下限至少传一项。
     */
    private Double minScore;

    /**
     * 选填，原始分值上限，含此值，不小于下限。
     */
    private Double maxScore;

    /**
     * 非数值项必填。枚举单选或多选命中任一选项即可。布尔传字符串 "true" 或 "false"。文本传一个关键词，按子串匹配。
     */
    private List<String> scoreValues;

    public AnnotationScoreFilter setScoreConfigId(String scoreConfigId) {
        this.scoreConfigId = scoreConfigId;
        return this;
    }

    public String getScoreConfigId() {
        return this.scoreConfigId;
    }

    public AnnotationScoreFilter setMinScore(Double minScore) {
        this.minScore = minScore;
        return this;
    }

    public Double getMinScore() {
        return this.minScore;
    }

    public AnnotationScoreFilter setMaxScore(Double maxScore) {
        this.maxScore = maxScore;
        return this;
    }

    public Double getMaxScore() {
        return this.maxScore;
    }

    public AnnotationScoreFilter setScoreValues(List<String> scoreValues) {
        this.scoreValues = scoreValues;
        return this;
    }

    public List<String> getScoreValues() {
        return this.scoreValues;
    }

    @Override
    public String toString() {
        return "AnnotationScoreFilter{" + "scoreConfigId=" + scoreConfigId + "\n" + "minScore=" + minScore + "\n" + "maxScore=" + maxScore + "\n" + "scoreValues=" + scoreValues
                + "\n" + "}";
    }

}