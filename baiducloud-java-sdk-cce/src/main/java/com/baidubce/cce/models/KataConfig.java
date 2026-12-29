package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class KataConfig {
    /**
     * 自定义 kata 数据目录
     */
    private String dataRoot;

    public KataConfig setDataRoot(String dataRoot) {
        this.dataRoot = dataRoot;
        return this;
    }

    public String getDataRoot() {
        return this.dataRoot;
    }

    @Override
    public String toString() {
        return "KataConfig{" + "dataRoot=" + dataRoot + "\n" + "}";
    }

}