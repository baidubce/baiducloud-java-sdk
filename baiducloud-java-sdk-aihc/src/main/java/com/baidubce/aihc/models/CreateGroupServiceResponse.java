package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateGroupServiceResponse extends BaseBceResponse {

    /**
    * 唯一标识请求，用于日志排查
    */
    private String requestId;

    /**
    * 服务组 ID，后续查询、删除、鉴权开关都用它
    */
    private String serviceGroupId;

    public String getRequestId() {
        return requestId;
    }

    public CreateGroupServiceResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public String getServiceGroupId() {
        return serviceGroupId;
    }

    public CreateGroupServiceResponse setServiceGroupId(String serviceGroupId) {
        this.serviceGroupId = serviceGroupId;
        return this;
    }

    @Override
    public String toString() {
        return "CreateGroupServiceResponse{" + "requestId=" + requestId + "\n" + "serviceGroupId=" + serviceGroupId + "\n" + "}";
    }

}
