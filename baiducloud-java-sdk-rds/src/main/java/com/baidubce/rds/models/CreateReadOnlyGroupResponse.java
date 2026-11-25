package com.baidubce.rds.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateReadOnlyGroupResponse extends BaseBceResponse {

    /**
    * 只读组ID
    */
    private String roGroupId;

    /**
    * 只读组状态：creating
    */
    private String status;

    /**
    * 只读组名称 。支持数字、大小写字母、中文以及英文下划线，字母开头且不超过32个字符
    */
    private String roGroupName;

    /**
    * 指定实例 ID
    */
    private String sourceAppId;

    /**
    * 绑定资源数，创建时，默认为0
    */
    private Integer appAmount;

    /**
    * VPC ID
    */
    private String vpcId;

    /**
    * 子网 ID
    */
    private String subnetId;

    /**
    * RequestBody参数
    */
    private Boolean enableDelayOff;

    /**
    * 延迟阈值，取值为大于等于0的整数。默认为10
    */
    private Integer delayThreshold;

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
    * 否
    */
    private String bgwGroupId;

    /**
    * endpoint
    */
    private Dict endpoint;

    public String getRoGroupId() {
        return roGroupId;
    }

    public CreateReadOnlyGroupResponse setRoGroupId(String roGroupId) {
        this.roGroupId = roGroupId;
        return this;
    }

    public String getStatus() {
        return status;
    }

    public CreateReadOnlyGroupResponse setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getRoGroupName() {
        return roGroupName;
    }

    public CreateReadOnlyGroupResponse setRoGroupName(String roGroupName) {
        this.roGroupName = roGroupName;
        return this;
    }

    public String getSourceAppId() {
        return sourceAppId;
    }

    public CreateReadOnlyGroupResponse setSourceAppId(String sourceAppId) {
        this.sourceAppId = sourceAppId;
        return this;
    }

    public Integer getAppAmount() {
        return appAmount;
    }

    public CreateReadOnlyGroupResponse setAppAmount(Integer appAmount) {
        this.appAmount = appAmount;
        return this;
    }

    public String getVpcId() {
        return vpcId;
    }

    public CreateReadOnlyGroupResponse setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }

    public String getSubnetId() {
        return subnetId;
    }

    public CreateReadOnlyGroupResponse setSubnetId(String subnetId) {
        this.subnetId = subnetId;
        return this;
    }

    public Boolean getEnableDelayOff() {
        return enableDelayOff;
    }

    public CreateReadOnlyGroupResponse setEnableDelayOff(Boolean enableDelayOff) {
        this.enableDelayOff = enableDelayOff;
        return this;
    }

    public Integer getDelayThreshold() {
        return delayThreshold;
    }

    public CreateReadOnlyGroupResponse setDelayThreshold(Integer delayThreshold) {
        this.delayThreshold = delayThreshold;
        return this;
    }

    public Integer getLeastAppAmount() {
        return leastAppAmount;
    }

    public CreateReadOnlyGroupResponse setLeastAppAmount(Integer leastAppAmount) {
        this.leastAppAmount = leastAppAmount;
        return this;
    }

    public Boolean getBalanceReload() {
        return balanceReload;
    }

    public CreateReadOnlyGroupResponse setBalanceReload(Boolean balanceReload) {
        this.balanceReload = balanceReload;
        return this;
    }

    public Boolean getBgwGroupExclusive() {
        return bgwGroupExclusive;
    }

    public CreateReadOnlyGroupResponse setBgwGroupExclusive(Boolean bgwGroupExclusive) {
        this.bgwGroupExclusive = bgwGroupExclusive;
        return this;
    }

    public String getBgwGroupId() {
        return bgwGroupId;
    }

    public CreateReadOnlyGroupResponse setBgwGroupId(String bgwGroupId) {
        this.bgwGroupId = bgwGroupId;
        return this;
    }

    public Dict getEndpoint() {
        return endpoint;
    }

    public CreateReadOnlyGroupResponse setEndpoint(Dict endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    @Override
    public String toString() {
        return "CreateReadOnlyGroupResponse{" + "roGroupId=" + roGroupId + "\n" + "status=" + status + "\n" + "roGroupName=" + roGroupName + "\n" + "sourceAppId=" + sourceAppId
                + "\n" + "appAmount=" + appAmount + "\n" + "vpcId=" + vpcId + "\n" + "subnetId=" + subnetId + "\n" + "enableDelayOff=" + enableDelayOff + "\n" + "delayThreshold="
                + delayThreshold + "\n" + "leastAppAmount=" + leastAppAmount + "\n" + "balanceReload=" + balanceReload + "\n" + "bgwGroupExclusive=" + bgwGroupExclusive + "\n"
                + "bgwGroupId=" + bgwGroupId + "\n" + "endpoint=" + endpoint + "\n" + "}";
    }

}
