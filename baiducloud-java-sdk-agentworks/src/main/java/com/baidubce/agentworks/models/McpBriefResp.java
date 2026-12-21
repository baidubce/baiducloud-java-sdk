package com.baidubce.agentworks.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class McpBriefResp {
    /**
     * MCP 资源 ID，mcp- 前缀。
     */
    private String mcpId;

    /**
     * 名称。
     */
    private String name;

    /**
     * 描述。
     */
    private String description;

    /**
     * REMOTE 或 LOCAL。
     */
    private String serverType;

    /**
     * STREAMABLE_HTTP、SSE 或 STDIO。
     */
    private String transport;

    /**
     * 是否启用。
     */
    private Boolean enabled;

    /**
     * 配置版本。
     */
    private Long version;

    /**
     * 一行摘要，远程为 url，本地为命令行。
     */
    private String endpoint;

    /**
     * 绑定该 MCP 的 Agent 数。
     */
    private Long boundAgentNum;

    /**
     * 创建时间，RFC3339 UTC。
     */
    private String createTime;

    /**
     * 更新时间，RFC3339 UTC。
     */
    private String updateTime;

    public McpBriefResp setMcpId(String mcpId) {
        this.mcpId = mcpId;
        return this;
    }

    public String getMcpId() {
        return this.mcpId;
    }

    public McpBriefResp setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public McpBriefResp setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public McpBriefResp setServerType(String serverType) {
        this.serverType = serverType;
        return this;
    }

    public String getServerType() {
        return this.serverType;
    }

    public McpBriefResp setTransport(String transport) {
        this.transport = transport;
        return this;
    }

    public String getTransport() {
        return this.transport;
    }

    public McpBriefResp setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public Boolean getEnabled() {
        return this.enabled;
    }

    public McpBriefResp setVersion(Long version) {
        this.version = version;
        return this;
    }

    public Long getVersion() {
        return this.version;
    }

    public McpBriefResp setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public String getEndpoint() {
        return this.endpoint;
    }

    public McpBriefResp setBoundAgentNum(Long boundAgentNum) {
        this.boundAgentNum = boundAgentNum;
        return this;
    }

    public Long getBoundAgentNum() {
        return this.boundAgentNum;
    }

    public McpBriefResp setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public McpBriefResp setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }

    public String getUpdateTime() {
        return this.updateTime;
    }

    @Override
    public String toString() {
        return "McpBriefResp{" + "mcpId=" + mcpId + "\n" + "name=" + name + "\n" + "description=" + description + "\n" + "serverType=" + serverType + "\n" + "transport="
                + transport + "\n" + "enabled=" + enabled + "\n" + "version=" + version + "\n" + "endpoint=" + endpoint + "\n" + "boundAgentNum=" + boundAgentNum + "\n"
                + "createTime=" + createTime + "\n" + "updateTime=" + updateTime + "\n" + "}";
    }

}