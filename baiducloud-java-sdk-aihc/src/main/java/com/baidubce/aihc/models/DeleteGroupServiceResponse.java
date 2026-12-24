package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteGroupServiceResponse extends BaseBceResponse {

    /**
    * 唯一标识请求，用于日志排查
    */
    private String requestId;

    public String getRequestId() {
        return requestId;
    }

    public DeleteGroupServiceResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    @Override
    public String toString() {
        return "DeleteGroupServiceResponse{" + "requestId=" + requestId + "\n" + "}";
    }

}
