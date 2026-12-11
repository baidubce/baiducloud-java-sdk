package com.baidubce.nds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateRuleRequest extends BaseBceRequest {

    /**
    * trafficMirrorRuleGroupId
    */
    @JsonIgnore
    private String trafficMirrorRuleGroupId;

    /**
    * clientToken
    */
    @JsonIgnore
    private String clientToken;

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
    * 规则网络流量的源端口范围；端口范围为 1~65535；使用“-”隔开起始端口和终止端口，比如80-8080；或使用单端口，比如80；当protocol为all或者icmp时，srcPortRange只能为1-65535
    */
    private String srcPortRange;

    /**
    * 规则网络流量的目的地址网段，IP或者CIDR格式
    */
    private String destIp;

    /**
    * 规则网络流量的目的端口范围；端口范围为 1~65535；使用“-”隔开起始端口和终止端口，比如80-8080；或使用单端口，比如80；当protocol为all或者icmp时，destPortRange只能为1-65535
    */
    private String destPortRange;

    public String getTrafficMirrorRuleGroupId() {
        return trafficMirrorRuleGroupId;
    }

    public CreateRuleRequest setTrafficMirrorRuleGroupId(String trafficMirrorRuleGroupId) {
        this.trafficMirrorRuleGroupId = trafficMirrorRuleGroupId;
        return this;
    }

    public String getClientToken() {
        return clientToken;
    }

    public CreateRuleRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }

    public String getStrategy() {
        return strategy;
    }

    public CreateRuleRequest setStrategy(String strategy) {
        this.strategy = strategy;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateRuleRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDirection() {
        return direction;
    }

    public CreateRuleRequest setDirection(String direction) {
        this.direction = direction;
        return this;
    }

    public Integer getIpVersion() {
        return ipVersion;
    }

    public CreateRuleRequest setIpVersion(Integer ipVersion) {
        this.ipVersion = ipVersion;
        return this;
    }

    public Integer getPriority() {
        return priority;
    }

    public CreateRuleRequest setPriority(Integer priority) {
        this.priority = priority;
        return this;
    }

    public String getProtocol() {
        return protocol;
    }

    public CreateRuleRequest setProtocol(String protocol) {
        this.protocol = protocol;
        return this;
    }

    public String getSrcIp() {
        return srcIp;
    }

    public CreateRuleRequest setSrcIp(String srcIp) {
        this.srcIp = srcIp;
        return this;
    }

    public String getSrcPortRange() {
        return srcPortRange;
    }

    public CreateRuleRequest setSrcPortRange(String srcPortRange) {
        this.srcPortRange = srcPortRange;
        return this;
    }

    public String getDestIp() {
        return destIp;
    }

    public CreateRuleRequest setDestIp(String destIp) {
        this.destIp = destIp;
        return this;
    }

    public String getDestPortRange() {
        return destPortRange;
    }

    public CreateRuleRequest setDestPortRange(String destPortRange) {
        this.destPortRange = destPortRange;
        return this;
    }

}
