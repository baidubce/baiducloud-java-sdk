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
    * 预留并发度，最小为 1，最大值受账号并发配额限制。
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
