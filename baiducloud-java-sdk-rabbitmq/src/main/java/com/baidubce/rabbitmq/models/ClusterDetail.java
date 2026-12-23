package com.baidubce.rabbitmq.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ClusterDetail {
    /**
     * 集群 ID。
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
     * 集群描述。
     */
    private String description;

    /**
     * 集群所属账号 ID。
     */
    private String accountId;

    /**
     * 地域标识，例如 `bj`。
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
     * 
     */
    private String state;

    /**
     * provisioned
     */
    private ProvisionedInfo provisioned;

    /**
     * 集群标签列表。查询到的标签为空时返回空数组，未获取标签信息时省略该字段。
     */
    private List<Tag> tags;

    /**
     * 集群创建时间，使用 UTC 时间。
     */
    private String createTime;

    public ClusterDetail setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }

    public String getClusterId() {
        return this.clusterId;
    }

    public ClusterDetail setClusterSid(String clusterSid) {
        this.clusterSid = clusterSid;
        return this;
    }

    public String getClusterSid() {
        return this.clusterSid;
    }

    public ClusterDetail setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public ClusterDetail setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public ClusterDetail setAccountId(String accountId) {
        this.accountId = accountId;
        return this;
    }

    public String getAccountId() {
        return this.accountId;
    }

    public ClusterDetail setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getRegion() {
        return this.region;
    }

    public ClusterDetail setType(String type) {
        this.type = type;
        return this;
    }

    public String getType() {
        return this.type;
    }

    public ClusterDetail setMode(String mode) {
        this.mode = mode;
        return this;
    }

    public String getMode() {
        return this.mode;
    }

    public ClusterDetail setState(String state) {
        this.state = state;
        return this;
    }

    public String getState() {
        return this.state;
    }

    public ClusterDetail setProvisioned(ProvisionedInfo provisioned) {
        this.provisioned = provisioned;
        return this;
    }

    public ProvisionedInfo getProvisioned() {
        return this.provisioned;
    }

    public ClusterDetail setTags(List<Tag> tags) {
        this.tags = tags;
        return this;
    }

    public List<Tag> getTags() {
        return this.tags;
    }

    public ClusterDetail setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    @Override
    public String toString() {
        return "ClusterDetail{" + "clusterId=" + clusterId + "\n" + "clusterSid=" + clusterSid + "\n" + "name=" + name + "\n" + "description=" + description + "\n" + "accountId="
                + accountId + "\n" + "region=" + region + "\n" + "type=" + type + "\n" + "mode=" + mode + "\n" + "state=" + state + "\n" + "provisioned=" + provisioned + "\n"
                + "tags=" + tags + "\n" + "createTime=" + createTime + "\n" + "}";
    }

}