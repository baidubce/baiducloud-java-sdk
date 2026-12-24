package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class HostPathConfig {
    /**
     * 必填。节点上的源路径
     */
    private String sourcePath;

    public HostPathConfig setSourcePath(String sourcePath) {
        this.sourcePath = sourcePath;
        return this;
    }

    public String getSourcePath() {
        return this.sourcePath;
    }

    @Override
    public String toString() {
        return "HostPathConfig{" + "sourcePath=" + sourcePath + "\n" + "}";
    }

}