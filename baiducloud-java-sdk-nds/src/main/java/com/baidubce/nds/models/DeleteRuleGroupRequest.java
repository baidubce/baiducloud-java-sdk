package com.baidubce.nds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteRuleGroupRequest extends BaseBceRequest {

    /**
    * trafficMirrorRuleGroupId
    */
    @JsonIgnore
    private String trafficMirrorRuleGroupId;

    /**
    * clientToken
    */
    @JsonIgnore
    private String clientToken;

    public String getTrafficMirrorRuleGroupId() {
        return trafficMirrorRuleGroupId;
    }

    public DeleteRuleGroupRequest setTrafficMirrorRuleGroupId(String trafficMirrorRuleGroupId) {
        this.trafficMirrorRuleGroupId = trafficMirrorRuleGroupId;
        return this;
    }

    public String getClientToken() {
        return clientToken;
    }

    public DeleteRuleGroupRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }

}
