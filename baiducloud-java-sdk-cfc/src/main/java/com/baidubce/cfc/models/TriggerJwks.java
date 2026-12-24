package com.baidubce.cfc.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TriggerJwks {
    /**
     * 验证密钥列表，至少一项。
     */
    private List<TriggerJwk> keys;

    public TriggerJwks setKeys(List<TriggerJwk> keys) {
        this.keys = keys;
        return this;
    }

    public List<TriggerJwk> getKeys() {
        return this.keys;
    }

    @Override
    public String toString() {
        return "TriggerJwks{" + "keys=" + keys + "\n" + "}";
    }

}