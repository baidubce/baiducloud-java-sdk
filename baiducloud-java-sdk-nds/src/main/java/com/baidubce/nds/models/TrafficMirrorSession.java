package com.baidubce.nds.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TrafficMirrorSession {
    /**
     * 流量镜像会话的ID
     */
    private String trafficMirrorSessionId;

    /**
     * 流量镜像会话的名称
     */
    private String name;

    /**
     * 流量镜像会话的描述
     */
    private String description;

    /**
     * 流量镜像会话的状态，“running”表示启用，“paused”表示暂停
     */
    private String status;

    /**
     * 流量镜像源类型：<br>**eip**：弹性公网IP<br>**nat**：增强型nat网关<br>**peerconn**：对等连接<br>**dcgw**：专线网关<br>**csn**：云智能网
     */
    private String sourceType;

    /**
     * 流量镜像源实例ID
     */
    private String sourceId;

    /**
     * 流量镜像源所属实例ID，仅当sourceType为peerconn或csn时有值
     */
    private String sourceRootId;

    /**
     * 流量镜像会话目的类型
     */
    private String destType;

    /**
     * 流量镜像会话目的实例ID
     */
    private String destId;

    /**
     * 筛选条件ID
     */
    private String trafficMirrorRuleGroupId;

    /**
     * VXLAN Network Identifier，用来区分不同的镜像流量
     */
    private Integer vni;

    /**
     * 数据包长度，镜像的每个数据包中的字节数，0代表全部字节
     */
    private Integer packetLength;

    /**
     * 流量镜像会话创建时间
     */
    private String createdTime;

    public TrafficMirrorSession setTrafficMirrorSessionId(String trafficMirrorSessionId) {
        this.trafficMirrorSessionId = trafficMirrorSessionId;
        return this;
    }

    public String getTrafficMirrorSessionId() {
        return this.trafficMirrorSessionId;
    }

    public TrafficMirrorSession setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public TrafficMirrorSession setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public TrafficMirrorSession setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getStatus() {
        return this.status;
    }

    public TrafficMirrorSession setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }

    public String getSourceType() {
        return this.sourceType;
    }

    public TrafficMirrorSession setSourceId(String sourceId) {
        this.sourceId = sourceId;
        return this;
    }

    public String getSourceId() {
        return this.sourceId;
    }

    public TrafficMirrorSession setSourceRootId(String sourceRootId) {
        this.sourceRootId = sourceRootId;
        return this;
    }

    public String getSourceRootId() {
        return this.sourceRootId;
    }

    public TrafficMirrorSession setDestType(String destType) {
        this.destType = destType;
        return this;
    }

    public String getDestType() {
        return this.destType;
    }

    public TrafficMirrorSession setDestId(String destId) {
        this.destId = destId;
        return this;
    }

    public String getDestId() {
        return this.destId;
    }

    public TrafficMirrorSession setTrafficMirrorRuleGroupId(String trafficMirrorRuleGroupId) {
        this.trafficMirrorRuleGroupId = trafficMirrorRuleGroupId;
        return this;
    }

    public String getTrafficMirrorRuleGroupId() {
        return this.trafficMirrorRuleGroupId;
    }

    public TrafficMirrorSession setVni(Integer vni) {
        this.vni = vni;
        return this;
    }

    public Integer getVni() {
        return this.vni;
    }

    public TrafficMirrorSession setPacketLength(Integer packetLength) {
        this.packetLength = packetLength;
        return this;
    }

    public Integer getPacketLength() {
        return this.packetLength;
    }

    public TrafficMirrorSession setCreatedTime(String createdTime) {
        this.createdTime = createdTime;
        return this;
    }

    public String getCreatedTime() {
        return this.createdTime;
    }

    @Override
    public String toString() {
        return "TrafficMirrorSession{" + "trafficMirrorSessionId=" + trafficMirrorSessionId + "\n" + "name=" + name + "\n" + "description=" + description + "\n" + "status="
                + status + "\n" + "sourceType=" + sourceType + "\n" + "sourceId=" + sourceId + "\n" + "sourceRootId=" + sourceRootId + "\n" + "destType=" + destType + "\n"
                + "destId=" + destId + "\n" + "trafficMirrorRuleGroupId=" + trafficMirrorRuleGroupId + "\n" + "vni=" + vni + "\n" + "packetLength=" + packetLength + "\n"
                + "createdTime=" + createdTime + "\n" + "}";
    }

}