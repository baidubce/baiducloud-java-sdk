package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryAgentDetailsResponse extends BaseBceResponse {

    /**
    * 资源 ID，ag- 前缀。
    */
    private String agentId;

    /**
    * Agent 名称。
    */
    private String agentName;

    /**
    * Agent 描述，可为空串。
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
    * 创建时间，RFC3339 UTC。
    */
    private String createTime;

    /**
    * 更新时间，RFC3339 UTC。
    */
    private String updateTime;

    /**
    * Agent 状态：creating、created、failed、deleting。
    */
    private String status;

    /**
    * def
    */
    private AgentDef def;

    public String getAgentId() {
        return agentId;
    }

    public QueryAgentDetailsResponse setAgentId(String agentId) {
        this.agentId = agentId;
        return this;
    }

    public String getAgentName() {
        return agentName;
    }

    public QueryAgentDetailsResponse setAgentName(String agentName) {
        this.agentName = agentName;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public QueryAgentDetailsResponse setDescription(String description) {
        this.description = description;
        return this;
    }

    public Long getVersion() {
        return version;
    }

    public QueryAgentDetailsResponse setVersion(Long version) {
        this.version = version;
        return this;
    }

    public String getHarnessType() {
        return harnessType;
    }

    public QueryAgentDetailsResponse setHarnessType(String harnessType) {
        this.harnessType = harnessType;
        return this;
    }

    public String getCreateTime() {
        return createTime;
    }

    public QueryAgentDetailsResponse setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public QueryAgentDetailsResponse setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }

    public String getStatus() {
        return status;
    }

    public QueryAgentDetailsResponse setStatus(String status) {
        this.status = status;
        return this;
    }

    public AgentDef getDef() {
        return def;
    }

    public QueryAgentDetailsResponse setDef(AgentDef def) {
        this.def = def;
        return this;
    }

    @Override
    public String toString() {
        return "QueryAgentDetailsResponse{" + "agentId=" + agentId + "\n" + "agentName=" + agentName + "\n" + "description=" + description + "\n" + "version=" + version + "\n"
                + "harnessType=" + harnessType + "\n" + "createTime=" + createTime + "\n" + "updateTime=" + updateTime + "\n" + "status=" + status + "\n" + "def=" + def + "\n"
                + "}";
    }

}
