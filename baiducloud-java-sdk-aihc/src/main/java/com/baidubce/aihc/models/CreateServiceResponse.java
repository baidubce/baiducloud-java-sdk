package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateServiceResponse extends BaseBceResponse {

    /**
    * 标识唯一请求，用于日志排查，在body返回
    */
    private String requestId;

    /**
    * 服务ID
    */
    private String serviceId;

    public String getRequestId() {
        return requestId;
    }

    public CreateServiceResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public String getServiceId() {
        return serviceId;
    }

    public CreateServiceResponse setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }

    @Override
    public String toString() {
        return "CreateServiceResponse{" + "requestId=" + requestId + "\n" + "serviceId=" + serviceId + "\n" + "}";
    }

}
