package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AgentApiPrivateNetwork {
    /**
     * VPC 所在地域，例如 bj。使用私网时必填。
     */
    private String region;

    /**
     * VPC ID。使用私网时必填。
     */
    private String vpcId;

    public AgentApiPrivateNetwork setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getRegion() {
        return this.region;
    }

    public AgentApiPrivateNetwork setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }

    public String getVpcId() {
        return this.vpcId;
    }

    @Override
    public String toString() {
        return "AgentApiPrivateNetwork{" + "region=" + region + "\n" + "vpcId=" + vpcId + "\n" + "}";
    }

}