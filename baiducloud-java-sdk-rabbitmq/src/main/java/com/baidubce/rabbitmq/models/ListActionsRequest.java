package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListActionsRequest extends BaseBceRequest {

    /**
    * clusterId
    */
    @JsonIgnore
    private String clusterId;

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

    /**
    * name
    */
    @JsonIgnore
    private String name;

    public String getClusterId() {
        return clusterId;
    }

    public ListActionsRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    public String getMarker() {
        return marker;
    }

    public ListActionsRequest setMarker(String marker) {
        this.marker = marker;
        return this;
    }

    public Integer getMaxKeys() {
        return maxKeys;
    }

    public ListActionsRequest setMaxKeys(Integer maxKeys) {
        this.maxKeys = maxKeys;
        return this;
    }

    public String getName() {
        return name;
    }

    public ListActionsRequest setName(String name) {
        this.name = name;
        return this;
    }

}
