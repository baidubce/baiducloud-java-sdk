package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MetricDimension {
    /**
     * 维度名称。
     */
    private String key;

    /**
     * 维度值。
     */
    private String value;

    public MetricDimension setKey(String key) {
        this.key = key;
        return this;
    }

    public String getKey() {
        return this.key;
    }

    public MetricDimension setValue(String value) {
        this.value = value;
        return this;
    }

    public String getValue() {
        return this.value;
    }

    @Override
    public String toString() {
        return "MetricDimension{" + "key=" + key + "\n" + "value=" + value + "\n" + "}";
    }

}