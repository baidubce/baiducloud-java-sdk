package com.baidubce.rds.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryReadOnlyGroupDetailsResponse extends BaseBceResponse {

    /**
    * 只读组ID
    */
    private String roGroupId;

    /**
    * 只读组状态:available(可用),creating(创建中)
    */
    private String status;

    /**
    * 只读组名称
    */
    private String roGroupName;

    /**
    * endpoint
    */
    private Dict endpoint;

    /**
    * 实例ID
    */
    private String sourceAppId;

    /**
    * 关联只读组的只读实例数量
    */
    private Integer appAmount;

    /**
    * 关联只读组的只读实例列表
    */
    private List<AppList> appList;

    /**
    * VPC ID
    */
    private String vpcId;

    /**
    * 是否启用延迟剔除。true：启用，false：未启用，默认为关闭。启用后，组内的只读实例一旦发生延迟且达到阈值后，在满足最少实例保留数目条件下会将其剔除出组
    */
    private Boolean enableDelayOff;

    /**
    * 延迟阈值
    */
    private Integer delayThreshold;

    /**
    * 组内最少保留实例数目，取值为0~5之间的整数。默认为1
    */
    private Integer leastAppAmount;

    /**
    * 是否启用重新负载均衡开关。true：启用，false：未启用
    */
    private Boolean balanceReload;

    /**
    * 分配到共享集群还是专属集群。true：共享集群、false专属集群
    */
    private Boolean bgwGroupExclusive;

    /**
    * 集群ID， 如果传了，要将blb分配到哪个集群；如果不传有专属集群用默认配置最少的专属集群，没有专属集群用配置最少的共享集群
    */
    private String bgwGroupId;

    /**
    * 地域。如：bj、cd
    */
    private String region;

    public String getRoGroupId() {
        return roGroupId;
    }

    public QueryReadOnlyGroupDetailsResponse setRoGroupId(String roGroupId) {
        this.roGroupId = roGroupId;
        return this;
    }

    public String getStatus() {
        return status;
    }

    public QueryReadOnlyGroupDetailsResponse setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getRoGroupName() {
        return roGroupName;
    }

    public QueryReadOnlyGroupDetailsResponse setRoGroupName(String roGroupName) {
        this.roGroupName = roGroupName;
        return this;
    }

    public Dict getEndpoint() {
        return endpoint;
    }

    public QueryReadOnlyGroupDetailsResponse setEndpoint(Dict endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public String getSourceAppId() {
        return sourceAppId;
    }

    public QueryReadOnlyGroupDetailsResponse setSourceAppId(String sourceAppId) {
        this.sourceAppId = sourceAppId;
        return this;
    }

    public Integer getAppAmount() {
        return appAmount;
    }

    public QueryReadOnlyGroupDetailsResponse setAppAmount(Integer appAmount) {
        this.appAmount = appAmount;
        return this;
    }

    public List<AppList> getAppList() {
        return appList;
    }

    public QueryReadOnlyGroupDetailsResponse setAppList(List<AppList> appList) {
        this.appList = appList;
        return this;
    }

    public String getVpcId() {
        return vpcId;
    }

    public QueryReadOnlyGroupDetailsResponse setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }

    public Boolean getEnableDelayOff() {
        return enableDelayOff;
    }

    public QueryReadOnlyGroupDetailsResponse setEnableDelayOff(Boolean enableDelayOff) {
        this.enableDelayOff = enableDelayOff;
        return this;
    }

    public Integer getDelayThreshold() {
        return delayThreshold;
    }

    public QueryReadOnlyGroupDetailsResponse setDelayThreshold(Integer delayThreshold) {
        this.delayThreshold = delayThreshold;
        return this;
    }

    public Integer getLeastAppAmount() {
        return leastAppAmount;
    }

    public QueryReadOnlyGroupDetailsResponse setLeastAppAmount(Integer leastAppAmount) {
        this.leastAppAmount = leastAppAmount;
        return this;
    }

    public Boolean getBalanceReload() {
        return balanceReload;
    }

    public QueryReadOnlyGroupDetailsResponse setBalanceReload(Boolean balanceReload) {
        this.balanceReload = balanceReload;
        return this;
    }

    public Boolean getBgwGroupExclusive() {
        return bgwGroupExclusive;
    }

    public QueryReadOnlyGroupDetailsResponse setBgwGroupExclusive(Boolean bgwGroupExclusive) {
        this.bgwGroupExclusive = bgwGroupExclusive;
        return this;
    }

    public String getBgwGroupId() {
        return bgwGroupId;
    }

    public QueryReadOnlyGroupDetailsResponse setBgwGroupId(String bgwGroupId) {
        this.bgwGroupId = bgwGroupId;
        return this;
    }

    public String getRegion() {
        return region;
    }

    public QueryReadOnlyGroupDetailsResponse setRegion(String region) {
        this.region = region;
        return this;
    }

    @Override
    public String toString() {
        return "QueryReadOnlyGroupDetailsResponse{" + "roGroupId=" + roGroupId + "\n" + "status=" + status + "\n" + "roGroupName=" + roGroupName + "\n" + "endpoint=" + endpoint
                + "\n" + "sourceAppId=" + sourceAppId + "\n" + "appAmount=" + appAmount + "\n" + "appList=" + appList + "\n" + "vpcId=" + vpcId + "\n" + "enableDelayOff="
                + enableDelayOff + "\n" + "delayThreshold=" + delayThreshold + "\n" + "leastAppAmount=" + leastAppAmount + "\n" + "balanceReload=" + balanceReload + "\n"
                + "bgwGroupExclusive=" + bgwGroupExclusive + "\n" + "bgwGroupId=" + bgwGroupId + "\n" + "region=" + region + "\n" + "}";
    }

}
