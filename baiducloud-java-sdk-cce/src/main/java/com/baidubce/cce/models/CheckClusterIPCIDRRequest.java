package com.baidubce.cce.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CheckClusterIPCIDRRequest extends BaseBceRequest {

    /**
    * 容器网络 IP 地址版本，可选值为 `ipv4`、`ipv6`、`dualStack`。
    */
    private String ipVersion;

    /**
    * Cluster IPv4 网段。IP 版本为 IPv4 时必填。
    */
    private String clusterIPCIDR;

    /**
    * Cluster IPv6 网段。IP 版本为 IPv6 时必填。
    */
    private String clusterIPCIDRIPv6;

    /**
    * VPC ID。
    */
    private String vpcID;

    /**
    * VPC IPv4 网段。IP 版本为 IPv4 时必填。
    */
    private String vpcCIDR;

    /**
    * VPC IPv6 网段。IP 版本为 IPv6 时必填。
    */
    private String vpcCIDRIPv6;

    public String getIpVersion() {
        return ipVersion;
    }

    public CheckClusterIPCIDRRequest setIpVersion(String ipVersion) {
        this.ipVersion = ipVersion;
        return this;
    }

    public String getClusterIPCIDR() {
        return clusterIPCIDR;
    }

    public CheckClusterIPCIDRRequest setClusterIPCIDR(String clusterIPCIDR) {
        this.clusterIPCIDR = clusterIPCIDR;
        return this;
    }

    public String getClusterIPCIDRIPv6() {
        return clusterIPCIDRIPv6;
    }

    public CheckClusterIPCIDRRequest setClusterIPCIDRIPv6(String clusterIPCIDRIPv6) {
        this.clusterIPCIDRIPv6 = clusterIPCIDRIPv6;
        return this;
    }

    public String getVpcID() {
        return vpcID;
    }

    public CheckClusterIPCIDRRequest setVpcID(String vpcID) {
        this.vpcID = vpcID;
        return this;
    }

    public String getVpcCIDR() {
        return vpcCIDR;
    }

    public CheckClusterIPCIDRRequest setVpcCIDR(String vpcCIDR) {
        this.vpcCIDR = vpcCIDR;
        return this;
    }

    public String getVpcCIDRIPv6() {
        return vpcCIDRIPv6;
    }

    public CheckClusterIPCIDRRequest setVpcCIDRIPv6(String vpcCIDRIPv6) {
        this.vpcCIDRIPv6 = vpcCIDRIPv6;
        return this;
    }

}
