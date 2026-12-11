package com.baidubce.nds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListMirrorSessionsRequest extends BaseBceRequest {

    /**
    * sourceType
    */
    @JsonIgnore
    private String sourceType;

    /**
    * marker
    */
    @JsonIgnore
    private String marker;

    /**
    * maxKeys
    */
    @JsonIgnore
    private Integer maxKeys;

    public String getSourceType() {
        return sourceType;
    }

    public ListMirrorSessionsRequest setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }

    public String getMarker() {
        return marker;
    }

    public ListMirrorSessionsRequest setMarker(String marker) {
        this.marker = marker;
        return this;
    }

    public Integer getMaxKeys() {
        return maxKeys;
    }

    public ListMirrorSessionsRequest setMaxKeys(Integer maxKeys) {
        this.maxKeys = maxKeys;
        return this;
    }

}
