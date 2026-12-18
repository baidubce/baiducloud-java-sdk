package com.baidubce.rocketmq.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteClusterResponse extends BaseBceResponse {

    /**
    * 请求 ID。
    */
    private String requestId;

    /**
    * 请求结果，`success` 表示成功。
    */
    private String result;

    public String getRequestId() {
        return requestId;
    }

    public DeleteClusterResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public String getResult() {
        return result;
    }

    public DeleteClusterResponse setResult(String result) {
        this.result = result;
        return this;
    }

    @Override
    public String toString() {
        return "DeleteClusterResponse{" + "requestId=" + requestId + "\n" + "result=" + result + "\n" + "}";
    }

}
