package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PreCheckApiForMajorVersionUpgradeRequest extends BaseBceRequest {

    /**
    * instanceId
    */
    @JsonIgnore
    private String instanceId;

    /**
    * checkType
    */
    @JsonIgnore
    private String checkType;

    public String getInstanceId() {
        return instanceId;
    }

    public PreCheckApiForMajorVersionUpgradeRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getCheckType() {
        return checkType;
    }

    public PreCheckApiForMajorVersionUpgradeRequest setCheckType(String checkType) {
        this.checkType = checkType;
        return this;
    }

}
