package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvalResultSkill {
    /**
     * Skill ID。
     */
    private String id;

    /**
     * Skill名称。
     */
    private String name;

    public EvalResultSkill setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public EvalResultSkill setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    @Override
    public String toString() {
        return "EvalResultSkill{" + "id=" + id + "\n" + "name=" + name + "\n" + "}";
    }

}