package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvalScoreField {
    /**
     * 数据类型。取值为 number（数值）、boolean（布尔）、enum（枚举）或 string（短标签）。
     */
    private String dataType;

    /**
     * 数值评分下限，仅 number 类型适用。
     */
    private Double min;

    /**
     * 数值评分上限，仅 number 类型适用。
     */
    private Double max;

    /**
     * 可选枚举值，仅 dataType=enum 时返回，顺序与配置一致。
     */
    private List<String> enumValues;

    /**
     * 仅 dataType=enum 时返回。false 表示单选，true 表示多选。
     */
    private Boolean multiSelect;

    /**
     * 当前生效的规则，自定义规则或该类型的默认规则。
     */
    private String rule;

    public EvalScoreField setDataType(String dataType) {
        this.dataType = dataType;
        return this;
    }

    public String getDataType() {
        return this.dataType;
    }

    public EvalScoreField setMin(Double min) {
        this.min = min;
        return this;
    }

    public Double getMin() {
        return this.min;
    }

    public EvalScoreField setMax(Double max) {
        this.max = max;
        return this;
    }

    public Double getMax() {
        return this.max;
    }

    public EvalScoreField setEnumValues(List<String> enumValues) {
        this.enumValues = enumValues;
        return this;
    }

    public List<String> getEnumValues() {
        return this.enumValues;
    }

    public EvalScoreField setMultiSelect(Boolean multiSelect) {
        this.multiSelect = multiSelect;
        return this;
    }

    public Boolean getMultiSelect() {
        return this.multiSelect;
    }

    public EvalScoreField setRule(String rule) {
        this.rule = rule;
        return this;
    }

    public String getRule() {
        return this.rule;
    }

    @Override
    public String toString() {
        return "EvalScoreField{" + "dataType=" + dataType + "\n" + "min=" + min + "\n" + "max=" + max + "\n" + "enumValues=" + enumValues + "\n" + "multiSelect=" + multiSelect
                + "\n" + "rule=" + rule + "\n" + "}";
    }

}