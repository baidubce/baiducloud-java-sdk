package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DisableServicePodResponse extends BaseBceResponse {

    /**
    * 请求唯一标识
    */
    private String requestId;

    public String getRequestId() {
        return requestId;
    }

    public DisableServicePodResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    @Override
    public String toString() {
        return "DisableServicePodResponse{" + "requestId=" + requestId + "\n" + "}";
    }

}
