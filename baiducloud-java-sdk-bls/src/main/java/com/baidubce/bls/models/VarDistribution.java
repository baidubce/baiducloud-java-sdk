package com.baidubce.bls.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class VarDistribution {
    /**
     * 变量位序号，从 0 开始
     */
    private Integer index;

    /**
     * 变量名，取掩码占位符，如 `<IP>`、`<NUM>`、`<Timestamp>`；Drain 通配位为 `<*>`
     */
    private String name;

    /**
     * 变量类型：`enum`（枚举）、`numeric`（数值）、`text`（文本）
     */
    private String kind;

    /**
     * 跟踪到的 distinct 取值数；达到上限时会偏小，此时 `truncated=true`
     */
    private Integer cardinality;

    /**
     * distinct 取值数是否触达上限，即分布结果是否不完整
     */
    private Boolean truncated;

    /**
     * 该变量位出现的总次数
     */
    private Long total;

    /**
     * Top-K 取值，按条数降序、取值升序排列
     */
    @JsonProperty("top_values")
    private List<String> topValues;

    /**
     * 与 `top_values` 一一对应的条数
     */
    @JsonProperty("top_counts")
    private List<Long> topCounts;

    /**
     * numeric
     */
    private NumericDistribution numeric;

    public VarDistribution setIndex(Integer index) {
        this.index = index;
        return this;
    }

    public Integer getIndex() {
        return this.index;
    }

    public VarDistribution setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public VarDistribution setKind(String kind) {
        this.kind = kind;
        return this;
    }

    public String getKind() {
        return this.kind;
    }

    public VarDistribution setCardinality(Integer cardinality) {
        this.cardinality = cardinality;
        return this;
    }

    public Integer getCardinality() {
        return this.cardinality;
    }

    public VarDistribution setTruncated(Boolean truncated) {
        this.truncated = truncated;
        return this;
    }

    public Boolean getTruncated() {
        return this.truncated;
    }

    public VarDistribution setTotal(Long total) {
        this.total = total;
        return this;
    }

    public Long getTotal() {
        return this.total;
    }

    public VarDistribution setTopValues(List<String> topValues) {
        this.topValues = topValues;
        return this;
    }

    public List<String> getTopValues() {
        return this.topValues;
    }

    public VarDistribution setTopCounts(List<Long> topCounts) {
        this.topCounts = topCounts;
        return this;
    }

    public List<Long> getTopCounts() {
        return this.topCounts;
    }

    public VarDistribution setNumeric(NumericDistribution numeric) {
        this.numeric = numeric;
        return this;
    }

    public NumericDistribution getNumeric() {
        return this.numeric;
    }

    @Override
    public String toString() {
        return "VarDistribution{" + "index=" + index + "\n" + "name=" + name + "\n" + "kind=" + kind + "\n" + "cardinality=" + cardinality + "\n" + "truncated=" + truncated + "\n"
                + "total=" + total + "\n" + "topValues=" + topValues + "\n" + "topCounts=" + topCounts + "\n" + "numeric=" + numeric + "\n" + "}";
    }

}