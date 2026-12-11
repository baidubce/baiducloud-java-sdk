package com.baidubce.nds.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateRuleGroupResponse extends BaseBceResponse {

    /**
    * 流量镜像筛选条件ID
    */
    private String trafficMirrorRuleGroupId;

    public String getTrafficMirrorRuleGroupId() {
        return trafficMirrorRuleGroupId;
    }

    public CreateRuleGroupResponse setTrafficMirrorRuleGroupId(String trafficMirrorRuleGroupId) {
        this.trafficMirrorRuleGroupId = trafficMirrorRuleGroupId;
        return this;
    }

    @Override
    public String toString() {
        return "CreateRuleGroupResponse{" + "trafficMirrorRuleGroupId=" + trafficMirrorRuleGroupId + "\n" + "}";
    }

}
