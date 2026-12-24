package com.baidubce.aihc.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ServiceStatus {
    /**
     * accessIPs
     */
    private AccessIPConf accessIPs;

    /**
     * 访问端口
     */
    private List<AccessPortConf> accessPorts;

    /**
     * BLB实例ID
     */
    private String blbShortId;

    /**
     * aiGateway
     */
    private AIGateWay aiGateway;

    /**
     * briefStat
     */
    private ServiceBriefStat briefStat;

    public ServiceStatus setAccessIPs(AccessIPConf accessIPs) {
        this.accessIPs = accessIPs;
        return this;
    }

    public AccessIPConf getAccessIPs() {
        return this.accessIPs;
    }

    public ServiceStatus setAccessPorts(List<AccessPortConf> accessPorts) {
        this.accessPorts = accessPorts;
        return this;
    }

    public List<AccessPortConf> getAccessPorts() {
        return this.accessPorts;
    }

    public ServiceStatus setBlbShortId(String blbShortId) {
        this.blbShortId = blbShortId;
        return this;
    }

    public String getBlbShortId() {
        return this.blbShortId;
    }

    public ServiceStatus setAiGateway(AIGateWay aiGateway) {
        this.aiGateway = aiGateway;
        return this;
    }

    public AIGateWay getAiGateway() {
        return this.aiGateway;
    }

    public ServiceStatus setBriefStat(ServiceBriefStat briefStat) {
        this.briefStat = briefStat;
        return this;
    }

    public ServiceBriefStat getBriefStat() {
        return this.briefStat;
    }

    @Override
    public String toString() {
        return "ServiceStatus{" + "accessIPs=" + accessIPs + "\n" + "accessPorts=" + accessPorts + "\n" + "blbShortId=" + blbShortId + "\n" + "aiGateway=" + aiGateway + "\n"
                + "briefStat=" + briefStat + "\n" + "}";
    }

}