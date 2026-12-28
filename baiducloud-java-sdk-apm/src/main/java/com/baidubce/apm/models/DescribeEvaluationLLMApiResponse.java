package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeEvaluationLLMApiResponse extends BaseBceResponse {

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
    * 评估模型服务 ID。
    */
    private String id;

    /**
    * API名称。
    */
    private String name;

    /**
    * API描述。
    */
    private String description;

    /**
    * 创建时间，使用 UTC 时间。
    */
    private String createdTimestamp;

    /**
    * 最近更新时间，使用 UTC 时间。
    */
    private String updatedTimestamp;

    /**
    * LLM API来源，可选项为 BUILTIN - 系统预置 CUSTOM - 用户自定义。
    */
    private String source;

    /**
    * 协议，可选项为 OPEN_AI - OpenAI兼容协议。
    */
    private String protocol;

    /**
    * API endpoint，source=CUSTOM时返回，source=BUILTIN时不返回。
    */
    private String endpoint;

    /**
    * 自定义模型服务的访问凭据，请妥善保管，预置服务省略。
    */
    private String apiKey;

    /**
    * 模型名称。
    */
    private String modelName;

    /**
    * 调用超时阈值，单位为秒。
    */
    private Double timeoutSeconds;

    /**
    * 最大输入token数。
    */
    private Integer maxPromptTokenCount;

    /**
    * 最大输出token数。
    */
    private Integer maxCompletionTokenCount;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeEvaluationLLMApiResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeEvaluationLLMApiResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeEvaluationLLMApiResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeEvaluationLLMApiResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public String getId() {
        return id;
    }

    public DescribeEvaluationLLMApiResponse setId(String id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public DescribeEvaluationLLMApiResponse setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public DescribeEvaluationLLMApiResponse setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getCreatedTimestamp() {
        return createdTimestamp;
    }

    public DescribeEvaluationLLMApiResponse setCreatedTimestamp(String createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
        return this;
    }

    public String getUpdatedTimestamp() {
        return updatedTimestamp;
    }

    public DescribeEvaluationLLMApiResponse setUpdatedTimestamp(String updatedTimestamp) {
        this.updatedTimestamp = updatedTimestamp;
        return this;
    }

    public String getSource() {
        return source;
    }

    public DescribeEvaluationLLMApiResponse setSource(String source) {
        this.source = source;
        return this;
    }

    public String getProtocol() {
        return protocol;
    }

    public DescribeEvaluationLLMApiResponse setProtocol(String protocol) {
        this.protocol = protocol;
        return this;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public DescribeEvaluationLLMApiResponse setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public String getApiKey() {
        return apiKey;
    }

    public DescribeEvaluationLLMApiResponse setApiKey(String apiKey) {
        this.apiKey = apiKey;
        return this;
    }

    public String getModelName() {
        return modelName;
    }

    public DescribeEvaluationLLMApiResponse setModelName(String modelName) {
        this.modelName = modelName;
        return this;
    }

    public Double getTimeoutSeconds() {
        return timeoutSeconds;
    }

    public DescribeEvaluationLLMApiResponse setTimeoutSeconds(Double timeoutSeconds) {
        this.timeoutSeconds = timeoutSeconds;
        return this;
    }

    public Integer getMaxPromptTokenCount() {
        return maxPromptTokenCount;
    }

    public DescribeEvaluationLLMApiResponse setMaxPromptTokenCount(Integer maxPromptTokenCount) {
        this.maxPromptTokenCount = maxPromptTokenCount;
        return this;
    }

    public Integer getMaxCompletionTokenCount() {
        return maxCompletionTokenCount;
    }

    public DescribeEvaluationLLMApiResponse setMaxCompletionTokenCount(Integer maxCompletionTokenCount) {
        this.maxCompletionTokenCount = maxCompletionTokenCount;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeEvaluationLLMApiResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n" + "id="
                + id + "\n" + "name=" + name + "\n" + "description=" + description + "\n" + "createdTimestamp=" + createdTimestamp + "\n" + "updatedTimestamp=" + updatedTimestamp
                + "\n" + "source=" + source + "\n" + "protocol=" + protocol + "\n" + "endpoint=" + endpoint + "\n" + "apiKey=" + apiKey + "\n" + "modelName=" + modelName + "\n"
                + "timeoutSeconds=" + timeoutSeconds + "\n" + "maxPromptTokenCount=" + maxPromptTokenCount + "\n" + "maxCompletionTokenCount=" + maxCompletionTokenCount + "\n"
                + "}";
    }

}
