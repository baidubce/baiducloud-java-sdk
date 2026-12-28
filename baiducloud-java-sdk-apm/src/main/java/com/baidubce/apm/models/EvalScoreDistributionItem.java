package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvalScoreDistributionItem {
    /**
     * 对应的取值。
     */
    private String value;

    /**
     * 落入该桶的评估次数。
     */
    private Long count;

    /**
     * 桶下界（含）。
     */
    private Double lowerBound;

    /**
     * 桶上界（最后一个桶为含，其余为不含）。
     */
    private Double upperBound;

    /**
     * 是否汇总其他取值。
     */
    private Boolean others;

    public EvalScoreDistributionItem setValue(String value) {
        this.value = value;
        return this;
    }

    public String getValue() {
        return this.value;
    }

    public EvalScoreDistributionItem setCount(Long count) {
        this.count = count;
        return this;
    }

    public Long getCount() {
        return this.count;
    }

    public EvalScoreDistributionItem setLowerBound(Double lowerBound) {
        this.lowerBound = lowerBound;
        return this;
    }

    public Double getLowerBound() {
        return this.lowerBound;
    }

    public EvalScoreDistributionItem setUpperBound(Double upperBound) {
        this.upperBound = upperBound;
        return this;
    }

    public Double getUpperBound() {
        return this.upperBound;
    }

    public EvalScoreDistributionItem setOthers(Boolean others) {
        this.others = others;
        return this;
    }

    public Boolean getOthers() {
        return this.others;
    }

    @Override
    public String toString() {
        return "EvalScoreDistributionItem{" + "value=" + value + "\n" + "count=" + count + "\n" + "lowerBound=" + lowerBound + "\n" + "upperBound=" + upperBound + "\n" + "others="
                + others + "\n" + "}";
    }

}