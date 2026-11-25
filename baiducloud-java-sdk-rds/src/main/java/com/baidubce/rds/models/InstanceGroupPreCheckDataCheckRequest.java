package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InstanceGroupPreCheckDataCheckRequest extends BaseBceRequest {

    /**
    * 实例ID
    */
    private String instanceId;

    public String getInstanceId() {
        return instanceId;
    }

    public InstanceGroupPreCheckDataCheckRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

}
