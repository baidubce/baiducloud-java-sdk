package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ContainerInfo {
    /**
     * 系统生成的容器唯一ID，非容器名
     */
    private String containerId;

    /**
     * container
     */
    private ContainerConf container;

    /**
     * status
     */
    private ContainerStatus status;

    public ContainerInfo setContainerId(String containerId) {
        this.containerId = containerId;
        return this;
    }

    public String getContainerId() {
        return this.containerId;
    }

    public ContainerInfo setContainer(ContainerConf container) {
        this.container = container;
        return this;
    }

    public ContainerConf getContainer() {
        return this.container;
    }

    public ContainerInfo setStatus(ContainerStatus status) {
        this.status = status;
        return this;
    }

    public ContainerStatus getStatus() {
        return this.status;
    }

    @Override
    public String toString() {
        return "ContainerInfo{" + "containerId=" + containerId + "\n" + "container=" + container + "\n" + "status=" + status + "\n" + "}";
    }

}