package com.baidubce.cce.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class VPCConfig {
    /**
     * VPC ID. 为空时使用集群的VPC ID
     */
    private String vpcID;

    /**
     * VPC 子网 ID. 新建节点必须设置此值. 已有节点无需设置.
     */
    private String vpcSubnetID;

    /**
     * 安全组 ID. 新建节点如果没有设置 securityGroup 必须设置此值. 已有节点无需设置.
     */
    private String securityGroupID;

    /**
     * 安全组类型，可选[normal，enterprise]，默认为 normal
     */
    private String securityGroupType;

    /**
     * securityGroup
     */
    private SecurityGroup securityGroup;

    /**
     * VPC 子网类型，可选 [ BBC, BCC ]. 创建集群时无需设置，后台根据子网ID自动设置.
     */
    private String vpcSubnetType;

    /**
     * VPC 子网网段. 创建集群时无需设置，后台根据子网ID自动设置.
     */
    private String vpcSubnetCIDR;

    /**
     * VPC IPv6 子网网段. 创建集群时无需设置，后台根据子网ID自动设置.
     */
    private String vpcSubnetCIDRIPv6;

    /**
     * 可用区，可选 [ zoneA, zoneB, zoneC, zoneD, zoneE, zoneF ]. 创建集群时无需设置，后台根据子网ID自动设置.
     */
    private String availableZone;

    /**
     * 可选子网 ID 列表，支持多子网创建节点.
     */
    private List<String> optionalSubnetIDs;

    public VPCConfig setVpcID(String vpcID) {
        this.vpcID = vpcID;
        return this;
    }

    public String getVpcID() {
        return this.vpcID;
    }

    public VPCConfig setVpcSubnetID(String vpcSubnetID) {
        this.vpcSubnetID = vpcSubnetID;
        return this;
    }

    public String getVpcSubnetID() {
        return this.vpcSubnetID;
    }

    public VPCConfig setSecurityGroupID(String securityGroupID) {
        this.securityGroupID = securityGroupID;
        return this;
    }

    public String getSecurityGroupID() {
        return this.securityGroupID;
    }

    public VPCConfig setSecurityGroupType(String securityGroupType) {
        this.securityGroupType = securityGroupType;
        return this;
    }

    public String getSecurityGroupType() {
        return this.securityGroupType;
    }

    public VPCConfig setSecurityGroup(SecurityGroup securityGroup) {
        this.securityGroup = securityGroup;
        return this;
    }

    public SecurityGroup getSecurityGroup() {
        return this.securityGroup;
    }

    public VPCConfig setVpcSubnetType(String vpcSubnetType) {
        this.vpcSubnetType = vpcSubnetType;
        return this;
    }

    public String getVpcSubnetType() {
        return this.vpcSubnetType;
    }

    public VPCConfig setVpcSubnetCIDR(String vpcSubnetCIDR) {
        this.vpcSubnetCIDR = vpcSubnetCIDR;
        return this;
    }

    public String getVpcSubnetCIDR() {
        return this.vpcSubnetCIDR;
    }

    public VPCConfig setVpcSubnetCIDRIPv6(String vpcSubnetCIDRIPv6) {
        this.vpcSubnetCIDRIPv6 = vpcSubnetCIDRIPv6;
        return this;
    }

    public String getVpcSubnetCIDRIPv6() {
        return this.vpcSubnetCIDRIPv6;
    }

    public VPCConfig setAvailableZone(String availableZone) {
        this.availableZone = availableZone;
        return this;
    }

    public String getAvailableZone() {
        return this.availableZone;
    }

    public VPCConfig setOptionalSubnetIDs(List<String> optionalSubnetIDs) {
        this.optionalSubnetIDs = optionalSubnetIDs;
        return this;
    }

    public List<String> getOptionalSubnetIDs() {
        return this.optionalSubnetIDs;
    }

    @Override
    public String toString() {
        return "VPCConfig{" + "vpcID=" + vpcID + "\n" + "vpcSubnetID=" + vpcSubnetID + "\n" + "securityGroupID=" + securityGroupID + "\n" + "securityGroupType="
                + securityGroupType + "\n" + "securityGroup=" + securityGroup + "\n" + "vpcSubnetType=" + vpcSubnetType + "\n" + "vpcSubnetCIDR=" + vpcSubnetCIDR + "\n"
                + "vpcSubnetCIDRIPv6=" + vpcSubnetCIDRIPv6 + "\n" + "availableZone=" + availableZone + "\n" + "optionalSubnetIDs=" + optionalSubnetIDs + "\n" + "}";
    }

}