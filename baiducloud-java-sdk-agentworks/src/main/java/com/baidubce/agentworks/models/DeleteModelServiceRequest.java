package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteModelServiceRequest extends BaseBceRequest {

    /**
    * 自建模型资源 ID（ms- 前缀）。
    */
    private String serviceId;

    public String getServiceId() {
        return serviceId;
    }

    public DeleteModelServiceRequest setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }

}
