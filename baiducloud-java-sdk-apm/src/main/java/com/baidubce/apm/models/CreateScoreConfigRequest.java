package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateScoreConfigRequest extends BaseBceRequest {

    /**
    * 以下列出各类型字段，调用时按 dataType 传参。 必填，评分项名称，1–20 个字符，仅支持汉字、英文字母、数字、短横线和下划线。同租户同实例内评分项名称唯一，区分大小写，含已归档项。
    */
    private String name;

    /**
    * 评分类型。enum 为枚举，number 为数值，boolean 为布尔，text 为文本。
    */
    private String dataType;

    /**
    * 创建 enum 评分项时提供 1–32 个字符串选项。相同值去重，空串、含空白或 BLS 分隔符、仅大小写不同的选项无效。
    */
    private List<String> enumValues;

    /**
    * 仅用于 enum。false 为单选（默认），true 为多选。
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

    /**
    * 评分项说明，最多 200 个字符。
    */
    private String description;

    /**
    * 判定逻辑，最多 200 个字符，支持多行。
    */
    private String rule;

    public String getName() {
        return name;
    }

    public CreateScoreConfigRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getDataType() {
        return dataType;
    }

    public CreateScoreConfigRequest setDataType(String dataType) {
        this.dataType = dataType;
        return this;
    }

    public List<String> getEnumValues() {
        return enumValues;
    }

    public CreateScoreConfigRequest setEnumValues(List<String> enumValues) {
        this.enumValues = enumValues;
        return this;
    }

    public Boolean getMultiSelect() {
        return multiSelect;
    }

    public CreateScoreConfigRequest setMultiSelect(Boolean multiSelect) {
        this.multiSelect = multiSelect;
        return this;
    }

    public Double getMin() {
        return min;
    }

    public CreateScoreConfigRequest setMin(Double min) {
        this.min = min;
        return this;
    }

    public Double getMax() {
        return max;
    }

    public CreateScoreConfigRequest setMax(Double max) {
        this.max = max;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateScoreConfigRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getRule() {
        return rule;
    }

    public CreateScoreConfigRequest setRule(String rule) {
        this.rule = rule;
        return this;
    }

}
