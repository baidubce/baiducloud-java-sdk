package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InstanceGroupPreCheckInstanceConnectivityCheckRequest extends BaseBceRequest {

    /**
    * 源实例ID(要加入实例组的实例ID)
    */
    private String sourceId;

    /**
    * 目标实例ID(实例组的主角色实例ID)
    */
    private String targetId;

    public String getSourceId() {
        return sourceId;
    }

    public InstanceGroupPreCheckInstanceConnectivityCheckRequest setSourceId(String sourceId) {
        this.sourceId = sourceId;
        return this;
    }

    public String getTargetId() {
        return targetId;
    }

    public InstanceGroupPreCheckInstanceConnectivityCheckRequest setTargetId(String targetId) {
        this.targetId = targetId;
        return this;
    }

}
