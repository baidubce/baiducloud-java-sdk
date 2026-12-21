package com.baidubce.agentworks.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class McpKVResp {
    /**
     * 键名。
     */
    private String name;

    /**
     * 脱敏后的值，真实值不返回。
     */
    private String masked;

    public McpKVResp setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public McpKVResp setMasked(String masked) {
        this.masked = masked;
        return this;
    }

    public String getMasked() {
        return this.masked;
    }

    @Override
    public String toString() {
        return "McpKVResp{" + "name=" + name + "\n" + "masked=" + masked + "\n" + "}";
    }

}