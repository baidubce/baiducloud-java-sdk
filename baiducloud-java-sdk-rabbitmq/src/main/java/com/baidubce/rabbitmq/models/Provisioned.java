package com.baidubce.rabbitmq.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Provisioned {
    /**
     * 必填。RabbitMQ 版本，由英文句点分隔的 3 段或 4 段数字组成，最低为 `3.12.14`。请选择目标地域支持的版本。
     */
    private String rabbitmqVersion;

    /**
     * 必填。集群所在的虚拟私有云（VPC）ID，可在 VPC 控制台查询。
     */
    private String vpcId;

    /**
     * 必填。所选 VPC 下的子网 ID 列表。`HP` 模式指定 1 个子网，`HA` 模式指定 2～3 个不同的子网。请确保各子网有足够的可用 IP 地址。
     */
    private List<String> subnetIds;

    /**
     * 必填。所选 VPC 下的安全组 ID 列表。请选择 1～2 个不同的安全组，并放行 `encryptionInTransit` 对应的入站端口。
     */
    private List<String> securityGroupIds;

    /**
     * 必填。节点规格名称，例如 `rabbitmq.c4.c2m4`。请选择目标地域有库存且当前账号有配额的规格。
     */
    private String nodeType;

    /**
     * 必填。集群节点总数，须为正奇数且不少于所选子网数。可选范围以目标地域为准。
     */
    private Integer numberOfBrokerNodes;

    /**
     * 可选。是否启用部署集，默认值为 `true`。
     */
    private Boolean deploySetEnabled;

    /**
     * 必填。磁盘类型，不区分大小写，例如 `ssd` 或 `enhanced_ssd_pl1`。支持的类型以目标地域的配置为准。
     */
    private String storageType;

    /**
     * 必填。每个节点的磁盘容量，单位为 GB，取值范围为 100～32000。每个节点使用 1 块磁盘。
     */
    private Integer storageSize;

    /**
     * 可选。是否开启公网访问，默认值为 `false`。开启时系统自动分配弹性公网 IP（EIP）并设置带宽。
     */
    private Boolean publicAccessEnabled;

    /**
     * 必填。传输方式，至少选一项。推荐使用 `SSL`（加密传输，TCP 5671）。`PLAINTEXT` 为明文传输（TCP 5672）。可同时指定两种方式。
     */
    private List<String> encryptionInTransit;

    /**
     * 可选。管理员 `root` 的密码。省略或传入空字符串时，由系统自动生成。自行指定时，长度为 8～32 个字符，须同时包含英文字母、数字和特殊字符，特殊字符仅限 `!@#$%^*()`。响应中不返回密码。
     */
    private String adminPassword;

    /**
     * billing
     */
    private Billing billing;

    public Provisioned setRabbitmqVersion(String rabbitmqVersion) {
        this.rabbitmqVersion = rabbitmqVersion;
        return this;
    }

    public String getRabbitmqVersion() {
        return this.rabbitmqVersion;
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

    public Provisioned setNumberOfBrokerNodes(Integer numberOfBrokerNodes) {
        this.numberOfBrokerNodes = numberOfBrokerNodes;
        return this;
    }

    public Integer getNumberOfBrokerNodes() {
        return this.numberOfBrokerNodes;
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

    public Provisioned setPublicAccessEnabled(Boolean publicAccessEnabled) {
        this.publicAccessEnabled = publicAccessEnabled;
        return this;
    }

    public Boolean getPublicAccessEnabled() {
        return this.publicAccessEnabled;
    }

    public Provisioned setEncryptionInTransit(List<String> encryptionInTransit) {
        this.encryptionInTransit = encryptionInTransit;
        return this;
    }

    public List<String> getEncryptionInTransit() {
        return this.encryptionInTransit;
    }

    public Provisioned setAdminPassword(String adminPassword) {
        this.adminPassword = adminPassword;
        return this;
    }

    public String getAdminPassword() {
        return this.adminPassword;
    }

    public Provisioned setBilling(Billing billing) {
        this.billing = billing;
        return this;
    }

    public Billing getBilling() {
        return this.billing;
    }

    @Override
    public String toString() {
        return "Provisioned{" + "rabbitmqVersion=" + rabbitmqVersion + "\n" + "vpcId=" + vpcId + "\n" + "subnetIds=" + subnetIds + "\n" + "securityGroupIds=" + securityGroupIds
                + "\n" + "nodeType=" + nodeType + "\n" + "numberOfBrokerNodes=" + numberOfBrokerNodes + "\n" + "deploySetEnabled=" + deploySetEnabled + "\n" + "storageType="
                + storageType + "\n" + "storageSize=" + storageSize + "\n" + "publicAccessEnabled=" + publicAccessEnabled + "\n" + "encryptionInTransit=" + encryptionInTransit
                + "\n" + "adminPassword=" + adminPassword + "\n" + "billing=" + billing + "\n" + "}";
    }

}