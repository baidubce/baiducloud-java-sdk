package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateClusterOptions {
    /**
     * 是否强行跳过容器网络的检查
     */
    private Boolean skipNetworkCheck;

    public CreateClusterOptions setSkipNetworkCheck(Boolean skipNetworkCheck) {
        this.skipNetworkCheck = skipNetworkCheck;
        return this;
    }

    public Boolean getSkipNetworkCheck() {
        return this.skipNetworkCheck;
    }

    @Override
    public String toString() {
        return "CreateClusterOptions{" + "skipNetworkCheck=" + skipNetworkCheck + "\n" + "}";
    }

}