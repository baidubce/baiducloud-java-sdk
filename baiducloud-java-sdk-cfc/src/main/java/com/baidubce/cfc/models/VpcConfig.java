package com.baidubce.cfc.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class VpcConfig {
    /**
     * 要绑定的VpcID
     */
    @JsonProperty("VpcId")
    private String vpcId;

    /**
     * 绑定的子网列表
     */
    @JsonProperty("SubnetIds")
    private List<String> subnetIds;

    /**
     * 绑定的安全组列表
     */
    @JsonProperty("SecurityGroupIds")
    private List<String> securityGroupIds;

    public VpcConfig setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }

    public String getVpcId() {
        return this.vpcId;
    }

    public VpcConfig setSubnetIds(List<String> subnetIds) {
        this.subnetIds = subnetIds;
        return this;
    }

    public List<String> getSubnetIds() {
        return this.subnetIds;
    }

    public VpcConfig setSecurityGroupIds(List<String> securityGroupIds) {
        this.securityGroupIds = securityGroupIds;
        return this;
    }

    public List<String> getSecurityGroupIds() {
        return this.securityGroupIds;
    }

    @Override
    public String toString() {
        return "VpcConfig{" + "vpcId=" + vpcId + "\n" + "subnetIds=" + subnetIds + "\n" + "securityGroupIds=" + securityGroupIds + "\n" + "}";
    }

}