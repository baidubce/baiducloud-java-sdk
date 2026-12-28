package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvaluatorTag {
    /**
     * 标签名称。
     */
    private String name;

    /**
     * 标签下评估器数量。
     */
    private Integer evaluatorCount;

    public EvaluatorTag setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public EvaluatorTag setEvaluatorCount(Integer evaluatorCount) {
        this.evaluatorCount = evaluatorCount;
        return this;
    }

    public Integer getEvaluatorCount() {
        return this.evaluatorCount;
    }

    @Override
    public String toString() {
        return "EvaluatorTag{" + "name=" + name + "\n" + "evaluatorCount=" + evaluatorCount + "\n" + "}";
    }

}