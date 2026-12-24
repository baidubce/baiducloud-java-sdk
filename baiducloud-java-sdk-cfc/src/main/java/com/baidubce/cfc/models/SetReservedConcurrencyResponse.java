package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SetReservedConcurrencyResponse extends BaseBceResponse {

    /**
    * 已设置的预留并发度。
    */
    @JsonProperty("ReservedConcurrentExecutions")
    private Integer reservedConcurrentExecutions;

    public Integer getReservedConcurrentExecutions() {
        return reservedConcurrentExecutions;
    }

    public SetReservedConcurrencyResponse setReservedConcurrentExecutions(Integer reservedConcurrentExecutions) {
        this.reservedConcurrentExecutions = reservedConcurrentExecutions;
        return this;
    }

    @Override
    public String toString() {
        return "SetReservedConcurrencyResponse{" + "reservedConcurrentExecutions=" + reservedConcurrentExecutions + "\n" + "}";
    }

}
