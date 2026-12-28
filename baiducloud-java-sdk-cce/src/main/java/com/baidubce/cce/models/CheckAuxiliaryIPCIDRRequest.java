package com.baidubce.cce.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CheckAuxiliaryIPCIDRRequest extends BaseBceRequest {

    /**
    * 容器网络 IP 地址版本，可选值为 `ipv4`、`ipv6`、`dualStack`。
    */
    private String ipVersion;

    /**
    * Container IPv4 网段。IP 版本为 IPv4 时必填。
    */
    private String containerCIDR;

    /**
    * Container IPv6 网段。IP 版本为 IPv6 时必填。
    */
    private String containerCIDRIPv6;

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

    /**
    * 集群是否启用了 DataPath V2。
    */
    private Boolean isEBPF;

    public String getIpVersion() {
        return ipVersion;
    }

    public CheckAuxiliaryIPCIDRRequest setIpVersion(String ipVersion) {
        this.ipVersion = ipVersion;
        return this;
    }

    public String getContainerCIDR() {
        return containerCIDR;
    }

    public CheckAuxiliaryIPCIDRRequest setContainerCIDR(String containerCIDR) {
        this.containerCIDR = containerCIDR;
        return this;
    }

    public String getContainerCIDRIPv6() {
        return containerCIDRIPv6;
    }

    public CheckAuxiliaryIPCIDRRequest setContainerCIDRIPv6(String containerCIDRIPv6) {
        this.containerCIDRIPv6 = containerCIDRIPv6;
        return this;
    }

    public String getVpcID() {
        return vpcID;
    }

    public CheckAuxiliaryIPCIDRRequest setVpcID(String vpcID) {
        this.vpcID = vpcID;
        return this;
    }

    public String getVpcCIDR() {
        return vpcCIDR;
    }

    public CheckAuxiliaryIPCIDRRequest setVpcCIDR(String vpcCIDR) {
        this.vpcCIDR = vpcCIDR;
        return this;
    }

    public String getVpcCIDRIPv6() {
        return vpcCIDRIPv6;
    }

    public CheckAuxiliaryIPCIDRRequest setVpcCIDRIPv6(String vpcCIDRIPv6) {
        this.vpcCIDRIPv6 = vpcCIDRIPv6;
        return this;
    }

    public Boolean getIsEBPF() {
        return isEBPF;
    }

    public CheckAuxiliaryIPCIDRRequest setIsEBPF(Boolean isEBPF) {
        this.isEBPF = isEBPF;
        return this;
    }

}
