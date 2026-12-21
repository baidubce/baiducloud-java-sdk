package com.baidubce.agentworks.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DefBriefResp {
    /**
     * 平台分配的稳定资源 ID，ag- 前缀。
     */
    private String agentId;

    /**
     * Agent 名称。
     */
    private String agentName;

    /**
     * 描述，可为空串。
     */
    private String description;

    /**
     * 配置版本。
     */
    private Long version;

    /**
     * 内核类型。
     */
    private String harnessType;

    /**
     * Agent 状态：creating、created、failed、deleting。
     */
    private String status;

    /**
     * 创建时间，RFC3339 UTC 串。零值为空串。
     */
    private String createTime;

    /**
     * 更新时间，RFC3339 UTC 串。零值为空串。
     */
    private String updateTime;

    public DefBriefResp setAgentId(String agentId) {
        this.agentId = agentId;
        return this;
    }

    public String getAgentId() {
        return this.agentId;
    }

    public DefBriefResp setAgentName(String agentName) {
        this.agentName = agentName;
        return this;
    }

    public String getAgentName() {
        return this.agentName;
    }

    public DefBriefResp setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public DefBriefResp setVersion(Long version) {
        this.version = version;
        return this;
    }

    public Long getVersion() {
        return this.version;
    }

    public DefBriefResp setHarnessType(String harnessType) {
        this.harnessType = harnessType;
        return this;
    }

    public String getHarnessType() {
        return this.harnessType;
    }

    public DefBriefResp setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getStatus() {
        return this.status;
    }

    public DefBriefResp setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public DefBriefResp setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }

    public String getUpdateTime() {
        return this.updateTime;
    }

    @Override
    public String toString() {
        return "DefBriefResp{" + "agentId=" + agentId + "\n" + "agentName=" + agentName + "\n" + "description=" + description + "\n" + "version=" + version + "\n" + "harnessType="
                + harnessType + "\n" + "status=" + status + "\n" + "createTime=" + createTime + "\n" + "updateTime=" + updateTime + "\n" + "}";
    }

}