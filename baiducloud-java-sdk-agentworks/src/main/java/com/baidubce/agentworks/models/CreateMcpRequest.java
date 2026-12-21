package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateMcpRequest extends BaseBceRequest {

    /**
    * MCP 名称，1~32 字符，以字母或数字开头，只含小写字母、数字与中划线（不允许下划线），创建后不可修改。名称会拼进工具名 mcp__&lt;name&gt;__&lt;tool&gt;。部分名称为平台保留，不可使用。
    */
    private String name;

    /**
    * 描述，不超过 512 字符。
    */
    private String description;

    /**
    * REMOTE 或 LOCAL，创建后不可修改。
    */
    private String serverType;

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

    public String getName() {
        return name;
    }

    public CreateMcpRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateMcpRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getServerType() {
        return serverType;
    }

    public CreateMcpRequest setServerType(String serverType) {
        this.serverType = serverType;
        return this;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public CreateMcpRequest setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public McpRemote getRemote() {
        return remote;
    }

    public CreateMcpRequest setRemote(McpRemote remote) {
        this.remote = remote;
        return this;
    }

    public McpLocal getLocal() {
        return local;
    }

    public CreateMcpRequest setLocal(McpLocal local) {
        this.local = local;
        return this;
    }

}
