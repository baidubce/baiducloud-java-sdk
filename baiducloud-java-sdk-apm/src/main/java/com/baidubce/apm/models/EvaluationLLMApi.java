package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvaluationLLMApi {
    /**
     * 评估模型服务 ID。
     */
    private String id;

    /**
     * 评估模型服务名称。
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
     * API endpoint，source=BUILTIN时不返回。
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

    public EvaluationLLMApi setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public EvaluationLLMApi setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public EvaluationLLMApi setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public EvaluationLLMApi setCreatedTimestamp(String createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
        return this;
    }

    public String getCreatedTimestamp() {
        return this.createdTimestamp;
    }

    public EvaluationLLMApi setUpdatedTimestamp(String updatedTimestamp) {
        this.updatedTimestamp = updatedTimestamp;
        return this;
    }

    public String getUpdatedTimestamp() {
        return this.updatedTimestamp;
    }

    public EvaluationLLMApi setSource(String source) {
        this.source = source;
        return this;
    }

    public String getSource() {
        return this.source;
    }

    public EvaluationLLMApi setProtocol(String protocol) {
        this.protocol = protocol;
        return this;
    }

    public String getProtocol() {
        return this.protocol;
    }

    public EvaluationLLMApi setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public String getEndpoint() {
        return this.endpoint;
    }

    public EvaluationLLMApi setApiKey(String apiKey) {
        this.apiKey = apiKey;
        return this;
    }

    public String getApiKey() {
        return this.apiKey;
    }

    public EvaluationLLMApi setModelName(String modelName) {
        this.modelName = modelName;
        return this;
    }

    public String getModelName() {
        return this.modelName;
    }

    public EvaluationLLMApi setTimeoutSeconds(Double timeoutSeconds) {
        this.timeoutSeconds = timeoutSeconds;
        return this;
    }

    public Double getTimeoutSeconds() {
        return this.timeoutSeconds;
    }

    public EvaluationLLMApi setMaxPromptTokenCount(Integer maxPromptTokenCount) {
        this.maxPromptTokenCount = maxPromptTokenCount;
        return this;
    }

    public Integer getMaxPromptTokenCount() {
        return this.maxPromptTokenCount;
    }

    public EvaluationLLMApi setMaxCompletionTokenCount(Integer maxCompletionTokenCount) {
        this.maxCompletionTokenCount = maxCompletionTokenCount;
        return this;
    }

    public Integer getMaxCompletionTokenCount() {
        return this.maxCompletionTokenCount;
    }

    @Override
    public String toString() {
        return "EvaluationLLMApi{" + "id=" + id + "\n" + "name=" + name + "\n" + "description=" + description + "\n" + "createdTimestamp=" + createdTimestamp + "\n"
                + "updatedTimestamp=" + updatedTimestamp + "\n" + "source=" + source + "\n" + "protocol=" + protocol + "\n" + "endpoint=" + endpoint + "\n" + "apiKey=" + apiKey
                + "\n" + "modelName=" + modelName + "\n" + "timeoutSeconds=" + timeoutSeconds + "\n" + "maxPromptTokenCount=" + maxPromptTokenCount + "\n"
                + "maxCompletionTokenCount=" + maxCompletionTokenCount + "\n" + "}";
    }

}