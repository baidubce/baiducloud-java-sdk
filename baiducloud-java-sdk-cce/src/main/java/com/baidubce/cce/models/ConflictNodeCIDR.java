package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ConflictNodeCIDR {
    /**
     * 冲突的节点网段。
     */
    private String nodeCIDR;

    public ConflictNodeCIDR setNodeCIDR(String nodeCIDR) {
        this.nodeCIDR = nodeCIDR;
        return this;
    }

    public String getNodeCIDR() {
        return this.nodeCIDR;
    }

    @Override
    public String toString() {
        return "ConflictNodeCIDR{" + "nodeCIDR=" + nodeCIDR + "\n" + "}";
    }

}