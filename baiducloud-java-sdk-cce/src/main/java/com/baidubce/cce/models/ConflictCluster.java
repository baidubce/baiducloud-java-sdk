package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ConflictCluster {
    /**
     * 集群 ID。
     */
    private String clusterID;

    /**
     * 冲突的容器网段。
     */
    private String containerCIDR;

    public ConflictCluster setClusterID(String clusterID) {
        this.clusterID = clusterID;
        return this;
    }

    public String getClusterID() {
        return this.clusterID;
    }

    public ConflictCluster setContainerCIDR(String containerCIDR) {
        this.containerCIDR = containerCIDR;
        return this;
    }

    public String getContainerCIDR() {
        return this.containerCIDR;
    }

    @Override
    public String toString() {
        return "ConflictCluster{" + "clusterID=" + clusterID + "\n" + "containerCIDR=" + containerCIDR + "\n" + "}";
    }

}