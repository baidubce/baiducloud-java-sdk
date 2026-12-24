package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DisableServicePodRequest extends BaseBceRequest {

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

    /**
    * block
    */
    @JsonIgnore
    private Boolean block;

    public String getServiceId() {
        return serviceId;
    }

    public DisableServicePodRequest setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }

    public String getInstanceId() {
        return instanceId;
    }

    public DisableServicePodRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public Boolean getBlock() {
        return block;
    }

    public DisableServicePodRequest setBlock(Boolean block) {
        this.block = block;
        return this;
    }

}
