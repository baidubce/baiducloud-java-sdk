package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvaluatorReference {
    /**
     * 评估器 ID，必填。
     */
    private String id;

    public EvaluatorReference setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    @Override
    public String toString() {
        return "EvaluatorReference{" + "id=" + id + "\n" + "}";
    }

}