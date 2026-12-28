package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ValidateEvaluationLLMApiRequest extends BaseBceRequest {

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

    public String getProtocol() {
        return protocol;
    }

    public ValidateEvaluationLLMApiRequest setProtocol(String protocol) {
        this.protocol = protocol;
        return this;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public ValidateEvaluationLLMApiRequest setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public String getApiKey() {
        return apiKey;
    }

    public ValidateEvaluationLLMApiRequest setApiKey(String apiKey) {
        this.apiKey = apiKey;
        return this;
    }

    public String getModelName() {
        return modelName;
    }

    public ValidateEvaluationLLMApiRequest setModelName(String modelName) {
        this.modelName = modelName;
        return this;
    }

    public Double getTimeoutSeconds() {
        return timeoutSeconds;
    }

    public ValidateEvaluationLLMApiRequest setTimeoutSeconds(Double timeoutSeconds) {
        this.timeoutSeconds = timeoutSeconds;
        return this;
    }

}
