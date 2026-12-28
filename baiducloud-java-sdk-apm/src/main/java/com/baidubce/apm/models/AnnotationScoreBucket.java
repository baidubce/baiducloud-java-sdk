package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AnnotationScoreBucket {
    /**
     * 分数区间下界。
     */
    private Double lowerBound;

    /**
     * 分数区间上界。
     */
    private Double upperBound;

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

    public AnnotationScoreBucket setCount(Integer count) {
        this.count = count;
        return this;
    }

    public Integer getCount() {
        return this.count;
    }

    @Override
    public String toString() {
        return "AnnotationScoreBucket{" + "lowerBound=" + lowerBound + "\n" + "upperBound=" + upperBound + "\n" + "count=" + count + "\n" + "}";
    }

}