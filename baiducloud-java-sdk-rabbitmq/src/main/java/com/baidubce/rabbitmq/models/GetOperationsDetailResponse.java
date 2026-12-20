package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetOperationsDetailResponse extends BaseBceResponse {

    /**
    * 操作详情。
    */
    private Object operation;

    public Object getOperation() {
        return operation;
    }

    public GetOperationsDetailResponse setOperation(Object operation) {
        this.operation = operation;
        return this;
    }

    @Override
    public String toString() {
        return "GetOperationsDetailResponse{" + "operation=" + operation + "\n" + "}";
    }

}
