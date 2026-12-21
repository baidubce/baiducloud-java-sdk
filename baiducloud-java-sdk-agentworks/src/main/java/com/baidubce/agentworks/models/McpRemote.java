package com.baidubce.agentworks.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class McpRemote {
    /**
     * STREAMABLE_HTTP 或 SSE。
     */
    private String transport;

    /**
     * 远程 MCP 服务地址。
     */
    private String url;

    /**
     * 请求头列表，结构见 KeyValue。值加密存储，只返回脱敏值。
     */
    private List<KeyValue> headers;

    public McpRemote setTransport(String transport) {
        this.transport = transport;
        return this;
    }

    public String getTransport() {
        return this.transport;
    }

    public McpRemote setUrl(String url) {
        this.url = url;
        return this;
    }

    public String getUrl() {
        return this.url;
    }

    public McpRemote setHeaders(List<KeyValue> headers) {
        this.headers = headers;
        return this;
    }

    public List<KeyValue> getHeaders() {
        return this.headers;
    }

    @Override
    public String toString() {
        return "McpRemote{" + "transport=" + transport + "\n" + "url=" + url + "\n" + "headers=" + headers + "\n" + "}";
    }

}