package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ScoreConfig {
    /**
     * 评分项配置 ID。
     */
    private String scoreConfigId;

    /**
     * 标注表单显示的名称。
     */
    private String name;

    /**
     * 配置来源，BUILTIN（系统预置）或 CUSTOM（自定义）。
     */
    private String source;

    /**
     * 评分项状态，ACTIVE（正常）或 ARCHIVED（已归档）。
     */
    private String state;

    /**
     * 评分类型。enum 为枚举，number 为数值，boolean 为布尔，text 为文本。
     */
    private String dataType;

    /**
     * 最近更新时间，使用 UTC 时间。
     */
    private String updatedTimestamp;

    /**
     * 评分项说明，已填写时返回。
     */
    private String description;

    /**
     * 判定逻辑，已填写时返回，供评分项列表和标注表单展示。
     */
    private String rule;

    /**
     * 可选的字符串值。
     */
    private List<String> enumValues;

    /**
     * 是否允许多选。
     */
    private Boolean multiSelect;

    /**
     * 数值评分下限，仅 number 类型适用。
     */
    private Double min;

    /**
     * 数值评分上限，仅 number 类型适用。
     */
    private Double max;

    public ScoreConfig setScoreConfigId(String scoreConfigId) {
        this.scoreConfigId = scoreConfigId;
        return this;
    }

    public String getScoreConfigId() {
        return this.scoreConfigId;
    }

    public ScoreConfig setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public ScoreConfig setSource(String source) {
        this.source = source;
        return this;
    }

    public String getSource() {
        return this.source;
    }

    public ScoreConfig setState(String state) {
        this.state = state;
        return this;
    }

    public String getState() {
        return this.state;
    }

    public ScoreConfig setDataType(String dataType) {
        this.dataType = dataType;
        return this;
    }

    public String getDataType() {
        return this.dataType;
    }

    public ScoreConfig setUpdatedTimestamp(String updatedTimestamp) {
        this.updatedTimestamp = updatedTimestamp;
        return this;
    }

    public String getUpdatedTimestamp() {
        return this.updatedTimestamp;
    }

    public ScoreConfig setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public ScoreConfig setRule(String rule) {
        this.rule = rule;
        return this;
    }

    public String getRule() {
        return this.rule;
    }

    public ScoreConfig setEnumValues(List<String> enumValues) {
        this.enumValues = enumValues;
        return this;
    }

    public List<String> getEnumValues() {
        return this.enumValues;
    }

    public ScoreConfig setMultiSelect(Boolean multiSelect) {
        this.multiSelect = multiSelect;
        return this;
    }

    public Boolean getMultiSelect() {
        return this.multiSelect;
    }

    public ScoreConfig setMin(Double min) {
        this.min = min;
        return this;
    }

    public Double getMin() {
        return this.min;
    }

    public ScoreConfig setMax(Double max) {
        this.max = max;
        return this;
    }

    public Double getMax() {
        return this.max;
    }

    @Override
    public String toString() {
        return "ScoreConfig{" + "scoreConfigId=" + scoreConfigId + "\n" + "name=" + name + "\n" + "source=" + source + "\n" + "state=" + state + "\n" + "dataType=" + dataType
                + "\n" + "updatedTimestamp=" + updatedTimestamp + "\n" + "description=" + description + "\n" + "rule=" + rule + "\n" + "enumValues=" + enumValues + "\n"
                + "multiSelect=" + multiSelect + "\n" + "min=" + min + "\n" + "max=" + max + "\n" + "}";
    }

}