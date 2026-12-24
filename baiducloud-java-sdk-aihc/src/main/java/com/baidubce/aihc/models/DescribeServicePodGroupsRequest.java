package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeServicePodGroupsRequest extends BaseBceRequest {

    /**
    * serviceId
    */
    @JsonIgnore
    private String serviceId;

    public String getServiceId() {
        return serviceId;
    }

    public DescribeServicePodGroupsRequest setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }

}
