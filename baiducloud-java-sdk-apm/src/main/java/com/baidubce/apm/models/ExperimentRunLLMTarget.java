package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExperimentRunLLMTarget {
    /**
     * 目标模型服务 ID。
     */
    private String id;

    /**
     * 目标模型服务名称。
     */
    private String name;

    public ExperimentRunLLMTarget setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public ExperimentRunLLMTarget setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    @Override
    public String toString() {
        return "ExperimentRunLLMTarget{" + "id=" + id + "\n" + "name=" + name + "\n" + "}";
    }

}