package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Cluster {
    /**
     * spec
     */
    private ClusterSpec spec;

    /**
     * status
     */
    private ClusterStatus status;

    /**
     * 创建时间
     */
    private String createdAt;

    /**
     * 更新时间
     */
    private String updatedAt;

    public Cluster setSpec(ClusterSpec spec) {
        this.spec = spec;
        return this;
    }

    public ClusterSpec getSpec() {
        return this.spec;
    }

    public Cluster setStatus(ClusterStatus status) {
        this.status = status;
        return this;
    }

    public ClusterStatus getStatus() {
        return this.status;
    }

    public Cluster setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public String getCreatedAt() {
        return this.createdAt;
    }

    public Cluster setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public String getUpdatedAt() {
        return this.updatedAt;
    }

    @Override
    public String toString() {
        return "Cluster{" + "spec=" + spec + "\n" + "status=" + status + "\n" + "createdAt=" + createdAt + "\n" + "updatedAt=" + updatedAt + "\n" + "}";
    }

}