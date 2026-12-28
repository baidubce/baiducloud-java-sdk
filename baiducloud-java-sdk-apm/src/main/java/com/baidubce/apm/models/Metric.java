package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Metric {
    /**
     * 指标名，与 metrics 中列出的取值一致。
     */
    private String name;

    public Metric setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    @Override
    public String toString() {
        return "Metric{" + "name=" + name + "\n" + "}";
    }

}