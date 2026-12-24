package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RoleResourcePoolConf {
    /**
     * 必填。队列ID。所有角色的队列必须在同一个资源池
     */
    private String queueName;

    /**
     * 无需填写。由后端根据队列查出并覆盖
     */
    private String resourcePoolId;

    /**
     * 无需填写。后端固定为serverless
     */
    private String resourcePoolType;

    public RoleResourcePoolConf setQueueName(String queueName) {
        this.queueName = queueName;
        return this;
    }

    public String getQueueName() {
        return this.queueName;
    }

    public RoleResourcePoolConf setResourcePoolId(String resourcePoolId) {
        this.resourcePoolId = resourcePoolId;
        return this;
    }

    public String getResourcePoolId() {
        return this.resourcePoolId;
    }

    public RoleResourcePoolConf setResourcePoolType(String resourcePoolType) {
        this.resourcePoolType = resourcePoolType;
        return this;
    }

    public String getResourcePoolType() {
        return this.resourcePoolType;
    }

    @Override
    public String toString() {
        return "RoleResourcePoolConf{" + "queueName=" + queueName + "\n" + "resourcePoolId=" + resourcePoolId + "\n" + "resourcePoolType=" + resourcePoolType + "\n" + "}";
    }

}