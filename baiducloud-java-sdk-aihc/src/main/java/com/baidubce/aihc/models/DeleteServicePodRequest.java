package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteServicePodRequest extends BaseBceRequest {

    /**
    * serviceId
    */
    @JsonIgnore
    private String serviceId;

    /**
    * instanceId
    */
    @JsonIgnore
    private String instanceId;

    public String getServiceId() {
        return serviceId;
    }

    public DeleteServicePodRequest setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }

    public String getInstanceId() {
        return instanceId;
    }

    public DeleteServicePodRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

}
