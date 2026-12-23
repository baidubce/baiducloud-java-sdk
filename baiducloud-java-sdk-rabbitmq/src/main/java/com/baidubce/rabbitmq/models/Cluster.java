package com.baidubce.rabbitmq.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Cluster {
    /**
     * 集群 ID，可用于查询集群详情。
     */
    private String clusterId;

    /**
     * 集群短 ID。调用需要集群 ID 的接口时，请使用 `clusterId`。
     */
    private String clusterSid;

    /**
     * 集群名称。
     */
    private String name;

    /**
     * 所属地域，例如 `bj`。
     */
    private String region;

    /**
     * 集群类型，当前为 `PROVISIONED`。
     */
    private String type;

    /**
     * 部署模式，取值为 `HP` 或 `HA`。
     */
    private String mode;

    /**
     * 集群当前状态，例如 `NEW`（新建）、`ACTIVE`（服务中）或 `PRE_UPDATING`（准备变更）。
     */
    private String state;

    /**
     * RabbitMQ 版本号。
     */
    private String rabbitmqVersion;

    /**
     * 集群所在的可用区名称列表。名称格式为 `国家-region-可用区序列`，使用小写，例如北京可用区 A 为 `cn-bj-a`。
     */
    private List<String> zoneNames;

    /**
     * 付费方式，取值为 `Postpaid` 或 `Prepaid`。
     */
    private String payment;

    /**
     * 是否已开启公网访问。
     */
    private Boolean publicAccessEnabled;

    /**
     * 集群的认证方式列表，例如 `["SASL_PLAIN"]`。
     */
    private List<String> authenticationModes;

    /**
     * 集群标签列表。没有标签时返回空数组。
     */
    private List<Tag> tags;

    /**
     * 创建时间，使用 UTC 时间，例如 `2026-12-19T16:21:56Z`。
     */
    private String createTime;

    /**
     * 到期时间，使用 UTC 时间。没有到期时间时返回空字符串。
     */
    private String expireTime;

    public Cluster setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    public String getClusterId() {
        return this.clusterId;
    }

    public Cluster setClusterSid(String clusterSid) {
        this.clusterSid = clusterSid;
        return this;
    }

    public String getClusterSid() {
        return this.clusterSid;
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

    public Cluster setType(String type) {
        this.type = type;
        return this;
    }

    public String getType() {
        return this.type;
    }

    public Cluster setMode(String mode) {
        this.mode = mode;
        return this;
    }

    public String getMode() {
        return this.mode;
    }

    public Cluster setState(String state) {
        this.state = state;
        return this;
    }

    public String getState() {
        return this.state;
    }

    public Cluster setRabbitmqVersion(String rabbitmqVersion) {
        this.rabbitmqVersion = rabbitmqVersion;
        return this;
    }

    public String getRabbitmqVersion() {
        return this.rabbitmqVersion;
    }

    public Cluster setZoneNames(List<String> zoneNames) {
        this.zoneNames = zoneNames;
        return this;
    }

    public List<String> getZoneNames() {
        return this.zoneNames;
    }

    public Cluster setPayment(String payment) {
        this.payment = payment;
        return this;
    }

    public String getPayment() {
        return this.payment;
    }

    public Cluster setPublicAccessEnabled(Boolean publicAccessEnabled) {
        this.publicAccessEnabled = publicAccessEnabled;
        return this;
    }

    public Boolean getPublicAccessEnabled() {
        return this.publicAccessEnabled;
    }

    public Cluster setAuthenticationModes(List<String> authenticationModes) {
        this.authenticationModes = authenticationModes;
        return this;
    }

    public List<String> getAuthenticationModes() {
        return this.authenticationModes;
    }

    public Cluster setTags(List<Tag> tags) {
        this.tags = tags;
        return this;
    }

    public List<Tag> getTags() {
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
        return "Cluster{" + "clusterId=" + clusterId + "\n" + "clusterSid=" + clusterSid + "\n" + "name=" + name + "\n" + "region=" + region + "\n" + "type=" + type + "\n"
                + "mode=" + mode + "\n" + "state=" + state + "\n" + "rabbitmqVersion=" + rabbitmqVersion + "\n" + "zoneNames=" + zoneNames + "\n" + "payment=" + payment + "\n"
                + "publicAccessEnabled=" + publicAccessEnabled + "\n" + "authenticationModes=" + authenticationModes + "\n" + "tags=" + tags + "\n" + "createTime=" + createTime
                + "\n" + "expireTime=" + expireTime + "\n" + "}";
    }

}