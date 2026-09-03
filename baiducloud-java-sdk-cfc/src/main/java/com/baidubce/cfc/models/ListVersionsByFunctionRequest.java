package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListVersionsByFunctionRequest extends BaseBceRequest {

    /**
    * functionName
    */
    @JsonIgnore
    private String functionName;

    /**
    * marker
    */
    @JsonIgnore
    private Integer marker;

    /**
    * maxItems
    */
    @JsonIgnore
    private Integer maxItems;

    public String getFunctionName() {
        return functionName;
    }

    public ListVersionsByFunctionRequest setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public Integer getMarker() {
        return marker;
    }

    public ListVersionsByFunctionRequest setMarker(Integer marker) {
        this.marker = marker;
        return this;
    }

    public Integer getMaxItems() {
        return maxItems;
    }

    public ListVersionsByFunctionRequest setMaxItems(Integer maxItems) {
        this.maxItems = maxItems;
        return this;
    }

}
