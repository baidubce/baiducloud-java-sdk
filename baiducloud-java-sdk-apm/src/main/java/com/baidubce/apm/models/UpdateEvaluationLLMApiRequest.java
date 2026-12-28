package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateEvaluationLLMApiRequest extends BaseBceRequest {

    /**
    * 评估模型服务 ID。
    */
    private String id;

    /**
    * API名称，不传保留原名，传了按新名重新校验唯一性。
    */
    private String name;

    /**
    * API描述。
    */
    private String description;

    /**
    * 协议，可选项为 OPEN_AI - OpenAI兼容协议。
    */
    private String protocol;

    /**
    * API endpoint，必须以http://或https://开头。
    */
    private String endpoint;

    /**
    * 模型服务的访问密钥。请替换为有效的密钥，更新时须重新提供。
    */
    private String apiKey;

    /**
    * 模型名称。
    */
    private String modelName;

    /**
    * 调用超时阈值，单位为秒，取值(0, 300]，不传或传0取默认值30。
    */
    private Double timeoutSeconds;

    /**
    * 最大输入token数，必须大于0，不传或传0取默认值4000。
    */
    private Integer maxPromptTokenCount;

    /**
    * 最大输出token数，必须大于0，不传或传0取默认值1000。
    */
    private Integer maxCompletionTokenCount;

    public String getId() {
        return id;
    }

    public UpdateEvaluationLLMApiRequest setId(String id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public UpdateEvaluationLLMApiRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public UpdateEvaluationLLMApiRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getProtocol() {
        return protocol;
    }

    public UpdateEvaluationLLMApiRequest setProtocol(String protocol) {
        this.protocol = protocol;
        return this;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public UpdateEvaluationLLMApiRequest setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public String getApiKey() {
        return apiKey;
    }

    public UpdateEvaluationLLMApiRequest setApiKey(String apiKey) {
        this.apiKey = apiKey;
        return this;
    }

    public String getModelName() {
        return modelName;
    }

    public UpdateEvaluationLLMApiRequest setModelName(String modelName) {
        this.modelName = modelName;
        return this;
    }

    public Double getTimeoutSeconds() {
        return timeoutSeconds;
    }

    public UpdateEvaluationLLMApiRequest setTimeoutSeconds(Double timeoutSeconds) {
        this.timeoutSeconds = timeoutSeconds;
        return this;
    }

    public Integer getMaxPromptTokenCount() {
        return maxPromptTokenCount;
    }

    public UpdateEvaluationLLMApiRequest setMaxPromptTokenCount(Integer maxPromptTokenCount) {
        this.maxPromptTokenCount = maxPromptTokenCount;
        return this;
    }

    public Integer getMaxCompletionTokenCount() {
        return maxCompletionTokenCount;
    }

    public UpdateEvaluationLLMApiRequest setMaxCompletionTokenCount(Integer maxCompletionTokenCount) {
        this.maxCompletionTokenCount = maxCompletionTokenCount;
        return this;
    }

}
