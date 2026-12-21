package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateModelServiceResponse extends BaseBceResponse {

    /**
    * 自建模型资源 ID。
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

    public UpdateModelServiceResponse setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }

    public String getModelName() {
        return modelName;
    }

    public UpdateModelServiceResponse setModelName(String modelName) {
        this.modelName = modelName;
        return this;
    }

    public String getSource() {
        return source;
    }

    public UpdateModelServiceResponse setSource(String source) {
        this.source = source;
        return this;
    }

    @Override
    public String toString() {
        return "UpdateModelServiceResponse{" + "serviceId=" + serviceId + "\n" + "modelName=" + modelName + "\n" + "source=" + source + "\n" + "}";
    }

}
