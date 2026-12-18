package com.baidubce.rocketmq.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Provisioned {
    /**
     * 实例版本。
     */
    private String version;

    /**
     * Broker 数量。
     */
    private Integer numberOfBrokers;

    /**
     * 部署架构。
     */
    private String arch;

    /**
     * 是否启用 ACL。
     */
    private Boolean aclEnabled;

    /**
     * 传输加密方式。
     */
    private List<String> encryptionInTransit;

    /**
     * 付费方式。
     */
    private String payment;

    /**
     * billing
     */
    private Billing billing;

    /**
     * 可用区名称列表。
     */
    private List<String> zoneNames;

    /**
     * VPC ID。
     */
    private String vpcId;

    /**
     * 子网 ID 列表。
     */
    private List<String> subnetIds;

    /**
     * 安全组 ID 列表。
     */
    private List<String> securityGroupIds;

    /**
     * 节点类型。
     */
    private String nodeType;

    /**
     * 是否启用部署集。
     */
    private Boolean deploySetEnabled;

    /**
     * 存储类型。
     */
    private String storageType;

    /**
     * 存储大小，单位为 GiB。
     */
    private Integer storageSize;

    /**
     * 是否分配公网 IP。
     */
    private Boolean publicIpEnabled;

    /**
     * 公网带宽。
     */
    private Integer publicIpBandwidth;

    public Provisioned setVersion(String version) {
        this.version = version;
        return this;
    }

    public String getVersion() {
        return this.version;
    }

    public Provisioned setNumberOfBrokers(Integer numberOfBrokers) {
        this.numberOfBrokers = numberOfBrokers;
        return this;
    }

    public Integer getNumberOfBrokers() {
        return this.numberOfBrokers;
    }

    public Provisioned setArch(String arch) {
        this.arch = arch;
        return this;
    }

    public String getArch() {
        return this.arch;
    }

    public Provisioned setAclEnabled(Boolean aclEnabled) {
        this.aclEnabled = aclEnabled;
        return this;
    }

    public Boolean getAclEnabled() {
        return this.aclEnabled;
    }

    public Provisioned setEncryptionInTransit(List<String> encryptionInTransit) {
        this.encryptionInTransit = encryptionInTransit;
        return this;
    }

    public List<String> getEncryptionInTransit() {
        return this.encryptionInTransit;
    }

    public Provisioned setPayment(String payment) {
        this.payment = payment;
        return this;
    }

    public String getPayment() {
        return this.payment;
    }

    public Provisioned setBilling(Billing billing) {
        this.billing = billing;
        return this;
    }

    public Billing getBilling() {
        return this.billing;
    }

    public Provisioned setZoneNames(List<String> zoneNames) {
        this.zoneNames = zoneNames;
        return this;
    }

    public List<String> getZoneNames() {
        return this.zoneNames;
    }

    public Provisioned setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }

    public String getVpcId() {
        return this.vpcId;
    }

    public Provisioned setSubnetIds(List<String> subnetIds) {
        this.subnetIds = subnetIds;
        return this;
    }

    public List<String> getSubnetIds() {
        return this.subnetIds;
    }

    public Provisioned setSecurityGroupIds(List<String> securityGroupIds) {
        this.securityGroupIds = securityGroupIds;
        return this;
    }

    public List<String> getSecurityGroupIds() {
        return this.securityGroupIds;
    }

    public Provisioned setNodeType(String nodeType) {
        this.nodeType = nodeType;
        return this;
    }

    public String getNodeType() {
        return this.nodeType;
    }

    public Provisioned setDeploySetEnabled(Boolean deploySetEnabled) {
        this.deploySetEnabled = deploySetEnabled;
        return this;
    }

    public Boolean getDeploySetEnabled() {
        return this.deploySetEnabled;
    }

    public Provisioned setStorageType(String storageType) {
        this.storageType = storageType;
        return this;
    }

    public String getStorageType() {
        return this.storageType;
    }

    public Provisioned setStorageSize(Integer storageSize) {
        this.storageSize = storageSize;
        return this;
    }

    public Integer getStorageSize() {
        return this.storageSize;
    }

    public Provisioned setPublicIpEnabled(Boolean publicIpEnabled) {
        this.publicIpEnabled = publicIpEnabled;
        return this;
    }

    public Boolean getPublicIpEnabled() {
        return this.publicIpEnabled;
    }

    public Provisioned setPublicIpBandwidth(Integer publicIpBandwidth) {
        this.publicIpBandwidth = publicIpBandwidth;
        return this;
    }

    public Integer getPublicIpBandwidth() {
        return this.publicIpBandwidth;
    }

    @Override
    public String toString() {
        return "Provisioned{" + "version=" + version + "\n" + "numberOfBrokers=" + numberOfBrokers + "\n" + "arch=" + arch + "\n" + "aclEnabled=" + aclEnabled + "\n"
                + "encryptionInTransit=" + encryptionInTransit + "\n" + "payment=" + payment + "\n" + "billing=" + billing + "\n" + "zoneNames=" + zoneNames + "\n" + "vpcId="
                + vpcId + "\n" + "subnetIds=" + subnetIds + "\n" + "securityGroupIds=" + securityGroupIds + "\n" + "nodeType=" + nodeType + "\n" + "deploySetEnabled="
                + deploySetEnabled + "\n" + "storageType=" + storageType + "\n" + "storageSize=" + storageSize + "\n" + "publicIpEnabled=" + publicIpEnabled + "\n"
                + "publicIpBandwidth=" + publicIpBandwidth + "\n" + "}";
    }

}