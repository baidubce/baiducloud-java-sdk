package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateMcpResponse extends BaseBceResponse {

    /**
    * MCP 资源 ID，mcp- 前缀。
    */
    private String mcpId;

    /**
    * MCP 名称。
    */
    private String name;

    /**
    * 配置版本，初始为 1。
    */
    private Long version;

    public String getMcpId() {
        return mcpId;
    }

    public CreateMcpResponse setMcpId(String mcpId) {
        this.mcpId = mcpId;
        return this;
    }

    public String getName() {
        return name;
    }

    public CreateMcpResponse setName(String name) {
        this.name = name;
        return this;
    }

    public Long getVersion() {
        return version;
    }

    public CreateMcpResponse setVersion(Long version) {
        this.version = version;
        return this;
    }

    @Override
    public String toString() {
        return "CreateMcpResponse{" + "mcpId=" + mcpId + "\n" + "name=" + name + "\n" + "version=" + version + "\n" + "}";
    }

}
