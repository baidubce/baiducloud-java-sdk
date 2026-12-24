package com.baidubce.cfc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TriggerBearerToken {
    /**
     * 令牌名称，同一配置内须唯一。
     */
    private String name;

    /**
     * 令牌内容，长度为 32 至 128 个字符。请勿写入日志。
     */
    private String value;

    public TriggerBearerToken setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public TriggerBearerToken setValue(String value) {
        this.value = value;
        return this;
    }

    public String getValue() {
        return this.value;
    }

    @Override
    public String toString() {
        return "TriggerBearerToken{" + "name=" + name + "\n" + "value=" + value + "\n" + "}";
    }

}