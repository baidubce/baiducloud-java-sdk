package com.baidubce.rabbitmq.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProvisionedInfo {
    /**
     * RabbitMQ 版本号。
     */
    private String rabbitmqVersion;

    /**
     * 集群所在的虚拟私有云（VPC）ID。
     */
    private String vpcId;

    /**
     * 集群使用的子网 ID 列表。
     */
    private List<String> subnetIds;

    /**
     * 集群所在的可用区名称列表。名称格式为 `国家-region-可用区序列`，使用小写，例如北京可用区 A 为 `cn-bj-a`。
     */
    private List<String> zoneNames;

    /**
     * 集群当前绑定的安全组 ID 列表。
     */
    private List<String> securityGroupIds;

    /**
     * 节点规格，例如 `rabbitmq.c4.c2m4`。
     */
    private String nodeType;

    /**
     * 集群节点总数。
     */
    private Integer numberOfBrokerNodes;

    /**
     * 是否启用部署集。
     */
    private Boolean deploySetEnabled;

    /**
     * 磁盘类型，例如 `ssd`。
     */
    private String storageType;

    /**
     * 每个节点的单盘容量，单位为 GB。
     */
    private Integer storageSize;

    /**
     * 是否已开启公网访问。
     */
    private Boolean publicAccessEnabled;

    /**
     * 集群支持的认证方式列表，例如 `["SASL_PLAIN"]`。
     */
    private List<String> authenticationModes;

    /**
     * 传输方式列表。`PLAINTEXT` 表示明文传输，`SSL` 表示加密传输。部分早期创建的集群还可能返回 `SSL_ONE_WAY`（单向认证）或 `SSL_TWO_WAY`（双向认证）。
     */
    private List<String> encryptionInTransit;

    /**
     * 消息协议列表，例如 `["AMQP_0_9_1"]`。
     */
    private List<String> messagingProtocols;

    /**
     * billing
     */
    private BillingInfo billing;

    /**
     * 管理员用户名。通过 OpenAPI 创建集群时，默认用户名为 `root`。响应中不返回管理员密码。
     */
    private String adminUsername;

    public ProvisionedInfo setRabbitmqVersion(String rabbitmqVersion) {
        this.rabbitmqVersion = rabbitmqVersion;
        return this;
    }

    public String getRabbitmqVersion() {
        return this.rabbitmqVersion;
    }

    public ProvisionedInfo setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }

    public String getVpcId() {
        return this.vpcId;
    }

    public ProvisionedInfo setSubnetIds(List<String> subnetIds) {
        this.subnetIds = subnetIds;
        return this;
    }

    public List<String> getSubnetIds() {
        return this.subnetIds;
    }

    public ProvisionedInfo setZoneNames(List<String> zoneNames) {
        this.zoneNames = zoneNames;
        return this;
    }

    public List<String> getZoneNames() {
        return this.zoneNames;
    }

    public ProvisionedInfo setSecurityGroupIds(List<String> securityGroupIds) {
        this.securityGroupIds = securityGroupIds;
        return this;
    }

    public List<String> getSecurityGroupIds() {
        return this.securityGroupIds;
    }

    public ProvisionedInfo setNodeType(String nodeType) {
        this.nodeType = nodeType;
        return this;
    }

    public String getNodeType() {
        return this.nodeType;
    }

    public ProvisionedInfo setNumberOfBrokerNodes(Integer numberOfBrokerNodes) {
        this.numberOfBrokerNodes = numberOfBrokerNodes;
        return this;
    }

    public Integer getNumberOfBrokerNodes() {
        return this.numberOfBrokerNodes;
    }

    public ProvisionedInfo setDeploySetEnabled(Boolean deploySetEnabled) {
        this.deploySetEnabled = deploySetEnabled;
        return this;
    }

    public Boolean getDeploySetEnabled() {
        return this.deploySetEnabled;
    }

    public ProvisionedInfo setStorageType(String storageType) {
        this.storageType = storageType;
        return this;
    }

    public String getStorageType() {
        return this.storageType;
    }

    public ProvisionedInfo setStorageSize(Integer storageSize) {
        this.storageSize = storageSize;
        return this;
    }

    public Integer getStorageSize() {
        return this.storageSize;
    }

    public ProvisionedInfo setPublicAccessEnabled(Boolean publicAccessEnabled) {
        this.publicAccessEnabled = publicAccessEnabled;
        return this;
    }

    public Boolean getPublicAccessEnabled() {
        return this.publicAccessEnabled;
    }

    public ProvisionedInfo setAuthenticationModes(List<String> authenticationModes) {
        this.authenticationModes = authenticationModes;
        return this;
    }

    public List<String> getAuthenticationModes() {
        return this.authenticationModes;
    }

    public ProvisionedInfo setEncryptionInTransit(List<String> encryptionInTransit) {
        this.encryptionInTransit = encryptionInTransit;
        return this;
    }

    public List<String> getEncryptionInTransit() {
        return this.encryptionInTransit;
    }

    public ProvisionedInfo setMessagingProtocols(List<String> messagingProtocols) {
        this.messagingProtocols = messagingProtocols;
        return this;
    }

    public List<String> getMessagingProtocols() {
        return this.messagingProtocols;
    }

    public ProvisionedInfo setBilling(BillingInfo billing) {
        this.billing = billing;
        return this;
    }

    public BillingInfo getBilling() {
        return this.billing;
    }

    public ProvisionedInfo setAdminUsername(String adminUsername) {
        this.adminUsername = adminUsername;
        return this;
    }

    public String getAdminUsername() {
        return this.adminUsername;
    }

    @Override
    public String toString() {
        return "ProvisionedInfo{" + "rabbitmqVersion=" + rabbitmqVersion + "\n" + "vpcId=" + vpcId + "\n" + "subnetIds=" + subnetIds + "\n" + "zoneNames=" + zoneNames + "\n"
                + "securityGroupIds=" + securityGroupIds + "\n" + "nodeType=" + nodeType + "\n" + "numberOfBrokerNodes=" + numberOfBrokerNodes + "\n" + "deploySetEnabled="
                + deploySetEnabled + "\n" + "storageType=" + storageType + "\n" + "storageSize=" + storageSize + "\n" + "publicAccessEnabled=" + publicAccessEnabled + "\n"
                + "authenticationModes=" + authenticationModes + "\n" + "encryptionInTransit=" + encryptionInTransit + "\n" + "messagingProtocols=" + messagingProtocols + "\n"
                + "billing=" + billing + "\n" + "adminUsername=" + adminUsername + "\n" + "}";
    }

}