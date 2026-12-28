package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AnnotationScoreRange {
    /**
     * 数值评分下限，仅 number 类型适用。
     */
    private Double min;

    /**
     * 数值评分上限，仅 number 类型适用。
     */
    private Double max;

    public AnnotationScoreRange setMin(Double min) {
        this.min = min;
        return this;
    }

    public Double getMin() {
        return this.min;
    }

    public AnnotationScoreRange setMax(Double max) {
        this.max = max;
        return this;
    }

    public Double getMax() {
        return this.max;
    }

    @Override
    public String toString() {
        return "AnnotationScoreRange{" + "min=" + min + "\n" + "max=" + max + "\n" + "}";
    }

}