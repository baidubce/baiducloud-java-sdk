package com.baidubce.nds.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TrafficMirrorRule {
    /**
     * 流量镜像筛选条件规则ID
     */
    private String trafficMirrorRuleId;

    /**
     * 规则的采集策略，取值：<br>**allow**：采集网络流量<br>**deny**：不采集网络流量
     */
    private String strategy;

    /**
     * 流量镜像筛选条件规则的描述
     */
    private String description;

    /**
     * 规则方向，取值：<br>**in**：入向<br>**out**：出向
     */
    private String direction;

    /**
     * 网络类型，目前只支持取值4，表示IPv4
     */
    private Integer ipVersion;

    /**
     * 规则优先级，取值范围1-1000，数值越小，优先级越高，规则匹配顺序按优先级从高到低匹配；若两条规则其他都相同只有策略不同，则拒绝生效，允许不生效
     */
    private Integer priority;

    /**
     * 规则协议类型，取值tcp、udp、icmp、all
     */
    private String protocol;

    /**
     * 规则网络流量的源地址网段，IP或者CIDR格式
     */
    private String srcIp;

    /**
     * 规则网络流量的源端口范围；端口范围为 1~65535；使用“-”隔开起始端口和终止端口，比如80-8080；或使用单端口，比如80；当protocol为all或者icmp时，srcPortRange只能为1~65535
     */
    private String srcPortRange;

    /**
     * 规则网络流量的目的地址网段，IP或者CIDR格式
     */
    private String destIp;

    /**
     * 规则网络流量的目的端口范围；端口范围为 1~65535；使用“-”隔开起始端口和终止端口，比如80-8080；或使用单端口，比如80；当protocol为all或者icmp时，destPortRange只能为1~65535
     */
    private String destPortRange;

    /**
     * 规则创建时间
     */
    private String createdTime;

    public TrafficMirrorRule setTrafficMirrorRuleId(String trafficMirrorRuleId) {
        this.trafficMirrorRuleId = trafficMirrorRuleId;
        return this;
    }

    public String getTrafficMirrorRuleId() {
        return this.trafficMirrorRuleId;
    }

    public TrafficMirrorRule setStrategy(String strategy) {
        this.strategy = strategy;
        return this;
    }

    public String getStrategy() {
        return this.strategy;
    }

    public TrafficMirrorRule setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public TrafficMirrorRule setDirection(String direction) {
        this.direction = direction;
        return this;
    }

    public String getDirection() {
        return this.direction;
    }

    public TrafficMirrorRule setIpVersion(Integer ipVersion) {
        this.ipVersion = ipVersion;
        return this;
    }

    public Integer getIpVersion() {
        return this.ipVersion;
    }

    public TrafficMirrorRule setPriority(Integer priority) {
        this.priority = priority;
        return this;
    }

    public Integer getPriority() {
        return this.priority;
    }

    public TrafficMirrorRule setProtocol(String protocol) {
        this.protocol = protocol;
        return this;
    }

    public String getProtocol() {
        return this.protocol;
    }

    public TrafficMirrorRule setSrcIp(String srcIp) {
        this.srcIp = srcIp;
        return this;
    }

    public String getSrcIp() {
        return this.srcIp;
    }

    public TrafficMirrorRule setSrcPortRange(String srcPortRange) {
        this.srcPortRange = srcPortRange;
        return this;
    }

    public String getSrcPortRange() {
        return this.srcPortRange;
    }

    public TrafficMirrorRule setDestIp(String destIp) {
        this.destIp = destIp;
        return this;
    }

    public String getDestIp() {
        return this.destIp;
    }

    public TrafficMirrorRule setDestPortRange(String destPortRange) {
        this.destPortRange = destPortRange;
        return this;
    }

    public String getDestPortRange() {
        return this.destPortRange;
    }

    public TrafficMirrorRule setCreatedTime(String createdTime) {
        this.createdTime = createdTime;
        return this;
    }

    public String getCreatedTime() {
        return this.createdTime;
    }

    @Override
    public String toString() {
        return "TrafficMirrorRule{" + "trafficMirrorRuleId=" + trafficMirrorRuleId + "\n" + "strategy=" + strategy + "\n" + "description=" + description + "\n" + "direction="
                + direction + "\n" + "ipVersion=" + ipVersion + "\n" + "priority=" + priority + "\n" + "protocol=" + protocol + "\n" + "srcIp=" + srcIp + "\n" + "srcPortRange="
                + srcPortRange + "\n" + "destIp=" + destIp + "\n" + "destPortRange=" + destPortRange + "\n" + "createdTime=" + createdTime + "\n" + "}";
    }

}