package com.baidubce.nds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateRuleRequest extends BaseBceRequest {

    /**
    * trafficMirrorRuleId
    */
    @JsonIgnore
    private String trafficMirrorRuleId;

    /**
    * clientToken
    */
    @JsonIgnore
    private String clientToken;

    /**
    * action
    */
    @JsonIgnore
    private String action;

    /**
    * 规则的采集策略，取值：<br>**allow**：采集网络流量<br>**deny**：不采集网络流量
    */
    private String strategy;

    /**
    * 流量镜像筛选条件规则的描述，长度1-200
    */
    private String description;

    /**
    * 规则方向，取值：<br>**in**：入向<br>**out**：出向
    */
    private String direction;

    /**
    * 规则优先级，取值范围1-1000，数值越小，优先级越高，规则匹配顺序按优先级从高到低匹配。若两条规则其他都相同只有策略不同，则拒绝生效，允许不生效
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
    * 规则网络流量的源端口范围；端口范围为 1~65535；使用“-”隔开起始端口和终止端口，比如80-8080；或使用单端口，比如80；当更新后规则的protocol为icmp或者all时，srcPortRange只能为1~65535；
    */
    private String srcPortRange;

    /**
    * 规则网络流量的目的地址网段，IP或者CIDR格式
    */
    private String destIp;

    /**
    * 规则网络流量的目的端口范围；端口范围为 1~65535；使用“-”隔开起始端口和终止端口，比如80-8080；或使用单端口，比如80；当更新后规则的protocol为icmp或者all时，destPortRange只能为1~65535；
    */
    private String destPortRange;

    public String getTrafficMirrorRuleId() {
        return trafficMirrorRuleId;
    }

    public UpdateRuleRequest setTrafficMirrorRuleId(String trafficMirrorRuleId) {
        this.trafficMirrorRuleId = trafficMirrorRuleId;
        return this;
    }

    public String getClientToken() {
        return clientToken;
    }

    public UpdateRuleRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }

    public String getAction() {
        return action;
    }

    public UpdateRuleRequest setAction(String action) {
        this.action = action;
        return this;
    }

    public String getStrategy() {
        return strategy;
    }

    public UpdateRuleRequest setStrategy(String strategy) {
        this.strategy = strategy;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public UpdateRuleRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDirection() {
        return direction;
    }

    public UpdateRuleRequest setDirection(String direction) {
        this.direction = direction;
        return this;
    }

    public Integer getPriority() {
        return priority;
    }

    public UpdateRuleRequest setPriority(Integer priority) {
        this.priority = priority;
        return this;
    }

    public String getProtocol() {
        return protocol;
    }

    public UpdateRuleRequest setProtocol(String protocol) {
        this.protocol = protocol;
        return this;
    }

    public String getSrcIp() {
        return srcIp;
    }

    public UpdateRuleRequest setSrcIp(String srcIp) {
        this.srcIp = srcIp;
        return this;
    }

    public String getSrcPortRange() {
        return srcPortRange;
    }

    public UpdateRuleRequest setSrcPortRange(String srcPortRange) {
        this.srcPortRange = srcPortRange;
        return this;
    }

    public String getDestIp() {
        return destIp;
    }

    public UpdateRuleRequest setDestIp(String destIp) {
        this.destIp = destIp;
        return this;
    }

    public String getDestPortRange() {
        return destPortRange;
    }

    public UpdateRuleRequest setDestPortRange(String destPortRange) {
        this.destPortRange = destPortRange;
        return this;
    }

}
