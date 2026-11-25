package com.baidubce.rds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateReadOnlyGroupRequest extends BaseBceRequest {

    /**
    * sourceAppId
    */
    @JsonIgnore
    private String sourceAppId;

    /**
    * VPC ID
    */
    private String vpcId;

    /**
    * 子网 ID
    */
    private String subnetId;

    /**
    * 只读组名称
    */
    private String roGroupName;

    /**
    * 是否启用延迟剔除，默认为关闭。启用后，组内的只读实例一旦发生延迟且达到阈值后，在满足最少实例保留数目条件下会将其剔除出组
    */
    private Boolean enableDelayOff;

    /**
    * 组内最少保留实例数目，取值为0~5之间的整数。默认为1
    */
    private Integer leastAppAmount;

    /**
    * 是否启用重新负载均衡开关，默认为关闭。启用后，组内只读实例发生权重修改时会断开老连接
    */
    private Boolean balanceReload;

    /**
    * 分配到共享集群还是专属集群，默认false
    */
    private Boolean bgwGroupExclusive;

    /**
    * 集群ID， 如果传了，要将blb分配到哪个集群；如果不传有专属集群用默认配置最少的专属集群，没有专属集群用配置最少的共享集群
    */
    private String bgwGroupId;

    /**
    * 服务端口，MySQL默认为3306
    */
    private Integer entryPort;

    /**
    * 内网IP
    */
    private String vnetIp;

    /**
    * 延迟阈值，取值为大于等于0的整数。默认为10
    */
    private Integer delayThreshold;

    public String getSourceAppId() {
        return sourceAppId;
    }

    public CreateReadOnlyGroupRequest setSourceAppId(String sourceAppId) {
        this.sourceAppId = sourceAppId;
        return this;
    }

    public String getVpcId() {
        return vpcId;
    }

    public CreateReadOnlyGroupRequest setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }

    public String getSubnetId() {
        return subnetId;
    }

    public CreateReadOnlyGroupRequest setSubnetId(String subnetId) {
        this.subnetId = subnetId;
        return this;
    }

    public String getRoGroupName() {
        return roGroupName;
    }

    public CreateReadOnlyGroupRequest setRoGroupName(String roGroupName) {
        this.roGroupName = roGroupName;
        return this;
    }

    public Boolean getEnableDelayOff() {
        return enableDelayOff;
    }

    public CreateReadOnlyGroupRequest setEnableDelayOff(Boolean enableDelayOff) {
        this.enableDelayOff = enableDelayOff;
        return this;
    }

    public Integer getLeastAppAmount() {
        return leastAppAmount;
    }

    public CreateReadOnlyGroupRequest setLeastAppAmount(Integer leastAppAmount) {
        this.leastAppAmount = leastAppAmount;
        return this;
    }

    public Boolean getBalanceReload() {
        return balanceReload;
    }

    public CreateReadOnlyGroupRequest setBalanceReload(Boolean balanceReload) {
        this.balanceReload = balanceReload;
        return this;
    }

    public Boolean getBgwGroupExclusive() {
        return bgwGroupExclusive;
    }

    public CreateReadOnlyGroupRequest setBgwGroupExclusive(Boolean bgwGroupExclusive) {
        this.bgwGroupExclusive = bgwGroupExclusive;
        return this;
    }

    public String getBgwGroupId() {
        return bgwGroupId;
    }

    public CreateReadOnlyGroupRequest setBgwGroupId(String bgwGroupId) {
        this.bgwGroupId = bgwGroupId;
        return this;
    }

    public Integer getEntryPort() {
        return entryPort;
    }

    public CreateReadOnlyGroupRequest setEntryPort(Integer entryPort) {
        this.entryPort = entryPort;
        return this;
    }

    public String getVnetIp() {
        return vnetIp;
    }

    public CreateReadOnlyGroupRequest setVnetIp(String vnetIp) {
        this.vnetIp = vnetIp;
        return this;
    }

    public Integer getDelayThreshold() {
        return delayThreshold;
    }

    public CreateReadOnlyGroupRequest setDelayThreshold(Integer delayThreshold) {
        this.delayThreshold = delayThreshold;
        return this;
    }

}
