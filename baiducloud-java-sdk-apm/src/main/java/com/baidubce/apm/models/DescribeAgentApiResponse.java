package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeAgentApiResponse extends BaseBceResponse {

    /**
    * 请求是否成功。
    */
    private Boolean success;

    /**
    * 业务状态码。成功时为 OK。
    */
    private String code;

    /**
    * 错误说明，成功时可省略。
    */
    private String message;

    /**
    * 失败时返回的请求 ID。
    */
    private String requestId;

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

    public Boolean getSuccess() {
        return success;
    }

    public DescribeAgentApiResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeAgentApiResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeAgentApiResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeAgentApiResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public String getId() {
        return id;
    }

    public DescribeAgentApiResponse setId(String id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public DescribeAgentApiResponse setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public DescribeAgentApiResponse setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public DescribeAgentApiResponse setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public String getNetworkType() {
        return networkType;
    }

    public DescribeAgentApiResponse setNetworkType(String networkType) {
        this.networkType = networkType;
        return this;
    }

    public AgentApiPrivateNetwork getPrivateNetwork() {
        return privateNetwork;
    }

    public DescribeAgentApiResponse setPrivateNetwork(AgentApiPrivateNetwork privateNetwork) {
        this.privateNetwork = privateNetwork;
        return this;
    }

    public List<AgentApiHeader> getHeaders() {
        return headers;
    }

    public DescribeAgentApiResponse setHeaders(List<AgentApiHeader> headers) {
        this.headers = headers;
        return this;
    }

    public Long getMaxRequestsPerSecond() {
        return maxRequestsPerSecond;
    }

    public DescribeAgentApiResponse setMaxRequestsPerSecond(Long maxRequestsPerSecond) {
        this.maxRequestsPerSecond = maxRequestsPerSecond;
        return this;
    }

    public Long getTimeoutMilliSeconds() {
        return timeoutMilliSeconds;
    }

    public DescribeAgentApiResponse setTimeoutMilliSeconds(Long timeoutMilliSeconds) {
        this.timeoutMilliSeconds = timeoutMilliSeconds;
        return this;
    }

    public Long getMaxRetries() {
        return maxRetries;
    }

    public DescribeAgentApiResponse setMaxRetries(Long maxRetries) {
        this.maxRetries = maxRetries;
        return this;
    }

    public String getCreatedTimestamp() {
        return createdTimestamp;
    }

    public DescribeAgentApiResponse setCreatedTimestamp(String createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
        return this;
    }

    public String getUpdatedTimestamp() {
        return updatedTimestamp;
    }

    public DescribeAgentApiResponse setUpdatedTimestamp(String updatedTimestamp) {
        this.updatedTimestamp = updatedTimestamp;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeAgentApiResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n" + "id=" + id
                + "\n" + "name=" + name + "\n" + "description=" + description + "\n" + "endpoint=" + endpoint + "\n" + "networkType=" + networkType + "\n" + "privateNetwork="
                + privateNetwork + "\n" + "headers=" + headers + "\n" + "maxRequestsPerSecond=" + maxRequestsPerSecond + "\n" + "timeoutMilliSeconds=" + timeoutMilliSeconds + "\n"
                + "maxRetries=" + maxRetries + "\n" + "createdTimestamp=" + createdTimestamp + "\n" + "updatedTimestamp=" + updatedTimestamp + "\n" + "}";
    }

}
