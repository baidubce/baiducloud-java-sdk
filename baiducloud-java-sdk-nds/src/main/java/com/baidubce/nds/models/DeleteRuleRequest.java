package com.baidubce.nds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteRuleRequest extends BaseBceRequest {

    /**
    * trafficMirrorRuleId
    */
    @JsonIgnore
    private String trafficMirrorRuleId;

    /**
    * clientToken
    */
    @JsonIgnore
    private String clientToken;

    public String getTrafficMirrorRuleId() {
        return trafficMirrorRuleId;
    }

    public DeleteRuleRequest setTrafficMirrorRuleId(String trafficMirrorRuleId) {
        this.trafficMirrorRuleId = trafficMirrorRuleId;
        return this;
    }

    public String getClientToken() {
        return clientToken;
    }

    public DeleteRuleRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }

}
