package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetOrderStatusRequest extends BaseBceRequest {

    /**
    * orderId
    */
    @JsonIgnore
    private String orderId;

    public String getOrderId() {
        return orderId;
    }

    public GetOrderStatusRequest setOrderId(String orderId) {
        this.orderId = orderId;
        return this;
    }

}
