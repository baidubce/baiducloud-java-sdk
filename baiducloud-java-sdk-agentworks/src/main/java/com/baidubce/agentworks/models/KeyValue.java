package com.baidubce.agentworks.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class KeyValue {
    /**
     * 键名。
     */
    private String name;

    /**
     * 键值。加密存储，详情接口只返回 masked 字段。
     */
    private String value;

    public KeyValue setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public KeyValue setValue(String value) {
        this.value = value;
        return this;
    }

    public String getValue() {
        return this.value;
    }

    @Override
    public String toString() {
        return "KeyValue{" + "name=" + name + "\n" + "value=" + value + "\n" + "}";
    }

}