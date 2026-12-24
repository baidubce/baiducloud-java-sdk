package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InsStatus {
    /**
     * 是否封锁流量
     */
    private Boolean blocked;

    /**
     * 实例状态 Creating：该实例正在创建中，包括调度、运行中但未就绪等情况 Running：该实例所有容器均就绪 Exception：实例处在异常状态 Terminating：该实例正在终止
     */
    private String status;

    /**
     * 实例创建时间
     */
    private Integer createdAt;

    /**
     * 就绪的容器数量
     */
    private Integer availableContainers;

    /**
     * 总容器数
     */
    private Integer totalContainers;

    /**
     * 实例IP
     */
    private String podIP;

    /**
     * 实例所在节点IP
     */
    private String nodeIP;

    /**
     * pod级别的异常信息
     */
    private String reason;

    public InsStatus setBlocked(Boolean blocked) {
        this.blocked = blocked;
        return this;
    }

    public Boolean getBlocked() {
        return this.blocked;
    }

    public InsStatus setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getStatus() {
        return this.status;
    }

    public InsStatus setCreatedAt(Integer createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public Integer getCreatedAt() {
        return this.createdAt;
    }

    public InsStatus setAvailableContainers(Integer availableContainers) {
        this.availableContainers = availableContainers;
        return this;
    }

    public Integer getAvailableContainers() {
        return this.availableContainers;
    }

    public InsStatus setTotalContainers(Integer totalContainers) {
        this.totalContainers = totalContainers;
        return this;
    }

    public Integer getTotalContainers() {
        return this.totalContainers;
    }

    public InsStatus setPodIP(String podIP) {
        this.podIP = podIP;
        return this;
    }

    public String getPodIP() {
        return this.podIP;
    }

    public InsStatus setNodeIP(String nodeIP) {
        this.nodeIP = nodeIP;
        return this;
    }

    public String getNodeIP() {
        return this.nodeIP;
    }

    public InsStatus setReason(String reason) {
        this.reason = reason;
        return this;
    }

    public String getReason() {
        return this.reason;
    }

    @Override
    public String toString() {
        return "InsStatus{" + "blocked=" + blocked + "\n" + "status=" + status + "\n" + "createdAt=" + createdAt + "\n" + "availableContainers=" + availableContainers + "\n"
                + "totalContainers=" + totalContainers + "\n" + "podIP=" + podIP + "\n" + "nodeIP=" + nodeIP + "\n" + "reason=" + reason + "\n" + "}";
    }

}