package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateMcpRequest extends BaseBceRequest {

    /**
    * MCP 资源 ID（mcp- 前缀）。
    */
    private String mcpId;

    /**
    * 乐观锁版本号，传入读取到的版本。与当前版本不一致时返回 409 McpVersionConflict。
    */
    private Long version;

    /**
    * 描述，不超过 512 字符。
    */
    private String description;

    /**
    * 是否启用。
    */
    private Boolean enabled;

    /**
    * remote
    */
    private McpRemote remote;

    /**
    * local
    */
    private McpLocal local;

    public String getMcpId() {
        return mcpId;
    }

    public UpdateMcpRequest setMcpId(String mcpId) {
        this.mcpId = mcpId;
        return this;
    }

    public Long getVersion() {
        return version;
    }

    public UpdateMcpRequest setVersion(Long version) {
        this.version = version;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public UpdateMcpRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public UpdateMcpRequest setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public McpRemote getRemote() {
        return remote;
    }

    public UpdateMcpRequest setRemote(McpRemote remote) {
        this.remote = remote;
        return this;
    }

    public McpLocal getLocal() {
        return local;
    }

    public UpdateMcpRequest setLocal(McpLocal local) {
        this.local = local;
        return this;
    }

}
