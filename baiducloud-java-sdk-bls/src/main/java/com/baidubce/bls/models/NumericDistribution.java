package com.baidubce.bls.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class NumericDistribution {
    /**
     * 最小值
     */
    private Double min;

    /**
     * 最大值
     */
    private Double max;

    /**
     * 求和
     */
    private Double sum;

    /**
     * 成功解析成数值的取值个数（按出现次数加权）
     */
    private Long count;

    /**
     * 平均值，即 `sum / count`
     */
    private Double avg;

    /**
     * 等宽分桶边界，长度等于 `bucket_counts` 长度加 1
     */
    @JsonProperty("bucket_edges")
    private List<Double> bucketEdges;

    /**
     * 每个桶内的条数
     */
    @JsonProperty("bucket_counts")
    private List<Long> bucketCounts;

    public NumericDistribution setMin(Double min) {
        this.min = min;
        return this;
    }

    public Double getMin() {
        return this.min;
    }

    public NumericDistribution setMax(Double max) {
        this.max = max;
        return this;
    }

    public Double getMax() {
        return this.max;
    }

    public NumericDistribution setSum(Double sum) {
        this.sum = sum;
        return this;
    }

    public Double getSum() {
        return this.sum;
    }

    public NumericDistribution setCount(Long count) {
        this.count = count;
        return this;
    }

    public Long getCount() {
        return this.count;
    }

    public NumericDistribution setAvg(Double avg) {
        this.avg = avg;
        return this;
    }

    public Double getAvg() {
        return this.avg;
    }

    public NumericDistribution setBucketEdges(List<Double> bucketEdges) {
        this.bucketEdges = bucketEdges;
        return this;
    }

    public List<Double> getBucketEdges() {
        return this.bucketEdges;
    }

    public NumericDistribution setBucketCounts(List<Long> bucketCounts) {
        this.bucketCounts = bucketCounts;
        return this;
    }

    public List<Long> getBucketCounts() {
        return this.bucketCounts;
    }

    @Override
    public String toString() {
        return "NumericDistribution{" + "min=" + min + "\n" + "max=" + max + "\n" + "sum=" + sum + "\n" + "count=" + count + "\n" + "avg=" + avg + "\n" + "bucketEdges="
                + bucketEdges + "\n" + "bucketCounts=" + bucketCounts + "\n" + "}";
    }

}