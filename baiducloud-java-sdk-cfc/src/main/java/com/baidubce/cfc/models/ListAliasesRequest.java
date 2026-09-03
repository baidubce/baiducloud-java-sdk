package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListAliasesRequest extends BaseBceRequest {

    /**
    * functionName
    */
    @JsonIgnore
    private String functionName;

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

    public String getFunctionName() {
        return functionName;
    }

    public ListAliasesRequest setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public String getFunctionVersion() {
        return functionVersion;
    }

    public ListAliasesRequest setFunctionVersion(String functionVersion) {
        this.functionVersion = functionVersion;
        return this;
    }

    public Integer getMarker() {
        return marker;
    }

    public ListAliasesRequest setMarker(Integer marker) {
        this.marker = marker;
        return this;
    }

    public Integer getMaxItems() {
        return maxItems;
    }

    public ListAliasesRequest setMaxItems(Integer maxItems) {
        this.maxItems = maxItems;
        return this;
    }

}
