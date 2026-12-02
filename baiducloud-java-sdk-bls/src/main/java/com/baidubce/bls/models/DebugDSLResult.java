package com.baidubce.bls.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DebugDSLResult {
    /**
     * 输出条数，等于输入的 `sampleLogs` 条数
     */
    private Integer total;

    /**
     * 每条样例日志的调试结果，顺序与输入一致
     */
    private List<DebugOutput> outputs;

    public DebugDSLResult setTotal(Integer total) {
        this.total = total;
        return this;
    }

    public Integer getTotal() {
        return this.total;
    }

    public DebugDSLResult setOutputs(List<DebugOutput> outputs) {
        this.outputs = outputs;
        return this;
    }

    public List<DebugOutput> getOutputs() {
        return this.outputs;
    }

    @Override
    public String toString() {
        return "DebugDSLResult{" + "total=" + total + "\n" + "outputs=" + outputs + "\n" + "}";
    }

}