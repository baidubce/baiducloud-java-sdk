package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SetReservedConcurrencyRequest extends BaseBceRequest {

    /**
    * functionName
    */
    @JsonIgnore
    private String functionName;

    /**
    * 函数预留并发度，并发度为函数可以并发执行的数量上限。当前账户的总并发度限额为100，已预留给函数的额度为0，剩余额度由非预留并发函数共享。 如需提高并发度限额，请提交工单申请。
    */
    @JsonProperty("ReservedConcurrentExecutions")
    private Integer reservedConcurrentExecutions;

    public String getFunctionName() {
        return functionName;
    }

    public SetReservedConcurrencyRequest setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public Integer getReservedConcurrentExecutions() {
        return reservedConcurrentExecutions;
    }

    public SetReservedConcurrencyRequest setReservedConcurrentExecutions(Integer reservedConcurrentExecutions) {
        this.reservedConcurrentExecutions = reservedConcurrentExecutions;
        return this;
    }

}
