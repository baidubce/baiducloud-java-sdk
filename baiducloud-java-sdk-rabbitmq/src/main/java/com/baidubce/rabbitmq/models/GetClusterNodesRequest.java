package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetClusterNodesRequest extends BaseBceRequest {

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
    * state
    */
    @JsonIgnore
    private String state;

    public String getClusterId() {
        return clusterId;
    }

    public GetClusterNodesRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    public String getMarker() {
        return marker;
    }

    public GetClusterNodesRequest setMarker(String marker) {
        this.marker = marker;
        return this;
    }

    public Integer getMaxKeys() {
        return maxKeys;
    }

    public GetClusterNodesRequest setMaxKeys(Integer maxKeys) {
        this.maxKeys = maxKeys;
        return this;
    }

    public String getState() {
        return state;
    }

    public GetClusterNodesRequest setState(String state) {
        this.state = state;
        return this;
    }

}
