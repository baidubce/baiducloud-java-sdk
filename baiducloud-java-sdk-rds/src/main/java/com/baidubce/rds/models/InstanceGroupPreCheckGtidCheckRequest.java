package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InstanceGroupPreCheckGtidCheckRequest extends BaseBceRequest {

    /**
    * 实例 ID
    */
    private String instanceId;

    public String getInstanceId() {
        return instanceId;
    }

    public InstanceGroupPreCheckGtidCheckRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

}
