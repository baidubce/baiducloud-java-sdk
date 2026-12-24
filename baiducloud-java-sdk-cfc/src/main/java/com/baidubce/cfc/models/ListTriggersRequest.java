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

    /**
    * scopeType
    */
    @JsonIgnore
    private String scopeType;

    public String getFunctionBrn() {
        return functionBrn;
    }

    public ListTriggersRequest setFunctionBrn(String functionBrn) {
        this.functionBrn = functionBrn;
        return this;
    }

    public String getScopeType() {
        return scopeType;
    }

    public ListTriggersRequest setScopeType(String scopeType) {
        this.scopeType = scopeType;
        return this;
    }

}
