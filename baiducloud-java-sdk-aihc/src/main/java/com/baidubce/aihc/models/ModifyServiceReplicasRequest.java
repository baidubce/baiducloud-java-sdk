package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ModifyServiceReplicasRequest extends BaseBceRequest {

    /**
    * serviceId
    */
    @JsonIgnore
    private String serviceId;

    /**
    * instanceCount
    */
    @JsonIgnore
    private Integer instanceCount;

    public String getServiceId() {
        return serviceId;
    }

    public ModifyServiceReplicasRequest setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }

    public Integer getInstanceCount() {
        return instanceCount;
    }

    public ModifyServiceReplicasRequest setInstanceCount(Integer instanceCount) {
        this.instanceCount = instanceCount;
        return this;
    }

}
