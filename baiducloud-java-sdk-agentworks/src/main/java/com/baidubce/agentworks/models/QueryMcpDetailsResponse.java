package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryMcpDetailsResponse extends BaseBceResponse {

    /**
    * MCP 资源 ID。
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

    /**
    * remote
    */
    private McpRemoteResp remote;

    /**
    * local
    */
    private McpLocalResp local;

    public String getMcpId() {
        return mcpId;
    }

    public QueryMcpDetailsResponse setMcpId(String mcpId) {
        this.mcpId = mcpId;
        return this;
    }

    public String getName() {
        return name;
    }

    public QueryMcpDetailsResponse setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public QueryMcpDetailsResponse setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getServerType() {
        return serverType;
    }

    public QueryMcpDetailsResponse setServerType(String serverType) {
        this.serverType = serverType;
        return this;
    }

    public String getTransport() {
        return transport;
    }

    public QueryMcpDetailsResponse setTransport(String transport) {
        this.transport = transport;
        return this;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public QueryMcpDetailsResponse setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public Long getVersion() {
        return version;
    }

    public QueryMcpDetailsResponse setVersion(Long version) {
        this.version = version;
        return this;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public QueryMcpDetailsResponse setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public Long getBoundAgentNum() {
        return boundAgentNum;
    }

    public QueryMcpDetailsResponse setBoundAgentNum(Long boundAgentNum) {
        this.boundAgentNum = boundAgentNum;
        return this;
    }

    public String getCreateTime() {
        return createTime;
    }

    public QueryMcpDetailsResponse setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public QueryMcpDetailsResponse setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }

    public McpRemoteResp getRemote() {
        return remote;
    }

    public QueryMcpDetailsResponse setRemote(McpRemoteResp remote) {
        this.remote = remote;
        return this;
    }

    public McpLocalResp getLocal() {
        return local;
    }

    public QueryMcpDetailsResponse setLocal(McpLocalResp local) {
        this.local = local;
        return this;
    }

    @Override
    public String toString() {
        return "QueryMcpDetailsResponse{" + "mcpId=" + mcpId + "\n" + "name=" + name + "\n" + "description=" + description + "\n" + "serverType=" + serverType + "\n"
                + "transport=" + transport + "\n" + "enabled=" + enabled + "\n" + "version=" + version + "\n" + "endpoint=" + endpoint + "\n" + "boundAgentNum=" + boundAgentNum
                + "\n" + "createTime=" + createTime + "\n" + "updateTime=" + updateTime + "\n" + "remote=" + remote + "\n" + "local=" + local + "\n" + "}";
    }

}
