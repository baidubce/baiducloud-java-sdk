package com.baidubce.rds.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Dict {
    /**
     * 主机
     */
    private String entryHost;

    /**
     * 端口
     */
    private Integer entryPort;

    /**
     * 内网IP
     */
    private String vnetIp;

    /**
     * 公网IP
     */
    private String inetIp;

    /**
     * 公网状态。closed：关闭、online：开通
     */
    private String eipStatus;

    public Dict setEntryHost(String entryHost) {
        this.entryHost = entryHost;
        return this;
    }

    public String getEntryHost() {
        return this.entryHost;
    }

    public Dict setEntryPort(Integer entryPort) {
        this.entryPort = entryPort;
        return this;
    }

    public Integer getEntryPort() {
        return this.entryPort;
    }

    public Dict setVnetIp(String vnetIp) {
        this.vnetIp = vnetIp;
        return this;
    }

    public String getVnetIp() {
        return this.vnetIp;
    }

    public Dict setInetIp(String inetIp) {
        this.inetIp = inetIp;
        return this;
    }

    public String getInetIp() {
        return this.inetIp;
    }

    public Dict setEipStatus(String eipStatus) {
        this.eipStatus = eipStatus;
        return this;
    }

    public String getEipStatus() {
        return this.eipStatus;
    }

    @Override
    public String toString() {
        return "Dict{" + "entryHost=" + entryHost + "\n" + "entryPort=" + entryPort + "\n" + "vnetIp=" + vnetIp + "\n" + "inetIp=" + inetIp + "\n" + "eipStatus=" + eipStatus
                + "\n" + "}";
    }

}