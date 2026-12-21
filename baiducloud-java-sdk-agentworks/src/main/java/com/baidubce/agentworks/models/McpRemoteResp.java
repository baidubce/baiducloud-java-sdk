package com.baidubce.agentworks.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class McpRemoteResp {
    /**
     * 远程 MCP 服务地址。
     */
    private String url;

    /**
     * 请求头列表，结构见 McpKVResp。
     */
    private List<McpKVResp> headers;

    public McpRemoteResp setUrl(String url) {
        this.url = url;
        return this;
    }

    public String getUrl() {
        return this.url;
    }

    public McpRemoteResp setHeaders(List<McpKVResp> headers) {
        this.headers = headers;
        return this;
    }

    public List<McpKVResp> getHeaders() {
        return this.headers;
    }

    @Override
    public String toString() {
        return "McpRemoteResp{" + "url=" + url + "\n" + "headers=" + headers + "\n" + "}";
    }

}