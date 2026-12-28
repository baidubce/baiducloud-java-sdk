package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AgentApiInfo {
    /**
     * Agent 服务 ID。
     */
    private String id;

    /**
     * Agent 服务名称，不能为空或仅包含空白。
     */
    private String name;

    /**
     * 服务用途说明。
     */
    private String description;

    /**
     * 包含主机名的 HTTP 或 HTTPS 地址。端口范围为 1 至 65535，默认分别为 80 和 443。
     */
    private String endpoint;

    /**
     * 网络类型。PUBLIC 表示公网，PRIVATE 表示 VPC 私网。
     */
    private String networkType;

    /**
     * privateNetwork
     */
    private AgentApiPrivateNetwork privateNetwork;

    /**
     * 调用 Agent 时附加的 HTTP 请求头。
     */
    private List<AgentApiHeader> headers;

    /**
     * 每秒最大请求数，不能为负数。默认 0，表示不限速。
     */
    private Long maxRequestsPerSecond;

    /**
     * 单次请求超时时间，单位为毫秒，必须大于 0。
     */
    private Long timeoutMilliSeconds;

    /**
     * 最大重试次数，不能为负数。默认 0，表示不重试。
     */
    private Long maxRetries;

    /**
     * 创建时间，UTC。
     */
    private String createdTimestamp;

    /**
     * 最近更新时间，UTC。
     */
    private String updatedTimestamp;

    public AgentApiInfo setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public AgentApiInfo setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public AgentApiInfo setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public AgentApiInfo setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public String getEndpoint() {
        return this.endpoint;
    }

    public AgentApiInfo setNetworkType(String networkType) {
        this.networkType = networkType;
        return this;
    }

    public String getNetworkType() {
        return this.networkType;
    }

    public AgentApiInfo setPrivateNetwork(AgentApiPrivateNetwork privateNetwork) {
        this.privateNetwork = privateNetwork;
        return this;
    }

    public AgentApiPrivateNetwork getPrivateNetwork() {
        return this.privateNetwork;
    }

    public AgentApiInfo setHeaders(List<AgentApiHeader> headers) {
        this.headers = headers;
        return this;
    }

    public List<AgentApiHeader> getHeaders() {
        return this.headers;
    }

    public AgentApiInfo setMaxRequestsPerSecond(Long maxRequestsPerSecond) {
        this.maxRequestsPerSecond = maxRequestsPerSecond;
        return this;
    }

    public Long getMaxRequestsPerSecond() {
        return this.maxRequestsPerSecond;
    }

    public AgentApiInfo setTimeoutMilliSeconds(Long timeoutMilliSeconds) {
        this.timeoutMilliSeconds = timeoutMilliSeconds;
        return this;
    }

    public Long getTimeoutMilliSeconds() {
        return this.timeoutMilliSeconds;
    }

    public AgentApiInfo setMaxRetries(Long maxRetries) {
        this.maxRetries = maxRetries;
        return this;
    }

    public Long getMaxRetries() {
        return this.maxRetries;
    }

    public AgentApiInfo setCreatedTimestamp(String createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
        return this;
    }

    public String getCreatedTimestamp() {
        return this.createdTimestamp;
    }

    public AgentApiInfo setUpdatedTimestamp(String updatedTimestamp) {
        this.updatedTimestamp = updatedTimestamp;
        return this;
    }

    public String getUpdatedTimestamp() {
        return this.updatedTimestamp;
    }

    @Override
    public String toString() {
        return "AgentApiInfo{" + "id=" + id + "\n" + "name=" + name + "\n" + "description=" + description + "\n" + "endpoint=" + endpoint + "\n" + "networkType=" + networkType
                + "\n" + "privateNetwork=" + privateNetwork + "\n" + "headers=" + headers + "\n" + "maxRequestsPerSecond=" + maxRequestsPerSecond + "\n" + "timeoutMilliSeconds="
                + timeoutMilliSeconds + "\n" + "maxRetries=" + maxRetries + "\n" + "createdTimestamp=" + createdTimestamp + "\n" + "updatedTimestamp=" + updatedTimestamp + "\n"
                + "}";
    }

}