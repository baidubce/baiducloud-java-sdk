package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryMcpToolListRequest extends BaseBceRequest {

    /**
    * 查询已保存的 MCP。与 remote 二选一。
    */
    private String mcpId;

    /**
    * remote
    */
    private McpRemote remote;

    public String getMcpId() {
        return mcpId;
    }

    public QueryMcpToolListRequest setMcpId(String mcpId) {
        this.mcpId = mcpId;
        return this;
    }

    public McpRemote getRemote() {
        return remote;
    }

    public QueryMcpToolListRequest setRemote(McpRemote remote) {
        this.remote = remote;
        return this;
    }

}
