package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListFunctionsRequest extends BaseBceRequest {

    /**
    * functionVersion
    */
    @JsonIgnore
    private String functionVersion;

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

    public String getFunctionVersion() {
        return functionVersion;
    }

    public ListFunctionsRequest setFunctionVersion(String functionVersion) {
        this.functionVersion = functionVersion;
        return this;
    }

    public Integer getMarker() {
        return marker;
    }

    public ListFunctionsRequest setMarker(Integer marker) {
        this.marker = marker;
        return this;
    }

    public Integer getMaxItems() {
        return maxItems;
    }

    public ListFunctionsRequest setMaxItems(Integer maxItems) {
        this.maxItems = maxItems;
        return this;
    }

}
