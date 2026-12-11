package com.baidubce.nds.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateRuleResponse extends BaseBceResponse {

    /**
    * 流量镜像筛选条件规则ID
    */
    private String trafficMirrorRuleId;

    public String getTrafficMirrorRuleId() {
        return trafficMirrorRuleId;
    }

    public CreateRuleResponse setTrafficMirrorRuleId(String trafficMirrorRuleId) {
        this.trafficMirrorRuleId = trafficMirrorRuleId;
        return this;
    }

    @Override
    public String toString() {
        return "CreateRuleResponse{" + "trafficMirrorRuleId=" + trafficMirrorRuleId + "\n" + "}";
    }

}
