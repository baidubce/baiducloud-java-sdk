package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteReservedConcurrencyRequest extends BaseBceRequest {

    /**
    * functionName
    */
    @JsonIgnore
    private String functionName;

    public String getFunctionName() {
        return functionName;
    }

    public DeleteReservedConcurrencyRequest setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

}
