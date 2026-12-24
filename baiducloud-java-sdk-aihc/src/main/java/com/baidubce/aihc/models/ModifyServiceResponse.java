package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ModifyServiceResponse extends BaseBceResponse {

    /**
    * 服务ID
    */
    private String serviceId;

    /**
    * 请求唯一标识
    */
    private String requestId;

    public String getServiceId() {
        return serviceId;
    }

    public ModifyServiceResponse setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public ModifyServiceResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    @Override
    public String toString() {
        return "ModifyServiceResponse{" + "serviceId=" + serviceId + "\n" + "requestId=" + requestId + "\n" + "}";
    }

}
