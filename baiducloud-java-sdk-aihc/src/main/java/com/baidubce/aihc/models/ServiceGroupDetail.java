package com.baidubce.aihc.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ServiceGroupDetail {
    /**
     * 服务组ID
     */
    private String serviceGroupId;

    /**
     * 服务组名称
     */
    private String groupName;

    /**
     * resourcePool
     */
    private ResourcePoolConf resourcePool;

    /**
     * aiGateway
     */
    private GroupAiGatewayConf aiGateway;

    /**
     * 各角色概要
     */
    private List<RoleBrief> roles;

    /**
     * llmScheduler
     */
    private LlmSchedulerConf llmScheduler;

    /**
     * 调度器实例列表，没有启用调度器时不返回
     */
    private List<InsInfo> llmSchedulerInstances;

    /**
     * publicModel
     */
    private PublicModelConf publicModel;

    /**
     * 服务组描述，为空时不返回
     */
    private String description;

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
     * 关联的流量策略ID，没有关联时不返回
     */
    private String trafficStrategyId;

    /**
     * 流量策略端口，没有关联时不返回
     */
    private Integer trafficStrategyPort;

    public ServiceGroupDetail setServiceGroupId(String serviceGroupId) {
        this.serviceGroupId = serviceGroupId;
        return this;
    }

    public String getServiceGroupId() {
        return this.serviceGroupId;
    }

    public ServiceGroupDetail setGroupName(String groupName) {
        this.groupName = groupName;
        return this;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public ServiceGroupDetail setResourcePool(ResourcePoolConf resourcePool) {
        this.resourcePool = resourcePool;
        return this;
    }

    public ResourcePoolConf getResourcePool() {
        return this.resourcePool;
    }

    public ServiceGroupDetail setAiGateway(GroupAiGatewayConf aiGateway) {
        this.aiGateway = aiGateway;
        return this;
    }

    public GroupAiGatewayConf getAiGateway() {
        return this.aiGateway;
    }

    public ServiceGroupDetail setRoles(List<RoleBrief> roles) {
        this.roles = roles;
        return this;
    }

    public List<RoleBrief> getRoles() {
        return this.roles;
    }

    public ServiceGroupDetail setLlmScheduler(LlmSchedulerConf llmScheduler) {
        this.llmScheduler = llmScheduler;
        return this;
    }

    public LlmSchedulerConf getLlmScheduler() {
        return this.llmScheduler;
    }

    public ServiceGroupDetail setLlmSchedulerInstances(List<InsInfo> llmSchedulerInstances) {
        this.llmSchedulerInstances = llmSchedulerInstances;
        return this;
    }

    public List<InsInfo> getLlmSchedulerInstances() {
        return this.llmSchedulerInstances;
    }

    public ServiceGroupDetail setPublicModel(PublicModelConf publicModel) {
        this.publicModel = publicModel;
        return this;
    }

    public PublicModelConf getPublicModel() {
        return this.publicModel;
    }

    public ServiceGroupDetail setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public ServiceGroupDetail setCreator(String creator) {
        this.creator = creator;
        return this;
    }

    public String getCreator() {
        return this.creator;
    }

    public ServiceGroupDetail setCreatedAt(Integer createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public Integer getCreatedAt() {
        return this.createdAt;
    }

    public ServiceGroupDetail setUpdatedAt(Integer updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public Integer getUpdatedAt() {
        return this.updatedAt;
    }

    public ServiceGroupDetail setTrafficStrategyId(String trafficStrategyId) {
        this.trafficStrategyId = trafficStrategyId;
        return this;
    }

    public String getTrafficStrategyId() {
        return this.trafficStrategyId;
    }

    public ServiceGroupDetail setTrafficStrategyPort(Integer trafficStrategyPort) {
        this.trafficStrategyPort = trafficStrategyPort;
        return this;
    }

    public Integer getTrafficStrategyPort() {
        return this.trafficStrategyPort;
    }

    @Override
    public String toString() {
        return "ServiceGroupDetail{" + "serviceGroupId=" + serviceGroupId + "\n" + "groupName=" + groupName + "\n" + "resourcePool=" + resourcePool + "\n" + "aiGateway="
                + aiGateway + "\n" + "roles=" + roles + "\n" + "llmScheduler=" + llmScheduler + "\n" + "llmSchedulerInstances=" + llmSchedulerInstances + "\n" + "publicModel="
                + publicModel + "\n" + "description=" + description + "\n" + "creator=" + creator + "\n" + "createdAt=" + createdAt + "\n" + "updatedAt=" + updatedAt + "\n"
                + "trafficStrategyId=" + trafficStrategyId + "\n" + "trafficStrategyPort=" + trafficStrategyPort + "\n" + "}";
    }

}