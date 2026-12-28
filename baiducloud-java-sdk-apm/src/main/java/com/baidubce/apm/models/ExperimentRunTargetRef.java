package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExperimentRunTargetRef {
    /**
     * Agent 服务 ID。
     */
    private String id;

    /**
     * Agent 服务名称。
     */
    private String name;

    public ExperimentRunTargetRef setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public ExperimentRunTargetRef setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    @Override
    public String toString() {
        return "ExperimentRunTargetRef{" + "id=" + id + "\n" + "name=" + name + "\n" + "}";
    }

}