package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateModelServiceRequest extends BaseBceRequest {

    /**
    * 自建模型资源 ID（ms- 前缀）。
    */
    private String serviceId;

    /**
    * 运行期发给下游的 model 参数，不超过 128 字符。
    */
    private String downstreamModelId;

    /**
    * 模型服务地址，必须为 https 公网地址，不超过 512 字符。
    */
    private String baseURL;

    /**
    * 模型服务凭据，不超过 512 字节。传空或省略表示保留原值。
    */
    private String apiKey;

    /**
    * 上下文窗口 token 数，必须为正整数。
    */
    private Integer contextWindow;

    /**
    * 单次回复最大输出 token 数，必须为正整数且不超过 contextWindow。
    */
    private Integer maxOutput;

    public String getServiceId() {
        return serviceId;
    }

    public UpdateModelServiceRequest setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }

    public String getDownstreamModelId() {
        return downstreamModelId;
    }

    public UpdateModelServiceRequest setDownstreamModelId(String downstreamModelId) {
        this.downstreamModelId = downstreamModelId;
        return this;
    }

    public String getBaseURL() {
        return baseURL;
    }

    public UpdateModelServiceRequest setBaseURL(String baseURL) {
        this.baseURL = baseURL;
        return this;
    }

    public String getApiKey() {
        return apiKey;
    }

    public UpdateModelServiceRequest setApiKey(String apiKey) {
        this.apiKey = apiKey;
        return this;
    }

    public Integer getContextWindow() {
        return contextWindow;
    }

    public UpdateModelServiceRequest setContextWindow(Integer contextWindow) {
        this.contextWindow = contextWindow;
        return this;
    }

    public Integer getMaxOutput() {
        return maxOutput;
    }

    public UpdateModelServiceRequest setMaxOutput(Integer maxOutput) {
        this.maxOutput = maxOutput;
        return this;
    }

}
