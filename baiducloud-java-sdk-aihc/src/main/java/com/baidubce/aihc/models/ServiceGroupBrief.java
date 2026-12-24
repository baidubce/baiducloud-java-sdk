package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ServiceGroupBrief {
    /**
     * 服务组ID
     */
    private String id;

    /**
     * 服务组名称
     */
    private String groupName;

    /**
     * 资源池ID，由后端根据队列自动填写
     */
    private String resourcePoolId;

    /**
     * 资源池类型，固定为serverless
     */
    private String resourcePoolType;

    /**
     * 创建者，即发起创建请求的IAM用户名
     */
    private String creator;

    /**
     * 创建时间，Unix秒
     */
    private Integer createdAt;

    /**
     * 更新时间，Unix秒
     */
    private Integer updatedAt;

    /**
     * 服务组描述，为空时不返回
     */
    private String description;

    /**
     * 关联的流量策略ID，没有关联时不返回
     */
    private String trafficStrategyId;

    /**
     * 流量策略端口，没有关联时不返回
     */
    private Integer trafficStrategyPort;

    public ServiceGroupBrief setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public ServiceGroupBrief setGroupName(String groupName) {
        this.groupName = groupName;
        return this;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public ServiceGroupBrief setResourcePoolId(String resourcePoolId) {
        this.resourcePoolId = resourcePoolId;
        return this;
    }

    public String getResourcePoolId() {
        return this.resourcePoolId;
    }

    public ServiceGroupBrief setResourcePoolType(String resourcePoolType) {
        this.resourcePoolType = resourcePoolType;
        return this;
    }

    public String getResourcePoolType() {
        return this.resourcePoolType;
    }

    public ServiceGroupBrief setCreator(String creator) {
        this.creator = creator;
        return this;
    }

    public String getCreator() {
        return this.creator;
    }

    public ServiceGroupBrief setCreatedAt(Integer createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public Integer getCreatedAt() {
        return this.createdAt;
    }

    public ServiceGroupBrief setUpdatedAt(Integer updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public Integer getUpdatedAt() {
        return this.updatedAt;
    }

    public ServiceGroupBrief setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public ServiceGroupBrief setTrafficStrategyId(String trafficStrategyId) {
        this.trafficStrategyId = trafficStrategyId;
        return this;
    }

    public String getTrafficStrategyId() {
        return this.trafficStrategyId;
    }

    public ServiceGroupBrief setTrafficStrategyPort(Integer trafficStrategyPort) {
        this.trafficStrategyPort = trafficStrategyPort;
        return this;
    }

    public Integer getTrafficStrategyPort() {
        return this.trafficStrategyPort;
    }

    @Override
    public String toString() {
        return "ServiceGroupBrief{" + "id=" + id + "\n" + "groupName=" + groupName + "\n" + "resourcePoolId=" + resourcePoolId + "\n" + "resourcePoolType=" + resourcePoolType
                + "\n" + "creator=" + creator + "\n" + "createdAt=" + createdAt + "\n" + "updatedAt=" + updatedAt + "\n" + "description=" + description + "\n"
                + "trafficStrategyId=" + trafficStrategyId + "\n" + "trafficStrategyPort=" + trafficStrategyPort + "\n" + "}";
    }

}