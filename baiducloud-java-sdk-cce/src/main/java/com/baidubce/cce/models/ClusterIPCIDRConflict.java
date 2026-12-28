package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ClusterIPCIDRConflict {
    /**
     * conflictContainerCIDR
     */
    private ConflictContainerCIDR conflictContainerCIDR;

    /**
     * conflictNodeCIDR
     */
    private ConflictNodeCIDR conflictNodeCIDR;

    /**
     * 
     */
    private String conflictType;

    public ClusterIPCIDRConflict setConflictContainerCIDR(ConflictContainerCIDR conflictContainerCIDR) {
        this.conflictContainerCIDR = conflictContainerCIDR;
        return this;
    }

    public ConflictContainerCIDR getConflictContainerCIDR() {
        return this.conflictContainerCIDR;
    }

    public ClusterIPCIDRConflict setConflictNodeCIDR(ConflictNodeCIDR conflictNodeCIDR) {
        this.conflictNodeCIDR = conflictNodeCIDR;
        return this;
    }

    public ConflictNodeCIDR getConflictNodeCIDR() {
        return this.conflictNodeCIDR;
    }

    public ClusterIPCIDRConflict setConflictType(String conflictType) {
        this.conflictType = conflictType;
        return this;
    }

    public String getConflictType() {
        return this.conflictType;
    }

    @Override
    public String toString() {
        return "ClusterIPCIDRConflict{" + "conflictContainerCIDR=" + conflictContainerCIDR + "\n" + "conflictNodeCIDR=" + conflictNodeCIDR + "\n" + "conflictType=" + conflictType
                + "\n" + "}";
    }

}