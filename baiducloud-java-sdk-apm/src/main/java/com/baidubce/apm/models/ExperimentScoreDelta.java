package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExperimentScoreDelta {
    /**
     * 评估器 ID，省略时比较综合归一化得分。
     */
    private String id;

    /**
     * 对比实验归一化得分减去基准实验归一化得分的阈值，必填，范围为 -1 到 1。
     */
    private Double delta;

    /**
     * 必填，> 表示分差大于阈值，< 表示分差小于阈值。
     */
    private String op;

    public ExperimentScoreDelta setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public ExperimentScoreDelta setDelta(Double delta) {
        this.delta = delta;
        return this;
    }

    public Double getDelta() {
        return this.delta;
    }

    public ExperimentScoreDelta setOp(String op) {
        this.op = op;
        return this;
    }

    public String getOp() {
        return this.op;
    }

    @Override
    public String toString() {
        return "ExperimentScoreDelta{" + "id=" + id + "\n" + "delta=" + delta + "\n" + "op=" + op + "\n" + "}";
    }

}