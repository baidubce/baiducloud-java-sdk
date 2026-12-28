package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AgentApiHeader {
    /**
     * 合法的 HTTP 头域名，例如 Accept。
     */
    private String key;

    /**
     * 对应的 HTTP 头域值，例如 application/json。
     */
    private String value;

    public AgentApiHeader setKey(String key) {
        this.key = key;
        return this;
    }

    public String getKey() {
        return this.key;
    }

    public AgentApiHeader setValue(String value) {
        this.value = value;
        return this;
    }

    public String getValue() {
        return this.value;
    }

    @Override
    public String toString() {
        return "AgentApiHeader{" + "key=" + key + "\n" + "value=" + value + "\n" + "}";
    }

}