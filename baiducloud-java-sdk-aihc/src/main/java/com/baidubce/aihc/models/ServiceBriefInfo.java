package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ServiceBriefInfo {
    /**
     * 服务ID
     */
    private String id;

    /**
     * 服务名称
     */
    private String name;

    /**
     * 资源池ID
     */
    private String resourcePoolId;

    /**
     * 资源池名称
     */
    private String resourcePoolName;

    /**
     * 队列名
     */
    private String queueName;

    /**
     * 资源池所在地域
     */
    private String region;

    /**
     * 公网访问开关
     */
    private Boolean publicAccess;

    /**
     * 服务创建人
     */
    private String creator;

    /**
     * 网络类型
     */
    private String networkType;

    /**
     * 创建时间
     */
    private Integer createdAt;

    /**
     * 更新时间
     */
    private Integer updatedAt;

    /**
     * 资源池类型
     */
    private String resourcePoolType;

    /**
     * 负载类型,fed 或 ""，单机用""，分布式推理使用fed
     */
    private String workloadType;

    /**
     * resourceSpec
     */
    private ResourceSpec resourceSpec;

    /**
     * hpa
     */
    private HPAConf hpa;

    /**
     * 是否配置Web端口，未配置时可能不返回
     */
    private Boolean hasWebPort;

    /**
     * Web端口，未配置时可能不返回
     */
    private Integer webPort;

    /**
     * webDomain
     */
    private WebDomainConf webDomain;

    /**
     * 服务描述，未配置时可能不返回
     */
    private String description;

    public ServiceBriefInfo setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public ServiceBriefInfo setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public ServiceBriefInfo setResourcePoolId(String resourcePoolId) {
        this.resourcePoolId = resourcePoolId;
        return this;
    }

    public String getResourcePoolId() {
        return this.resourcePoolId;
    }

    public ServiceBriefInfo setResourcePoolName(String resourcePoolName) {
        this.resourcePoolName = resourcePoolName;
        return this;
    }

    public String getResourcePoolName() {
        return this.resourcePoolName;
    }

    public ServiceBriefInfo setQueueName(String queueName) {
        this.queueName = queueName;
        return this;
    }

    public String getQueueName() {
        return this.queueName;
    }

    public ServiceBriefInfo setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getRegion() {
        return this.region;
    }

    public ServiceBriefInfo setPublicAccess(Boolean publicAccess) {
        this.publicAccess = publicAccess;
        return this;
    }

    public Boolean getPublicAccess() {
        return this.publicAccess;
    }

    public ServiceBriefInfo setCreator(String creator) {
        this.creator = creator;
        return this;
    }

    public String getCreator() {
        return this.creator;
    }

    public ServiceBriefInfo setNetworkType(String networkType) {
        this.networkType = networkType;
        return this;
    }

    public String getNetworkType() {
        return this.networkType;
    }

    public ServiceBriefInfo setCreatedAt(Integer createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public Integer getCreatedAt() {
        return this.createdAt;
    }

    public ServiceBriefInfo setUpdatedAt(Integer updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public Integer getUpdatedAt() {
        return this.updatedAt;
    }

    public ServiceBriefInfo setResourcePoolType(String resourcePoolType) {
        this.resourcePoolType = resourcePoolType;
        return this;
    }

    public String getResourcePoolType() {
        return this.resourcePoolType;
    }

    public ServiceBriefInfo setWorkloadType(String workloadType) {
        this.workloadType = workloadType;
        return this;
    }

    public String getWorkloadType() {
        return this.workloadType;
    }

    public ServiceBriefInfo setResourceSpec(ResourceSpec resourceSpec) {
        this.resourceSpec = resourceSpec;
        return this;
    }

    public ResourceSpec getResourceSpec() {
        return this.resourceSpec;
    }

    public ServiceBriefInfo setHpa(HPAConf hpa) {
        this.hpa = hpa;
        return this;
    }

    public HPAConf getHpa() {
        return this.hpa;
    }

    public ServiceBriefInfo setHasWebPort(Boolean hasWebPort) {
        this.hasWebPort = hasWebPort;
        return this;
    }

    public Boolean getHasWebPort() {
        return this.hasWebPort;
    }

    public ServiceBriefInfo setWebPort(Integer webPort) {
        this.webPort = webPort;
        return this;
    }

    public Integer getWebPort() {
        return this.webPort;
    }

    public ServiceBriefInfo setWebDomain(WebDomainConf webDomain) {
        this.webDomain = webDomain;
        return this;
    }

    public WebDomainConf getWebDomain() {
        return this.webDomain;
    }

    public ServiceBriefInfo setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    @Override
    public String toString() {
        return "ServiceBriefInfo{" + "id=" + id + "\n" + "name=" + name + "\n" + "resourcePoolId=" + resourcePoolId + "\n" + "resourcePoolName=" + resourcePoolName + "\n"
                + "queueName=" + queueName + "\n" + "region=" + region + "\n" + "publicAccess=" + publicAccess + "\n" + "creator=" + creator + "\n" + "networkType=" + networkType
                + "\n" + "createdAt=" + createdAt + "\n" + "updatedAt=" + updatedAt + "\n" + "resourcePoolType=" + resourcePoolType + "\n" + "workloadType=" + workloadType + "\n"
                + "resourceSpec=" + resourceSpec + "\n" + "hpa=" + hpa + "\n" + "hasWebPort=" + hasWebPort + "\n" + "webPort=" + webPort + "\n" + "webDomain=" + webDomain + "\n"
                + "description=" + description + "\n" + "}";
    }

}