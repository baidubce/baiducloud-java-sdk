package com.baidubce.agentworks.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Metadata {
    /**
     * Agent 名称，不超过 128 字符。保留名 plan、build、general、explore、title、summary、compaction 不可用。创建后不可修改。
     */
    private String name;

    /**
     * Agent 描述，不超过 512 字符。
     */
    private String description;

    public Metadata setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public Metadata setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    @Override
    public String toString() {
        return "Metadata{" + "name=" + name + "\n" + "description=" + description + "\n" + "}";
    }

}