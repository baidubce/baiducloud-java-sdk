package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;

public class ListEventSourceMappingsRequest extends BaseBceRequest {
    @JsonIgnore private String functionName;
    @JsonIgnore private String marker;
    @JsonIgnore private Integer maxItems;
    public String getFunctionName() {
        return functionName;
    }

    public ListEventSourceMappingsRequest setFunctionName(String value) {
        this.functionName = value;
        return this;
    }

    public String getMarker() {
        return marker;
    }

    public ListEventSourceMappingsRequest setMarker(String value) {
        this.marker = value;
        return this;
    }

    public Integer getMaxItems() {
        return maxItems;
    }

    public ListEventSourceMappingsRequest setMaxItems(Integer value) {
        this.maxItems = value;
        return this;
    }

}
