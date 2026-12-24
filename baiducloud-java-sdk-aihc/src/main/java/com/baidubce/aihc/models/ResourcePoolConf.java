package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResourcePoolConf {
    /**
     * 必填。资源池ID，对于托管资源池固定值：aihc-serverless
     */
    private String resourcePoolId;

    /**
     * 必填。队列名
     */
    private String queueName;

    /**
     * 必填。资源池类型,取值为“”、serverless、public，空字符串为自运维资源池，serverless是全托管资源池，public预留字段暂未使用
     */
    private String resourcePoolType;

    /**
     * 选填。资源池名称；全托管资源池无需填写
     */
    private String resourcePoolName;

    public ResourcePoolConf setResourcePoolId(String resourcePoolId) {
        this.resourcePoolId = resourcePoolId;
        return this;
    }

    public String getResourcePoolId() {
        return this.resourcePoolId;
    }

    public ResourcePoolConf setQueueName(String queueName) {
        this.queueName = queueName;
        return this;
    }

    public String getQueueName() {
        return this.queueName;
    }

    public ResourcePoolConf setResourcePoolType(String resourcePoolType) {
        this.resourcePoolType = resourcePoolType;
        return this;
    }

    public String getResourcePoolType() {
        return this.resourcePoolType;
    }

    public ResourcePoolConf setResourcePoolName(String resourcePoolName) {
        this.resourcePoolName = resourcePoolName;
        return this;
    }

    public String getResourcePoolName() {
        return this.resourcePoolName;
    }

    @Override
    public String toString() {
        return "ResourcePoolConf{" + "resourcePoolId=" + resourcePoolId + "\n" + "queueName=" + queueName + "\n" + "resourcePoolType=" + resourcePoolType + "\n"
                + "resourcePoolName=" + resourcePoolName + "\n" + "}";
    }

}