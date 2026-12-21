package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateMcpResponse extends BaseBceResponse {

    /**
    * MCP 资源 ID。
    */
    private String mcpId;

    /**
    * MCP 名称。
    */
    private String name;

    /**
    * 更新后的配置版本。
    */
    private Long version;

    public String getMcpId() {
        return mcpId;
    }

    public UpdateMcpResponse setMcpId(String mcpId) {
        this.mcpId = mcpId;
        return this;
    }

    public String getName() {
        return name;
    }

    public UpdateMcpResponse setName(String name) {
        this.name = name;
        return this;
    }

    public Long getVersion() {
        return version;
    }

    public UpdateMcpResponse setVersion(Long version) {
        this.version = version;
        return this;
    }

    @Override
    public String toString() {
        return "UpdateMcpResponse{" + "mcpId=" + mcpId + "\n" + "name=" + name + "\n" + "version=" + version + "\n" + "}";
    }

}
