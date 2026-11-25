package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReadOnlyGroupReLoadBalancingRequest extends BaseBceRequest {

    /**
    * sourceAppId
    */
    @JsonIgnore
    private String sourceAppId;

    /**
    * roGroupId
    */
    @JsonIgnore
    private String roGroupId;

    public String getSourceAppId() {
        return sourceAppId;
    }

    public ReadOnlyGroupReLoadBalancingRequest setSourceAppId(String sourceAppId) {
        this.sourceAppId = sourceAppId;
        return this;
    }

    public String getRoGroupId() {
        return roGroupId;
    }

    public ReadOnlyGroupReLoadBalancingRequest setRoGroupId(String roGroupId) {
        this.roGroupId = roGroupId;
        return this;
    }

}
