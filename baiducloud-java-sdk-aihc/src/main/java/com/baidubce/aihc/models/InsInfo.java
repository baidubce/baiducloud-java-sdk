package com.baidubce.aihc.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InsInfo {
    /**
     * 实例ID
     */
    private String instanceId;

    /**
     * status
     */
    private InsStatus status;

    /**
     * 容器信息
     */
    private List<ContainerInfo> containers;

    /**
     * 是否存在坏卡风险，仅为true时返回
     */
    private Boolean hazard;

    public InsInfo setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getInstanceId() {
        return this.instanceId;
    }

    public InsInfo setStatus(InsStatus status) {
        this.status = status;
        return this;
    }

    public InsStatus getStatus() {
        return this.status;
    }

    public InsInfo setContainers(List<ContainerInfo> containers) {
        this.containers = containers;
        return this;
    }

    public List<ContainerInfo> getContainers() {
        return this.containers;
    }

    public InsInfo setHazard(Boolean hazard) {
        this.hazard = hazard;
        return this;
    }

    public Boolean getHazard() {
        return this.hazard;
    }

    @Override
    public String toString() {
        return "InsInfo{" + "instanceId=" + instanceId + "\n" + "status=" + status + "\n" + "containers=" + containers + "\n" + "hazard=" + hazard + "\n" + "}";
    }

}