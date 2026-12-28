package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvalEvaluatorBinding {
    /**
     * 评估器 ID。
     */
    private String id;

    /**
     * 评估器参数列表。
     */
    private List<EvalParameterValue> parameters;

    public EvalEvaluatorBinding setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public EvalEvaluatorBinding setParameters(List<EvalParameterValue> parameters) {
        this.parameters = parameters;
        return this;
    }

    public List<EvalParameterValue> getParameters() {
        return this.parameters;
    }

    @Override
    public String toString() {
        return "EvalEvaluatorBinding{" + "id=" + id + "\n" + "parameters=" + parameters + "\n" + "}";
    }

}