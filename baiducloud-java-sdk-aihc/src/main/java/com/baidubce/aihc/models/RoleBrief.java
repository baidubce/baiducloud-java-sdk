package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RoleBrief {
    /**
     * 角色对应的服务ID
     */
    private String id;

    /**
     * 角色名
     */
    private String roleName;

    /**
     * 工作负载类型，为空时不返回
     */
    private String workloadType;

    /**
     * resourceSpec
     */
    private ResourceSpec resourceSpec;

    /**
     * briefStat
     */
    private ServiceBriefStat briefStat;

    /**
     * 创建时间，Unix秒
     */
    private Integer createdAt;

    /**
     * 更新时间，Unix秒
     */
    private Integer updatedAt;

    public RoleBrief setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public RoleBrief setRoleName(String roleName) {
        this.roleName = roleName;
        return this;
    }

    public String getRoleName() {
        return this.roleName;
    }

    public RoleBrief setWorkloadType(String workloadType) {
        this.workloadType = workloadType;
        return this;
    }

    public String getWorkloadType() {
        return this.workloadType;
    }

    public RoleBrief setResourceSpec(ResourceSpec resourceSpec) {
        this.resourceSpec = resourceSpec;
        return this;
    }

    public ResourceSpec getResourceSpec() {
        return this.resourceSpec;
    }

    public RoleBrief setBriefStat(ServiceBriefStat briefStat) {
        this.briefStat = briefStat;
        return this;
    }

    public ServiceBriefStat getBriefStat() {
        return this.briefStat;
    }

    public RoleBrief setCreatedAt(Integer createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public Integer getCreatedAt() {
        return this.createdAt;
    }

    public RoleBrief setUpdatedAt(Integer updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public Integer getUpdatedAt() {
        return this.updatedAt;
    }

    @Override
    public String toString() {
        return "RoleBrief{" + "id=" + id + "\n" + "roleName=" + roleName + "\n" + "workloadType=" + workloadType + "\n" + "resourceSpec=" + resourceSpec + "\n" + "briefStat="
                + briefStat + "\n" + "createdAt=" + createdAt + "\n" + "updatedAt=" + updatedAt + "\n" + "}";
    }

}