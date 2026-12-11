package com.baidubce.nds.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TrafficMirrorRuleGroup {
    /**
     * 流量镜像筛选条件ID
     */
    private String trafficMirrorRuleGroupId;

    /**
     * 流量镜像筛选条件的名称
     */
    private String name;

    /**
     * 流量镜像筛选条件的描述
     */
    private String description;

    /**
     * 入向规则
     */
    private List<TrafficMirrorRule> ingressRules;

    /**
     * 出向规则
     */
    private List<TrafficMirrorRule> egressRules;

    /**
     * 筛选条件关联的流量镜像会话ID列表
     */
    private List<String> bindedMirrorSessionIds;

    /**
     * 流量镜像筛选条件创建时间
     */
    private String createdTime;

    public TrafficMirrorRuleGroup setTrafficMirrorRuleGroupId(String trafficMirrorRuleGroupId) {
        this.trafficMirrorRuleGroupId = trafficMirrorRuleGroupId;
        return this;
    }

    public String getTrafficMirrorRuleGroupId() {
        return this.trafficMirrorRuleGroupId;
    }

    public TrafficMirrorRuleGroup setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public TrafficMirrorRuleGroup setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public TrafficMirrorRuleGroup setIngressRules(List<TrafficMirrorRule> ingressRules) {
        this.ingressRules = ingressRules;
        return this;
    }

    public List<TrafficMirrorRule> getIngressRules() {
        return this.ingressRules;
    }

    public TrafficMirrorRuleGroup setEgressRules(List<TrafficMirrorRule> egressRules) {
        this.egressRules = egressRules;
        return this;
    }

    public List<TrafficMirrorRule> getEgressRules() {
        return this.egressRules;
    }

    public TrafficMirrorRuleGroup setBindedMirrorSessionIds(List<String> bindedMirrorSessionIds) {
        this.bindedMirrorSessionIds = bindedMirrorSessionIds;
        return this;
    }

    public List<String> getBindedMirrorSessionIds() {
        return this.bindedMirrorSessionIds;
    }

    public TrafficMirrorRuleGroup setCreatedTime(String createdTime) {
        this.createdTime = createdTime;
        return this;
    }

    public String getCreatedTime() {
        return this.createdTime;
    }

    @Override
    public String toString() {
        return "TrafficMirrorRuleGroup{" + "trafficMirrorRuleGroupId=" + trafficMirrorRuleGroupId + "\n" + "name=" + name + "\n" + "description=" + description + "\n"
                + "ingressRules=" + ingressRules + "\n" + "egressRules=" + egressRules + "\n" + "bindedMirrorSessionIds=" + bindedMirrorSessionIds + "\n" + "createdTime="
                + createdTime + "\n" + "}";
    }

}