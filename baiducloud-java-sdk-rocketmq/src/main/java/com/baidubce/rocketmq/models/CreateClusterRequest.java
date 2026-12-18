package com.baidubce.rocketmq.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateClusterRequest extends BaseBceRequest {

    /**
    * 实例名称。
    */
    private String name;

    /**
    * 实例类型，当前支持 `PROVISIONED`。
    */
    private String type;

    /**
    * 实例标签列表。
    */
    private List<Tag> tags;

    /**
    * provisioned
    */
    private Provisioned provisioned;

    /**
    * 实例版本。
    */
    @JsonProperty("provisioned.version")
    private String provisionedVersion;

    /**
    * Broker 数量。
    */
    @JsonProperty("provisioned.numberOfBrokers")
    private Integer provisionedNumberOfBrokers;

    /**
    * 部署架构。
    */
    @JsonProperty("provisioned.arch")
    private String provisionedArch;

    /**
    * 是否启用 ACL。
    */
    @JsonProperty("provisioned.aclEnabled")
    private Boolean provisionedAclEnabled;

    /**
    * 传输加密方式。
    */
    @JsonProperty("provisioned.encryptionInTransit")
    private List<String> provisionedEncryptionInTransit;

    /**
    * 付费方式。
    */
    @JsonProperty("provisioned.payment")
    private String provisionedPayment;

    /**
    * provisionedBilling
    */
    @JsonProperty("provisioned.billing")
    private Billing provisionedBilling;

    /**
    * 可用区名称列表。
    */
    @JsonProperty("provisioned.zoneNames")
    private List<String> provisionedZoneNames;

    /**
    * VPC ID。
    */
    @JsonProperty("provisioned.vpcId")
    private String provisionedVpcId;

    /**
    * 子网 ID 列表。
    */
    @JsonProperty("provisioned.subnetIds")
    private List<String> provisionedSubnetIds;

    /**
    * 安全组 ID 列表。
    */
    @JsonProperty("provisioned.securityGroupIds")
    private List<String> provisionedSecurityGroupIds;

    /**
    * 节点类型。
    */
    @JsonProperty("provisioned.nodeType")
    private String provisionedNodeType;

    /**
    * 是否启用部署集。
    */
    @JsonProperty("provisioned.deploySetEnabled")
    private Boolean provisionedDeploySetEnabled;

    /**
    * 存储类型。
    */
    @JsonProperty("provisioned.storageType")
    private String provisionedStorageType;

    /**
    * 存储大小，单位为 GiB。
    */
    @JsonProperty("provisioned.storageSize")
    private Integer provisionedStorageSize;

    /**
    * 是否分配公网 IP。
    */
    @JsonProperty("provisioned.publicIpEnabled")
    private Boolean provisionedPublicIpEnabled;

    /**
    * 公网带宽。
    */
    @JsonProperty("provisioned.publicIpBandwidth")
    private Integer provisionedPublicIpBandwidth;

    public String getName() {
        return name;
    }

    public CreateClusterRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getType() {
        return type;
    }

    public CreateClusterRequest setType(String type) {
        this.type = type;
        return this;
    }

    public List<Tag> getTags() {
        return tags;
    }

    public CreateClusterRequest setTags(List<Tag> tags) {
        this.tags = tags;
        return this;
    }

    public Provisioned getProvisioned() {
        return provisioned;
    }

    public CreateClusterRequest setProvisioned(Provisioned provisioned) {
        this.provisioned = provisioned;
        return this;
    }

    public String getProvisionedVersion() {
        return provisionedVersion;
    }

    public CreateClusterRequest setProvisionedVersion(String provisionedVersion) {
        this.provisionedVersion = provisionedVersion;
        return this;
    }

    public Integer getProvisionedNumberOfBrokers() {
        return provisionedNumberOfBrokers;
    }

    public CreateClusterRequest setProvisionedNumberOfBrokers(Integer provisionedNumberOfBrokers) {
        this.provisionedNumberOfBrokers = provisionedNumberOfBrokers;
        return this;
    }

    public String getProvisionedArch() {
        return provisionedArch;
    }

    public CreateClusterRequest setProvisionedArch(String provisionedArch) {
        this.provisionedArch = provisionedArch;
        return this;
    }

    public Boolean getProvisionedAclEnabled() {
        return provisionedAclEnabled;
    }

    public CreateClusterRequest setProvisionedAclEnabled(Boolean provisionedAclEnabled) {
        this.provisionedAclEnabled = provisionedAclEnabled;
        return this;
    }

    public List<String> getProvisionedEncryptionInTransit() {
        return provisionedEncryptionInTransit;
    }

    public CreateClusterRequest setProvisionedEncryptionInTransit(List<String> provisionedEncryptionInTransit) {
        this.provisionedEncryptionInTransit = provisionedEncryptionInTransit;
        return this;
    }

    public String getProvisionedPayment() {
        return provisionedPayment;
    }

    public CreateClusterRequest setProvisionedPayment(String provisionedPayment) {
        this.provisionedPayment = provisionedPayment;
        return this;
    }

    public Billing getProvisionedBilling() {
        return provisionedBilling;
    }

    public CreateClusterRequest setProvisionedBilling(Billing provisionedBilling) {
        this.provisionedBilling = provisionedBilling;
        return this;
    }

    public List<String> getProvisionedZoneNames() {
        return provisionedZoneNames;
    }

    public CreateClusterRequest setProvisionedZoneNames(List<String> provisionedZoneNames) {
        this.provisionedZoneNames = provisionedZoneNames;
        return this;
    }

    public String getProvisionedVpcId() {
        return provisionedVpcId;
    }

    public CreateClusterRequest setProvisionedVpcId(String provisionedVpcId) {
        this.provisionedVpcId = provisionedVpcId;
        return this;
    }

    public List<String> getProvisionedSubnetIds() {
        return provisionedSubnetIds;
    }

    public CreateClusterRequest setProvisionedSubnetIds(List<String> provisionedSubnetIds) {
        this.provisionedSubnetIds = provisionedSubnetIds;
        return this;
    }

    public List<String> getProvisionedSecurityGroupIds() {
        return provisionedSecurityGroupIds;
    }

    public CreateClusterRequest setProvisionedSecurityGroupIds(List<String> provisionedSecurityGroupIds) {
        this.provisionedSecurityGroupIds = provisionedSecurityGroupIds;
        return this;
    }

    public String getProvisionedNodeType() {
        return provisionedNodeType;
    }

    public CreateClusterRequest setProvisionedNodeType(String provisionedNodeType) {
        this.provisionedNodeType = provisionedNodeType;
        return this;
    }

    public Boolean getProvisionedDeploySetEnabled() {
        return provisionedDeploySetEnabled;
    }

    public CreateClusterRequest setProvisionedDeploySetEnabled(Boolean provisionedDeploySetEnabled) {
        this.provisionedDeploySetEnabled = provisionedDeploySetEnabled;
        return this;
    }

    public String getProvisionedStorageType() {
        return provisionedStorageType;
    }

    public CreateClusterRequest setProvisionedStorageType(String provisionedStorageType) {
        this.provisionedStorageType = provisionedStorageType;
        return this;
    }

    public Integer getProvisionedStorageSize() {
        return provisionedStorageSize;
    }

    public CreateClusterRequest setProvisionedStorageSize(Integer provisionedStorageSize) {
        this.provisionedStorageSize = provisionedStorageSize;
        return this;
    }

    public Boolean getProvisionedPublicIpEnabled() {
        return provisionedPublicIpEnabled;
    }

    public CreateClusterRequest setProvisionedPublicIpEnabled(Boolean provisionedPublicIpEnabled) {
        this.provisionedPublicIpEnabled = provisionedPublicIpEnabled;
        return this;
    }

    public Integer getProvisionedPublicIpBandwidth() {
        return provisionedPublicIpBandwidth;
    }

    public CreateClusterRequest setProvisionedPublicIpBandwidth(Integer provisionedPublicIpBandwidth) {
        this.provisionedPublicIpBandwidth = provisionedPublicIpBandwidth;
        return this;
    }

}
