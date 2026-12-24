package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class KVCache {
    /**
     * 选填。是否启用KV Cache，默认false；开启时仅支持托管资源池，storage.shmSize需>0，容器不能使用预留的8080端口
     */
    private Boolean enable;

    public KVCache setEnable(Boolean enable) {
        this.enable = enable;
        return this;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    @Override
    public String toString() {
        return "KVCache{" + "enable=" + enable + "\n" + "}";
    }

}