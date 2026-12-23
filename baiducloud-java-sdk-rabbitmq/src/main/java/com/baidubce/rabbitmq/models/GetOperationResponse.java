package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetOperationResponse extends BaseBceResponse {

    /**
    * operation
    */
    private OperationDetail operation;

    public OperationDetail getOperation() {
        return operation;
    }

    public GetOperationResponse setOperation(OperationDetail operation) {
        this.operation = operation;
        return this;
    }

    @Override
    public String toString() {
        return "GetOperationResponse{" + "operation=" + operation + "\n" + "}";
    }

}
