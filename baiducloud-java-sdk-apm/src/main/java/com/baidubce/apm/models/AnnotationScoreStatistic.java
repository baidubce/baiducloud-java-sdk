package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AnnotationScoreStatistic {
    /**
     * 评分项配置 ID。
     */
    private String scoreConfigId;

    /**
     * 评分项名称。
     */
    private String scoreConfigName;

    /**
     * 评分类型。
     */
    private String scoreType;

    /**
     * 仅 ENUM 返回，true 为多选，false 为单选。
     */
    private Boolean multiSelect;

    /**
     * 已填写该项的 Trace 数。
     */
    private Integer totalCount;

    /**
     * 
     */
    private List<AnnotationScoreBucket> scoreDistribution;

    /**
     * scoreRange
     */
    private AnnotationScoreRange scoreRange;

    /**
     * 两个均分仅在该项有有效数值评分时返回，0 分参与计算 该项原始分之和 / 该项有效评分条数。
     */
    private Double scoreAvg;

    /**
     * 队列综合评分 = 有效数值评分的归一化分之和 / 有效数值评分条数 仅统计已完成的 Trace 在本队列绑定的数值项上的评分。每个已填数值项计 1 条，含 0 分。无有效数值评分时省略。
     */
    private Double normalizedScoreAvg;

    public AnnotationScoreStatistic setScoreConfigId(String scoreConfigId) {
        this.scoreConfigId = scoreConfigId;
        return this;
    }

    public String getScoreConfigId() {
        return this.scoreConfigId;
    }

    public AnnotationScoreStatistic setScoreConfigName(String scoreConfigName) {
        this.scoreConfigName = scoreConfigName;
        return this;
    }

    public String getScoreConfigName() {
        return this.scoreConfigName;
    }

    public AnnotationScoreStatistic setScoreType(String scoreType) {
        this.scoreType = scoreType;
        return this;
    }

    public String getScoreType() {
        return this.scoreType;
    }

    public AnnotationScoreStatistic setMultiSelect(Boolean multiSelect) {
        this.multiSelect = multiSelect;
        return this;
    }

    public Boolean getMultiSelect() {
        return this.multiSelect;
    }

    public AnnotationScoreStatistic setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public Integer getTotalCount() {
        return this.totalCount;
    }

    public AnnotationScoreStatistic setScoreDistribution(List<AnnotationScoreBucket> scoreDistribution) {
        this.scoreDistribution = scoreDistribution;
        return this;
    }

    public List<AnnotationScoreBucket> getScoreDistribution() {
        return this.scoreDistribution;
    }

    public AnnotationScoreStatistic setScoreRange(AnnotationScoreRange scoreRange) {
        this.scoreRange = scoreRange;
        return this;
    }

    public AnnotationScoreRange getScoreRange() {
        return this.scoreRange;
    }

    public AnnotationScoreStatistic setScoreAvg(Double scoreAvg) {
        this.scoreAvg = scoreAvg;
        return this;
    }

    public Double getScoreAvg() {
        return this.scoreAvg;
    }

    public AnnotationScoreStatistic setNormalizedScoreAvg(Double normalizedScoreAvg) {
        this.normalizedScoreAvg = normalizedScoreAvg;
        return this;
    }

    public Double getNormalizedScoreAvg() {
        return this.normalizedScoreAvg;
    }

    @Override
    public String toString() {
        return "AnnotationScoreStatistic{" + "scoreConfigId=" + scoreConfigId + "\n" + "scoreConfigName=" + scoreConfigName + "\n" + "scoreType=" + scoreType + "\n"
                + "multiSelect=" + multiSelect + "\n" + "totalCount=" + totalCount + "\n" + "scoreDistribution=" + scoreDistribution + "\n" + "scoreRange=" + scoreRange + "\n"
                + "scoreAvg=" + scoreAvg + "\n" + "normalizedScoreAvg=" + normalizedScoreAvg + "\n" + "}";
    }

}