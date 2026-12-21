package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CheckModelConnectivityRequest extends BaseBceRequest {

    /**
    * 检测已保存的模型服务，并回写检测结果。与 baseURL、apiKey 二选一。
    */
    private String serviceId;

    /**
    * 未传 serviceId 时按临时参数即时探测，不落库。
    */
    private String baseURL;

    /**
    * 同上，与 baseURL 配套传入。
    */
    private String apiKey;

    public String getServiceId() {
        return serviceId;
    }

    public CheckModelConnectivityRequest setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }

    public String getBaseURL() {
        return baseURL;
    }

    public CheckModelConnectivityRequest setBaseURL(String baseURL) {
        this.baseURL = baseURL;
        return this;
    }

    public String getApiKey() {
        return apiKey;
    }

    public CheckModelConnectivityRequest setApiKey(String apiKey) {
        this.apiKey = apiKey;
        return this;
    }

}
