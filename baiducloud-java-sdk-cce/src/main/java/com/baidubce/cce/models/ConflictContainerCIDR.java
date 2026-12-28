package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ConflictContainerCIDR {
    /**
     * 冲突的容器网段。
     */
    private String containerCIDR;

    public ConflictContainerCIDR setContainerCIDR(String containerCIDR) {
        this.containerCIDR = containerCIDR;
        return this;
    }

    public String getContainerCIDR() {
        return this.containerCIDR;
    }

    @Override
    public String toString() {
        return "ConflictContainerCIDR{" + "containerCIDR=" + containerCIDR + "\n" + "}";
    }

}