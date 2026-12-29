package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ClusterStatus {
    /**
     * clusterBLB
     */
    private BLB clusterBLB;

    /**
     * 集群状态，可选 [ pending, provisioning, provisioned, running, create_failed, deleting, deleted, delete_failed ]
     */
    private String clusterPhase;

    /**
     * 节点数量
     */
    private Integer nodeNum;

    public ClusterStatus setClusterBLB(BLB clusterBLB) {
        this.clusterBLB = clusterBLB;
        return this;
    }

    public BLB getClusterBLB() {
        return this.clusterBLB;
    }

    public ClusterStatus setClusterPhase(String clusterPhase) {
        this.clusterPhase = clusterPhase;
        return this;
    }

    public String getClusterPhase() {
        return this.clusterPhase;
    }

    public ClusterStatus setNodeNum(Integer nodeNum) {
        this.nodeNum = nodeNum;
        return this;
    }

    public Integer getNodeNum() {
        return this.nodeNum;
    }

    @Override
    public String toString() {
        return "ClusterStatus{" + "clusterBLB=" + clusterBLB + "\n" + "clusterPhase=" + clusterPhase + "\n" + "nodeNum=" + nodeNum + "\n" + "}";
    }

}