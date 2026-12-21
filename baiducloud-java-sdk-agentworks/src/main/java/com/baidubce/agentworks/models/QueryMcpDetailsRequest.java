package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryMcpDetailsRequest extends BaseBceRequest {

    /**
    * MCP 资源 ID（mcp- 前缀）。
    */
    private String mcpId;

    public String getMcpId() {
        return mcpId;
    }

    public QueryMcpDetailsRequest setMcpId(String mcpId) {
        this.mcpId = mcpId;
        return this;
    }

}
