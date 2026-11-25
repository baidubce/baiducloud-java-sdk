package com.baidubce.rds.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InstanceDict {
    /**
     * 端口范围：1024 - 65535
     */
    private Integer port;

    /**
     * 内网IP
     */
    private String vnetIp;

    /**
     * 外网IP
     */
    private String inetIp;

    /**
     * address由小写字母、数字或者-组成， 以小写字母开头，长度在3-30之间；不包含后缀
     */
    private String address;

    public InstanceDict setPort(Integer port) {
        this.port = port;
        return this;
    }

    public Integer getPort() {
        return this.port;
    }

    public InstanceDict setVnetIp(String vnetIp) {
        this.vnetIp = vnetIp;
        return this;
    }

    public String getVnetIp() {
        return this.vnetIp;
    }

    public InstanceDict setInetIp(String inetIp) {
        this.inetIp = inetIp;
        return this;
    }

    public String getInetIp() {
        return this.inetIp;
    }

    public InstanceDict setAddress(String address) {
        this.address = address;
        return this;
    }

    public String getAddress() {
        return this.address;
    }

    @Override
    public String toString() {
        return "InstanceDict{" + "port=" + port + "\n" + "vnetIp=" + vnetIp + "\n" + "inetIp=" + inetIp + "\n" + "address=" + address + "\n" + "}";
    }

}