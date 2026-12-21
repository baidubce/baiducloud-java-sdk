package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateModelServiceRequest extends BaseBceRequest {

    /**
    * 仅支持 CUSTOM_ENDPOINT；其他取值返回 400。
    */
    private String source;

    /**
    * 模型名称，1~40 字符，账号内唯一，且不得与星点模型重名。创建后不可修改。
    */
    private String modelName;

    /**
    * 运行期发给下游的 model 参数，不超过 128 字符；为空时运行期取 modelName。
    */
    private String downstreamModelId;

    /**
    * 模型服务地址，必须为 https 公网地址，不超过 512 字符。拒绝回环、私网、链路本地等非公网地址。
    */
    private String baseURL;

    /**
    * 模型服务凭据，不超过 512 字节，加密存储，响应和列表均不回显。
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

    public String getSource() {
        return source;
    }

    public CreateModelServiceRequest setSource(String source) {
        this.source = source;
        return this;
    }

    public String getModelName() {
        return modelName;
    }

    public CreateModelServiceRequest setModelName(String modelName) {
        this.modelName = modelName;
        return this;
    }

    public String getDownstreamModelId() {
        return downstreamModelId;
    }

    public CreateModelServiceRequest setDownstreamModelId(String downstreamModelId) {
        this.downstreamModelId = downstreamModelId;
        return this;
    }

    public String getBaseURL() {
        return baseURL;
    }

    public CreateModelServiceRequest setBaseURL(String baseURL) {
        this.baseURL = baseURL;
        return this;
    }

    public String getApiKey() {
        return apiKey;
    }

    public CreateModelServiceRequest setApiKey(String apiKey) {
        this.apiKey = apiKey;
        return this;
    }

    public Integer getContextWindow() {
        return contextWindow;
    }

    public CreateModelServiceRequest setContextWindow(Integer contextWindow) {
        this.contextWindow = contextWindow;
        return this;
    }

    public Integer getMaxOutput() {
        return maxOutput;
    }

    public CreateModelServiceRequest setMaxOutput(Integer maxOutput) {
        this.maxOutput = maxOutput;
        return this;
    }

}
