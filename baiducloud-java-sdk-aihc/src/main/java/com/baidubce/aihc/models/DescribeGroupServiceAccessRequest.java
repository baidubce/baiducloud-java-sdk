package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeGroupServiceAccessRequest extends BaseBceRequest {

    /**
    * serviceGroupId
    */
    @JsonIgnore
    private String serviceGroupId;

    public String getServiceGroupId() {
        return serviceGroupId;
    }

    public DescribeGroupServiceAccessRequest setServiceGroupId(String serviceGroupId) {
        this.serviceGroupId = serviceGroupId;
        return this;
    }

}
