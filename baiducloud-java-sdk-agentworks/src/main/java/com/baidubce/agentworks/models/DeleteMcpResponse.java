package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteMcpResponse extends BaseBceResponse {

    /**
    * 被删除的 MCP 资源 ID。
    */
    private String mcpId;

    /**
    * 被删除的 MCP 名称。
    */
    private String name;

    /**
    * 被删除时的配置版本。
    */
    private Long version;

    public String getMcpId() {
        return mcpId;
    }

    public DeleteMcpResponse setMcpId(String mcpId) {
        this.mcpId = mcpId;
        return this;
    }

    public String getName() {
        return name;
    }

    public DeleteMcpResponse setName(String name) {
        this.name = name;
        return this;
    }

    public Long getVersion() {
        return version;
    }

    public DeleteMcpResponse setVersion(Long version) {
        this.version = version;
        return this;
    }

    @Override
    public String toString() {
        return "DeleteMcpResponse{" + "mcpId=" + mcpId + "\n" + "name=" + name + "\n" + "version=" + version + "\n" + "}";
    }

}
