package com.baidubce.rabbitmq.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetClusterAccessEndpointsRequest extends BaseBceRequest {

    /**
    * clusterId
    */
    @JsonIgnore
    private String clusterId;

    public String getClusterId() {
        return clusterId;
    }

    public GetClusterAccessEndpointsRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

}
