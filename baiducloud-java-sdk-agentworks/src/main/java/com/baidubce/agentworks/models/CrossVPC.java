package com.baidubce.agentworks.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CrossVPC {
    /**
     * 用户 VPC ID，必须属于当前鉴权账号。
     */
    private String vpcId;

    /**
     * 子网 ID，必须属于该 VPC，剩余可用 IP 不少于网关副本数。
     */
    private String subnetId;

    /**
     * 安全组 ID，必须属于该 VPC。
     */
    private String securityGroupId;

    /**
     * false（默认）：只有访问该 VPC 网段的流量走隧道；true：全部出向流量走用户 VPC（访问公网需用户 VPC 有 NAT）。
     */
    private Boolean routeAllTraffic;

    public CrossVPC setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }

    public String getVpcId() {
        return this.vpcId;
    }

    public CrossVPC setSubnetId(String subnetId) {
        this.subnetId = subnetId;
        return this;
    }

    public String getSubnetId() {
        return this.subnetId;
    }

    public CrossVPC setSecurityGroupId(String securityGroupId) {
        this.securityGroupId = securityGroupId;
        return this;
    }

    public String getSecurityGroupId() {
        return this.securityGroupId;
    }

    public CrossVPC setRouteAllTraffic(Boolean routeAllTraffic) {
        this.routeAllTraffic = routeAllTraffic;
        return this;
    }

    public Boolean getRouteAllTraffic() {
        return this.routeAllTraffic;
    }

    @Override
    public String toString() {
        return "CrossVPC{" + "vpcId=" + vpcId + "\n" + "subnetId=" + subnetId + "\n" + "securityGroupId=" + securityGroupId + "\n" + "routeAllTraffic=" + routeAllTraffic + "\n"
                + "}";
    }

}