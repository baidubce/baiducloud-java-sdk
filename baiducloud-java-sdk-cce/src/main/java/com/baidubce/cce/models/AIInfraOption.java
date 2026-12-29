package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AIInfraOption {
    /**
     * Serverless 中IP
     */
    private String serverLessRelayIP;

    /**
     * Serverless 中密码
     */
    private String serverLessRelayPW;

    /**
     * Hosts 文件配置
     */
    private String hostsFile;

    /**
     * 模板 ID
     */
    private String templateID;

    /**
     * Infra 集群名称
     */
    private String clusterName;

    public AIInfraOption setServerLessRelayIP(String serverLessRelayIP) {
        this.serverLessRelayIP = serverLessRelayIP;
        return this;
    }

    public String getServerLessRelayIP() {
        return this.serverLessRelayIP;
    }

    public AIInfraOption setServerLessRelayPW(String serverLessRelayPW) {
        this.serverLessRelayPW = serverLessRelayPW;
        return this;
    }

    public String getServerLessRelayPW() {
        return this.serverLessRelayPW;
    }

    public AIInfraOption setHostsFile(String hostsFile) {
        this.hostsFile = hostsFile;
        return this;
    }

    public String getHostsFile() {
        return this.hostsFile;
    }

    public AIInfraOption setTemplateID(String templateID) {
        this.templateID = templateID;
        return this;
    }

    public String getTemplateID() {
        return this.templateID;
    }

    public AIInfraOption setClusterName(String clusterName) {
        this.clusterName = clusterName;
        return this;
    }

    public String getClusterName() {
        return this.clusterName;
    }

    @Override
    public String toString() {
        return "AIInfraOption{" + "serverLessRelayIP=" + serverLessRelayIP + "\n" + "serverLessRelayPW=" + serverLessRelayPW + "\n" + "hostsFile=" + hostsFile + "\n"
                + "templateID=" + templateID + "\n" + "clusterName=" + clusterName + "\n" + "}";
    }

}