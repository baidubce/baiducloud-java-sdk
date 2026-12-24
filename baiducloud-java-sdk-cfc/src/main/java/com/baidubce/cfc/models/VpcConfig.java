package com.baidubce.cfc.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class VpcConfig {
    /**
     * 私有网络 ID。启用私有网络时须同时填写子网和安全组。
     */
    @JsonProperty("VpcId")
    private String vpcId;

    /**
     * 所属子网 ID 列表。启用时填写 1 至 16 个。
     */
    @JsonProperty("SubnetIds")
    private List<String> subnetIds;

    /**
     * 所属安全组 ID 列表。启用时填写 1 至 5 个。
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