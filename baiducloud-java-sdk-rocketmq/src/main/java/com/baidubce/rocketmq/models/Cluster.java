package com.baidubce.rocketmq.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Cluster {
    /**
     * 集群 ID。
     */
    private String clusterId;

    /**
     * 集群名称。
     */
    private String name;

    /**
     * 集群所在区域。
     */
    private String region;

    /**
     * 集群状态。
     */
    private String state;

    /**
     * 集群部署架构。
     */
    private String arch;

    /**
     * 集群的 RocketMQ 版本。
     */
    private String rocketmqVersion;

    /**
     * 付费方式。
     */
    private String payment;

    /**
     * 可用区列表。
     */
    private List<String> zoneNames;

    /**
     * 是否启用 ACL。
     */
    private Boolean aclEnabled;

    /**
     * 传输加密方式列表。
     */
    private List<String> encryptionInTransit;

    /**
     * 认证模式列表。
     */
    private List<String> authenticationModes;

    /**
     * 是否启用公网访问。
     */
    private Boolean publicAccessEnabled;

    /**
     * 是否启用内网访问。
     */
    private Boolean intranetAccessEnabled;

    /**
     * 集群标签列表。
     */
    private List<String> tags;

    /**
     * 创建时间。
     */
    private String createTime;

    /**
     * 到期时间。
     */
    private String expireTime;

    public Cluster setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    public String getClusterId() {
        return this.clusterId;
    }

    public Cluster setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public Cluster setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getRegion() {
        return this.region;
    }

    public Cluster setState(String state) {
        this.state = state;
        return this;
    }

    public String getState() {
        return this.state;
    }

    public Cluster setArch(String arch) {
        this.arch = arch;
        return this;
    }

    public String getArch() {
        return this.arch;
    }

    public Cluster setRocketmqVersion(String rocketmqVersion) {
        this.rocketmqVersion = rocketmqVersion;
        return this;
    }

    public String getRocketmqVersion() {
        return this.rocketmqVersion;
    }

    public Cluster setPayment(String payment) {
        this.payment = payment;
        return this;
    }

    public String getPayment() {
        return this.payment;
    }

    public Cluster setZoneNames(List<String> zoneNames) {
        this.zoneNames = zoneNames;
        return this;
    }

    public List<String> getZoneNames() {
        return this.zoneNames;
    }

    public Cluster setAclEnabled(Boolean aclEnabled) {
        this.aclEnabled = aclEnabled;
        return this;
    }

    public Boolean getAclEnabled() {
        return this.aclEnabled;
    }

    public Cluster setEncryptionInTransit(List<String> encryptionInTransit) {
        this.encryptionInTransit = encryptionInTransit;
        return this;
    }

    public List<String> getEncryptionInTransit() {
        return this.encryptionInTransit;
    }

    public Cluster setAuthenticationModes(List<String> authenticationModes) {
        this.authenticationModes = authenticationModes;
        return this;
    }

    public List<String> getAuthenticationModes() {
        return this.authenticationModes;
    }

    public Cluster setPublicAccessEnabled(Boolean publicAccessEnabled) {
        this.publicAccessEnabled = publicAccessEnabled;
        return this;
    }

    public Boolean getPublicAccessEnabled() {
        return this.publicAccessEnabled;
    }

    public Cluster setIntranetAccessEnabled(Boolean intranetAccessEnabled) {
        this.intranetAccessEnabled = intranetAccessEnabled;
        return this;
    }

    public Boolean getIntranetAccessEnabled() {
        return this.intranetAccessEnabled;
    }

    public Cluster setTags(List<String> tags) {
        this.tags = tags;
        return this;
    }

    public List<String> getTags() {
        return this.tags;
    }

    public Cluster setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public Cluster setExpireTime(String expireTime) {
        this.expireTime = expireTime;
        return this;
    }

    public String getExpireTime() {
        return this.expireTime;
    }

    @Override
    public String toString() {
        return "Cluster{" + "clusterId=" + clusterId + "\n" + "name=" + name + "\n" + "region=" + region + "\n" + "state=" + state + "\n" + "arch=" + arch + "\n"
                + "rocketmqVersion=" + rocketmqVersion + "\n" + "payment=" + payment + "\n" + "zoneNames=" + zoneNames + "\n" + "aclEnabled=" + aclEnabled + "\n"
                + "encryptionInTransit=" + encryptionInTransit + "\n" + "authenticationModes=" + authenticationModes + "\n" + "publicAccessEnabled=" + publicAccessEnabled + "\n"
                + "intranetAccessEnabled=" + intranetAccessEnabled + "\n" + "tags=" + tags + "\n" + "createTime=" + createTime + "\n" + "expireTime=" + expireTime + "\n" + "}";
    }

}