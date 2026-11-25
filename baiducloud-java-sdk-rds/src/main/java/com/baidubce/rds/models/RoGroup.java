package com.baidubce.rds.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RoGroup {
    /**
     * 只读组ID
     */
    private String roGroupId;

    /**
     * 只读组名称
     */
    private String roGroupName;

    /**
     * roGroupEndpoint
     */
    private InstanceDict roGroupEndpoint;

    /**
     * VPC ID
     */
    private String vpcId;

    /**
     * 子网ID
     */
    private String subnetId;

    /**
     * 外网访问功能状态,参考[公网状态表](/doc/RDS/s/9jwvz0wd3#%E5%85%AC%E7%BD%91%E8%AE%BF%E9%97%AE%E7%8A%B6%E6%80%81)。
     */
    private String eipStatus;

    /**
     * 只读组列表。
     */
    private List<AppList> roGroupAppList;

    /**
     * simpleVpcVo
     */
    @JsonProperty("SimpleVpcVo")
    private SimpleVpcVo simpleVpcVo;

    /**
     * subnetVo
     */
    private SubnetVo subnetVo;

    /**
     * vpcVo
     */
    private SimpleVpcVo vpcVo;

    /**
     * 只读组状态
     */
    private String status;

    /**
     * endpoint
     */
    private Dict endpoint;

    /**
     * 指定实例ID
     */
    private String sourceAppId;

    /**
     * 实例短ID
     */
    private String instanceShortId;

    /**
     * 只读组绑定只读实例数量
     */
    private Integer appAmount;

    /**
     * 只读组详情
     */
    private List<AppList> appList;

    /**
     * 是否启用延迟剔除。true：启用，false：未启用
     */
    private Boolean enableDelayOff;

    /**
     * 延迟阈值
     */
    private Integer delayThreshold;

    /**
     * 组内最少保留实例数目
     */
    private Integer leastAppAmount;

    /**
     * 是否启用重新负载均衡开关,true：启用，false：未启用。
     */
    private Boolean balanceReload;

    /**
     * 分配到共享集群还是专属集群,true：共享集群、false专属集群。
     */
    private Boolean bgwGroupExclusive;

    /**
     * 集群ID
     */
    private String bgwGroupId;

    /**
     * 地域。如：bj、cd
     */
    private String region;

    public RoGroup setRoGroupId(String roGroupId) {
        this.roGroupId = roGroupId;
        return this;
    }

    public String getRoGroupId() {
        return this.roGroupId;
    }

    public RoGroup setRoGroupName(String roGroupName) {
        this.roGroupName = roGroupName;
        return this;
    }

    public String getRoGroupName() {
        return this.roGroupName;
    }

    public RoGroup setRoGroupEndpoint(InstanceDict roGroupEndpoint) {
        this.roGroupEndpoint = roGroupEndpoint;
        return this;
    }

    public InstanceDict getRoGroupEndpoint() {
        return this.roGroupEndpoint;
    }

    public RoGroup setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }

    public String getVpcId() {
        return this.vpcId;
    }

    public RoGroup setSubnetId(String subnetId) {
        this.subnetId = subnetId;
        return this;
    }

    public String getSubnetId() {
        return this.subnetId;
    }

    public RoGroup setEipStatus(String eipStatus) {
        this.eipStatus = eipStatus;
        return this;
    }

    public String getEipStatus() {
        return this.eipStatus;
    }

    public RoGroup setRoGroupAppList(List<AppList> roGroupAppList) {
        this.roGroupAppList = roGroupAppList;
        return this;
    }

    public List<AppList> getRoGroupAppList() {
        return this.roGroupAppList;
    }

    public RoGroup setSimpleVpcVo(SimpleVpcVo simpleVpcVo) {
        this.simpleVpcVo = simpleVpcVo;
        return this;
    }

    public SimpleVpcVo getSimpleVpcVo() {
        return this.simpleVpcVo;
    }

    public RoGroup setSubnetVo(SubnetVo subnetVo) {
        this.subnetVo = subnetVo;
        return this;
    }

    public SubnetVo getSubnetVo() {
        return this.subnetVo;
    }

    public RoGroup setVpcVo(SimpleVpcVo vpcVo) {
        this.vpcVo = vpcVo;
        return this;
    }

    public SimpleVpcVo getVpcVo() {
        return this.vpcVo;
    }

    public RoGroup setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getStatus() {
        return this.status;
    }

    public RoGroup setEndpoint(Dict endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public Dict getEndpoint() {
        return this.endpoint;
    }

    public RoGroup setSourceAppId(String sourceAppId) {
        this.sourceAppId = sourceAppId;
        return this;
    }

    public String getSourceAppId() {
        return this.sourceAppId;
    }

    public RoGroup setInstanceShortId(String instanceShortId) {
        this.instanceShortId = instanceShortId;
        return this;
    }

    public String getInstanceShortId() {
        return this.instanceShortId;
    }

    public RoGroup setAppAmount(Integer appAmount) {
        this.appAmount = appAmount;
        return this;
    }

    public Integer getAppAmount() {
        return this.appAmount;
    }

    public RoGroup setAppList(List<AppList> appList) {
        this.appList = appList;
        return this;
    }

    public List<AppList> getAppList() {
        return this.appList;
    }

    public RoGroup setEnableDelayOff(Boolean enableDelayOff) {
        this.enableDelayOff = enableDelayOff;
        return this;
    }

    public Boolean getEnableDelayOff() {
        return this.enableDelayOff;
    }

    public RoGroup setDelayThreshold(Integer delayThreshold) {
        this.delayThreshold = delayThreshold;
        return this;
    }

    public Integer getDelayThreshold() {
        return this.delayThreshold;
    }

    public RoGroup setLeastAppAmount(Integer leastAppAmount) {
        this.leastAppAmount = leastAppAmount;
        return this;
    }

    public Integer getLeastAppAmount() {
        return this.leastAppAmount;
    }

    public RoGroup setBalanceReload(Boolean balanceReload) {
        this.balanceReload = balanceReload;
        return this;
    }

    public Boolean getBalanceReload() {
        return this.balanceReload;
    }

    public RoGroup setBgwGroupExclusive(Boolean bgwGroupExclusive) {
        this.bgwGroupExclusive = bgwGroupExclusive;
        return this;
    }

    public Boolean getBgwGroupExclusive() {
        return this.bgwGroupExclusive;
    }

    public RoGroup setBgwGroupId(String bgwGroupId) {
        this.bgwGroupId = bgwGroupId;
        return this;
    }

    public String getBgwGroupId() {
        return this.bgwGroupId;
    }

    public RoGroup setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getRegion() {
        return this.region;
    }

    @Override
    public String toString() {
        return "RoGroup{" + "roGroupId=" + roGroupId + "\n" + "roGroupName=" + roGroupName + "\n" + "roGroupEndpoint=" + roGroupEndpoint + "\n" + "vpcId=" + vpcId + "\n"
                + "subnetId=" + subnetId + "\n" + "eipStatus=" + eipStatus + "\n" + "roGroupAppList=" + roGroupAppList + "\n" + "simpleVpcVo=" + simpleVpcVo + "\n" + "subnetVo="
                + subnetVo + "\n" + "vpcVo=" + vpcVo + "\n" + "status=" + status + "\n" + "endpoint=" + endpoint + "\n" + "sourceAppId=" + sourceAppId + "\n" + "instanceShortId="
                + instanceShortId + "\n" + "appAmount=" + appAmount + "\n" + "appList=" + appList + "\n" + "enableDelayOff=" + enableDelayOff + "\n" + "delayThreshold="
                + delayThreshold + "\n" + "leastAppAmount=" + leastAppAmount + "\n" + "balanceReload=" + balanceReload + "\n" + "bgwGroupExclusive=" + bgwGroupExclusive + "\n"
                + "bgwGroupId=" + bgwGroupId + "\n" + "region=" + region + "\n" + "}";
    }

}