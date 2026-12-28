package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ContainerCIDRConflict {
    /**
     * conflictCluster
     */
    private ConflictCluster conflictCluster;

    /**
     * conflictNodeCIDR
     */
    private ConflictNodeCIDR conflictNodeCIDR;

    /**
     * 
     */
    private String conflictType;

    /**
     * conflictVPCRoute
     */
    private ConflictVPCRoute conflictVPCRoute;

    public ContainerCIDRConflict setConflictCluster(ConflictCluster conflictCluster) {
        this.conflictCluster = conflictCluster;
        return this;
    }

    public ConflictCluster getConflictCluster() {
        return this.conflictCluster;
    }

    public ContainerCIDRConflict setConflictNodeCIDR(ConflictNodeCIDR conflictNodeCIDR) {
        this.conflictNodeCIDR = conflictNodeCIDR;
        return this;
    }

    public ConflictNodeCIDR getConflictNodeCIDR() {
        return this.conflictNodeCIDR;
    }

    public ContainerCIDRConflict setConflictType(String conflictType) {
        this.conflictType = conflictType;
        return this;
    }

    public String getConflictType() {
        return this.conflictType;
    }

    public ContainerCIDRConflict setConflictVPCRoute(ConflictVPCRoute conflictVPCRoute) {
        this.conflictVPCRoute = conflictVPCRoute;
        return this;
    }

    public ConflictVPCRoute getConflictVPCRoute() {
        return this.conflictVPCRoute;
    }

    @Override
    public String toString() {
        return "ContainerCIDRConflict{" + "conflictCluster=" + conflictCluster + "\n" + "conflictNodeCIDR=" + conflictNodeCIDR + "\n" + "conflictType=" + conflictType + "\n"
                + "conflictVPCRoute=" + conflictVPCRoute + "\n" + "}";
    }

}