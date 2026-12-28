package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateAgentApiRequest extends BaseBceRequest {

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

    public String getId() {
        return id;
    }

    public UpdateAgentApiRequest setId(String id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public UpdateAgentApiRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public UpdateAgentApiRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public UpdateAgentApiRequest setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public String getNetworkType() {
        return networkType;
    }

    public UpdateAgentApiRequest setNetworkType(String networkType) {
        this.networkType = networkType;
        return this;
    }

    public AgentApiPrivateNetwork getPrivateNetwork() {
        return privateNetwork;
    }

    public UpdateAgentApiRequest setPrivateNetwork(AgentApiPrivateNetwork privateNetwork) {
        this.privateNetwork = privateNetwork;
        return this;
    }

    public List<AgentApiHeader> getHeaders() {
        return headers;
    }

    public UpdateAgentApiRequest setHeaders(List<AgentApiHeader> headers) {
        this.headers = headers;
        return this;
    }

    public Long getMaxRequestsPerSecond() {
        return maxRequestsPerSecond;
    }

    public UpdateAgentApiRequest setMaxRequestsPerSecond(Long maxRequestsPerSecond) {
        this.maxRequestsPerSecond = maxRequestsPerSecond;
        return this;
    }

    public Long getTimeoutMilliSeconds() {
        return timeoutMilliSeconds;
    }

    public UpdateAgentApiRequest setTimeoutMilliSeconds(Long timeoutMilliSeconds) {
        this.timeoutMilliSeconds = timeoutMilliSeconds;
        return this;
    }

    public Long getMaxRetries() {
        return maxRetries;
    }

    public UpdateAgentApiRequest setMaxRetries(Long maxRetries) {
        this.maxRetries = maxRetries;
        return this;
    }

}
