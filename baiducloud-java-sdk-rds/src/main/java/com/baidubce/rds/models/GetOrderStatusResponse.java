package com.baidubce.rds.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetOrderStatusResponse extends BaseBceResponse {

    /**
    * 订单状态
    */
    private String status;

    public String getStatus() {
        return status;
    }

    public GetOrderStatusResponse setStatus(String status) {
        this.status = status;
        return this;
    }

    @Override
    public String toString() {
        return "GetOrderStatusResponse{" + "status=" + status + "\n" + "}";
    }

}
