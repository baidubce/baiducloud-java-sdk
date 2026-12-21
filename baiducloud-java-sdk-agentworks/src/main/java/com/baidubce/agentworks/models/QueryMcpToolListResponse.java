package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryMcpToolListResponse extends BaseBceResponse {

    /**
    * REMOTE 表示实时拉取成功；UNAVAILABLE 表示本地命令需在会话沙箱中运行，无法预先获取。
    */
    private String source;

    /**
    * 工具定义列表。
    */
    private List<ToolDef> tools;

    public String getSource() {
        return source;
    }

    public QueryMcpToolListResponse setSource(String source) {
        this.source = source;
        return this;
    }

    public List<ToolDef> getTools() {
        return tools;
    }

    public QueryMcpToolListResponse setTools(List<ToolDef> tools) {
        this.tools = tools;
        return this;
    }

    @Override
    public String toString() {
        return "QueryMcpToolListResponse{" + "source=" + source + "\n" + "tools=" + tools + "\n" + "}";
    }

}
