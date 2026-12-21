package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateModelServiceResponse extends BaseBceResponse {

    /**
    * 自建模型资源 ID，ms- 前缀。
    */
    private String serviceId;

    /**
    * 模型名称。
    */
    private String modelName;

    /**
    * 固定为 CUSTOM_ENDPOINT。
    */
    private String source;

    public String getServiceId() {
        return serviceId;
    }

    public CreateModelServiceResponse setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }

    public String getModelName() {
        return modelName;
    }

    public CreateModelServiceResponse setModelName(String modelName) {
        this.modelName = modelName;
        return this;
    }

    public String getSource() {
        return source;
    }

    public CreateModelServiceResponse setSource(String source) {
        this.source = source;
        return this;
    }

    @Override
    public String toString() {
        return "CreateModelServiceResponse{" + "serviceId=" + serviceId + "\n" + "modelName=" + modelName + "\n" + "source=" + source + "\n" + "}";
    }

}
