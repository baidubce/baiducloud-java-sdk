package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ContainerStatus {
    /**
     * 容器状态信息，包括Waiting
     */
    private String containerStatus;

    /**
     * 状态开始时间，Running状态和Terminated状态返回
     */
    private Integer createdAt;

    /**
     * 状态原因，容器 Waiting 或 Terminated 时返回
     */
    private String reason;

    public ContainerStatus setContainerStatus(String containerStatus) {
        this.containerStatus = containerStatus;
        return this;
    }

    public String getContainerStatus() {
        return this.containerStatus;
    }

    public ContainerStatus setCreatedAt(Integer createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public Integer getCreatedAt() {
        return this.createdAt;
    }

    public ContainerStatus setReason(String reason) {
        this.reason = reason;
        return this;
    }

    public String getReason() {
        return this.reason;
    }

    @Override
    public String toString() {
        return "ContainerStatus{" + "containerStatus=" + containerStatus + "\n" + "createdAt=" + createdAt + "\n" + "reason=" + reason + "\n" + "}";
    }

}