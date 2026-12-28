package com.baidubce.rds.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class NodeProxyInfo {
    /**
     * 节点ID。
     */
    private String id;

    /**
     * 可用区名称，多个逗号分隔。
     */
    private String azone;

    /**
     * 子网ID列表（proxy 型实例服务端返回数组）。
     */
    private List<String> subnetId;

    /**
     * 角色名称。
     */
    private String name;

    /**
     * VPC地址。
     */
    private String vpcCidr;

    /**
     * 短ID。
     */
    private String shortId;

    public NodeProxyInfo setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public NodeProxyInfo setAzone(String azone) {
        this.azone = azone;
        return this;
    }

    public String getAzone() {
        return this.azone;
    }

    public NodeProxyInfo setSubnetId(List<String> subnetId) {
        this.subnetId = subnetId;
        return this;
    }

    public List<String> getSubnetId() {
        return this.subnetId;
    }

    public NodeProxyInfo setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public NodeProxyInfo setVpcCidr(String vpcCidr) {
        this.vpcCidr = vpcCidr;
        return this;
    }

    public String getVpcCidr() {
        return this.vpcCidr;
    }

    public NodeProxyInfo setShortId(String shortId) {
        this.shortId = shortId;
        return this;
    }

    public String getShortId() {
        return this.shortId;
    }

    @Override
    public String toString() {
        return "NodeProxyInfo{" + "id=" + id + "\n" + "azone=" + azone + "\n" + "subnetId=" + subnetId + "\n" + "name=" + name + "\n"
                + "vpcCidr=" + vpcCidr + "\n" + "shortId=" + shortId + "\n" + "}";
    }
}
