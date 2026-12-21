package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteModelServiceResponse extends BaseBceResponse {

    /**
    * 被删除的自建模型资源 ID。
    */
    private String serviceId;

    /**
    * 被删除的模型名称。
    */
    private String modelName;

    public String getServiceId() {
        return serviceId;
    }

    public DeleteModelServiceResponse setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }

    public String getModelName() {
        return modelName;
    }

    public DeleteModelServiceResponse setModelName(String modelName) {
        this.modelName = modelName;
        return this;
    }

    @Override
    public String toString() {
        return "DeleteModelServiceResponse{" + "serviceId=" + serviceId + "\n" + "modelName=" + modelName + "\n" + "}";
    }

}
