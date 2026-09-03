package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListTriggersRequest extends BaseBceRequest {

    /**
    * functionBrn
    */
    @JsonIgnore
    private String functionBrn;

    public String getFunctionBrn() {
        return functionBrn;
    }

    public ListTriggersRequest setFunctionBrn(String functionBrn) {
        this.functionBrn = functionBrn;
        return this;
    }

}
