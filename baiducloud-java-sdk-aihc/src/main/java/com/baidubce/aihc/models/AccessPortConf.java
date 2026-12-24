package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AccessPortConf {
    /**
     * 系统生成的端口号名称
     */
    private String name;

    /**
     * 容器暴露的端口号
     */
    private Integer containerPort;

    /**
     * 对应的访问端口号
     */
    private Integer servicePort;

    public AccessPortConf setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public AccessPortConf setContainerPort(Integer containerPort) {
        this.containerPort = containerPort;
        return this;
    }

    public Integer getContainerPort() {
        return this.containerPort;
    }

    public AccessPortConf setServicePort(Integer servicePort) {
        this.servicePort = servicePort;
        return this;
    }

    public Integer getServicePort() {
        return this.servicePort;
    }

    @Override
    public String toString() {
        return "AccessPortConf{" + "name=" + name + "\n" + "containerPort=" + containerPort + "\n" + "servicePort=" + servicePort + "\n" + "}";
    }

}