package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExperimentRunEvaluatorRef {
    /**
     * 评估器 ID。
     */
    private String id;

    /**
     * 实验运行时保存的评估器参数绑定。没有绑定参数时省略。
     */
    private List<EvalResultParameter> parameters;

    public ExperimentRunEvaluatorRef setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public ExperimentRunEvaluatorRef setParameters(List<EvalResultParameter> parameters) {
        this.parameters = parameters;
        return this;
    }

    public List<EvalResultParameter> getParameters() {
        return this.parameters;
    }

    @Override
    public String toString() {
        return "ExperimentRunEvaluatorRef{" + "id=" + id + "\n" + "parameters=" + parameters + "\n" + "}";
    }

}