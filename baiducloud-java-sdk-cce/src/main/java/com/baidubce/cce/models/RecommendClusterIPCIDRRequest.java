package com.baidubce.cce.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RecommendClusterIPCIDRRequest extends BaseBceRequest {

    /**
    * 集群最大 Service 数量。
    */
    private Integer clusterMaxServiceNum;

    /**
    * 容器网络 IP 地址版本，默认值为 `ipv4`，可选值为 `ipv4`、`ipv6`、`dualStack`。
    */
    private String ipVersion;

    /**
    * 容器网络 IPv4 网段。IP 版本为 IPv4 时必填。
    */
    private String containerCIDR;

    /**
    * 容器网络 IPv6 网段。IP 版本为 IPv6 时必填。
    */
    private String containerCIDRIPv6;

    /**
    * 字符串列表，元素类型为 String。IPv4 私有网络地址段，可选值为 `10.0.0.0/8`、`172.16.0.0/12`、`192.168.0.0/16`。
    */
    private List<String> privateNetCIDRs;

    /**
    * 字符串列表，元素类型为 String。IPv6 私有网络地址段，目前仅支持 `fc00::/7`。
    */
    private List<String> privateNetCIDRIPv6s;

    /**
    * VPC ID。用于查询 VPC 辅助网段，推荐时排除与辅助网段冲突的网段。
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

    public Integer getClusterMaxServiceNum() {
        return clusterMaxServiceNum;
    }

    public RecommendClusterIPCIDRRequest setClusterMaxServiceNum(Integer clusterMaxServiceNum) {
        this.clusterMaxServiceNum = clusterMaxServiceNum;
        return this;
    }

    public String getIpVersion() {
        return ipVersion;
    }

    public RecommendClusterIPCIDRRequest setIpVersion(String ipVersion) {
        this.ipVersion = ipVersion;
        return this;
    }

    public String getContainerCIDR() {
        return containerCIDR;
    }

    public RecommendClusterIPCIDRRequest setContainerCIDR(String containerCIDR) {
        this.containerCIDR = containerCIDR;
        return this;
    }

    public String getContainerCIDRIPv6() {
        return containerCIDRIPv6;
    }

    public RecommendClusterIPCIDRRequest setContainerCIDRIPv6(String containerCIDRIPv6) {
        this.containerCIDRIPv6 = containerCIDRIPv6;
        return this;
    }

    public List<String> getPrivateNetCIDRs() {
        return privateNetCIDRs;
    }

    public RecommendClusterIPCIDRRequest setPrivateNetCIDRs(List<String> privateNetCIDRs) {
        this.privateNetCIDRs = privateNetCIDRs;
        return this;
    }

    public List<String> getPrivateNetCIDRIPv6s() {
        return privateNetCIDRIPv6s;
    }

    public RecommendClusterIPCIDRRequest setPrivateNetCIDRIPv6s(List<String> privateNetCIDRIPv6s) {
        this.privateNetCIDRIPv6s = privateNetCIDRIPv6s;
        return this;
    }

    public String getVpcID() {
        return vpcID;
    }

    public RecommendClusterIPCIDRRequest setVpcID(String vpcID) {
        this.vpcID = vpcID;
        return this;
    }

    public String getVpcCIDR() {
        return vpcCIDR;
    }

    public RecommendClusterIPCIDRRequest setVpcCIDR(String vpcCIDR) {
        this.vpcCIDR = vpcCIDR;
        return this;
    }

    public String getVpcCIDRIPv6() {
        return vpcCIDRIPv6;
    }

    public RecommendClusterIPCIDRRequest setVpcCIDRIPv6(String vpcCIDRIPv6) {
        this.vpcCIDRIPv6 = vpcCIDRIPv6;
        return this;
    }

}
