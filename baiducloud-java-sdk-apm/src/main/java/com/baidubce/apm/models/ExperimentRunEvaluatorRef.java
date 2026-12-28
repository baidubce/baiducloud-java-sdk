package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExperimentRunEvaluatorRef {
    /**
     * 评估器 ID。
     */
    private String id;

    public ExperimentRunEvaluatorRef setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    @Override
    public String toString() {
        return "ExperimentRunEvaluatorRef{" + "id=" + id + "\n" + "}";
    }

}