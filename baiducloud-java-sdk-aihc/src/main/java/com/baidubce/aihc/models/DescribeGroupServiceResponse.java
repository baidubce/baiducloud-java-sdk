package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeGroupServiceResponse extends BaseBceResponse {

    /**
    * 唯一标识请求，用于日志排查
    */
    private String requestId;

    /**
    * serviceGroup
    */
    private ServiceGroupDetail serviceGroup;

    public String getRequestId() {
        return requestId;
    }

    public DescribeGroupServiceResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public ServiceGroupDetail getServiceGroup() {
        return serviceGroup;
    }

    public DescribeGroupServiceResponse setServiceGroup(ServiceGroupDetail serviceGroup) {
        this.serviceGroup = serviceGroup;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeGroupServiceResponse{" + "requestId=" + requestId + "\n" + "serviceGroup=" + serviceGroup + "\n" + "}";
    }

}
