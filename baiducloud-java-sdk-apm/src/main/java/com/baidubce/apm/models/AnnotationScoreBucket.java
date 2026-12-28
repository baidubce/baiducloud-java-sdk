package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AnnotationScoreBucket {
    /**
     * 仅 NUMBER 评分返回，表示归一化分数区间的下界。
     */
    private Double lowerBound;

    /**
     * 仅 NUMBER 评分返回，表示归一化分数区间的上界。
     */
    private Double upperBound;

    /**
     * BOOLEAN 评分返回字符串 true 或 false，ENUM 评分返回选项值。合并分组的值为空字符串，NUMBER 评分不返回该字段。
     */
    private String value;

    /**
     * 仅在合并其余已移除的枚举选项时返回 true，此时 value 为空字符串，count 为这些选项的计数之和。
     */
    private Boolean others;

    /**
     * 匹配的样本数。
     */
    private Integer count;

    public AnnotationScoreBucket setLowerBound(Double lowerBound) {
        this.lowerBound = lowerBound;
        return this;
    }

    public Double getLowerBound() {
        return this.lowerBound;
    }

    public AnnotationScoreBucket setUpperBound(Double upperBound) {
        this.upperBound = upperBound;
        return this;
    }

    public Double getUpperBound() {
        return this.upperBound;
    }

    public AnnotationScoreBucket setValue(String value) {
        this.value = value;
        return this;
    }

    public String getValue() {
        return this.value;
    }

    public AnnotationScoreBucket setOthers(Boolean others) {
        this.others = others;
        return this;
    }

    public Boolean getOthers() {
        return this.others;
    }

    public AnnotationScoreBucket setCount(Integer count) {
        this.count = count;
        return this;
    }

    public Integer getCount() {
        return this.count;
    }

    @Override
    public String toString() {
        return "AnnotationScoreBucket{" + "lowerBound=" + lowerBound + "\n" + "upperBound=" + upperBound + "\n" + "value=" + value + "\n" + "others=" + others + "\n" + "count="
                + count + "\n" + "}";
    }

}