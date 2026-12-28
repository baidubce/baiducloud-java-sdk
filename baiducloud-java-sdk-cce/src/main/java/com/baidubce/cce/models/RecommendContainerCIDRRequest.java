package com.baidubce.cce.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RecommendContainerCIDRRequest extends BaseBceRequest {

    /**
    * 集群最大节点数。
    */
    private Integer clusterMaxNodeNum;

    /**
    * 容器网络 IP 地址版本，默认值为 `ipv4`，可选值为 `ipv4`、`ipv6`、`dualStack`。
    */
    private String ipVersion;

    /**
    * 集群的 Kubernetes 版本。
    */
    private String k8sVersion;

    /**
    * 单节点最大容器组数量。
    */
    private Integer maxPodsPerNode;

    /**
    * 字符串列表，元素类型为 String。IPv4 私有网络地址段，可选值为 `10.0.0.0/8`、`172.16.0.0/12`、`192.168.0.0/16`。
    */
    private List<String> privateNetCIDRs;

    /**
    * 字符串列表，元素类型为 String。IPv6 私有网络地址段，目前仅支持 `fc00::/7`。
    */
    private List<String> privateNetCIDRIPv6s;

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

    public Integer getClusterMaxNodeNum() {
        return clusterMaxNodeNum;
    }

    public RecommendContainerCIDRRequest setClusterMaxNodeNum(Integer clusterMaxNodeNum) {
        this.clusterMaxNodeNum = clusterMaxNodeNum;
        return this;
    }

    public String getIpVersion() {
        return ipVersion;
    }

    public RecommendContainerCIDRRequest setIpVersion(String ipVersion) {
        this.ipVersion = ipVersion;
        return this;
    }

    public String getK8sVersion() {
        return k8sVersion;
    }

    public RecommendContainerCIDRRequest setK8sVersion(String k8sVersion) {
        this.k8sVersion = k8sVersion;
        return this;
    }

    public Integer getMaxPodsPerNode() {
        return maxPodsPerNode;
    }

    public RecommendContainerCIDRRequest setMaxPodsPerNode(Integer maxPodsPerNode) {
        this.maxPodsPerNode = maxPodsPerNode;
        return this;
    }

    public List<String> getPrivateNetCIDRs() {
        return privateNetCIDRs;
    }

    public RecommendContainerCIDRRequest setPrivateNetCIDRs(List<String> privateNetCIDRs) {
        this.privateNetCIDRs = privateNetCIDRs;
        return this;
    }

    public List<String> getPrivateNetCIDRIPv6s() {
        return privateNetCIDRIPv6s;
    }

    public RecommendContainerCIDRRequest setPrivateNetCIDRIPv6s(List<String> privateNetCIDRIPv6s) {
        this.privateNetCIDRIPv6s = privateNetCIDRIPv6s;
        return this;
    }

    public String getVpcID() {
        return vpcID;
    }

    public RecommendContainerCIDRRequest setVpcID(String vpcID) {
        this.vpcID = vpcID;
        return this;
    }

    public String getVpcCIDR() {
        return vpcCIDR;
    }

    public RecommendContainerCIDRRequest setVpcCIDR(String vpcCIDR) {
        this.vpcCIDR = vpcCIDR;
        return this;
    }

    public String getVpcCIDRIPv6() {
        return vpcCIDRIPv6;
    }

    public RecommendContainerCIDRRequest setVpcCIDRIPv6(String vpcCIDRIPv6) {
        this.vpcCIDRIPv6 = vpcCIDRIPv6;
        return this;
    }

}
