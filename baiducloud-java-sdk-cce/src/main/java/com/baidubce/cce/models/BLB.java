package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class BLB {
    /**
     * BLB ID
     */
    private String id;

    /**
     * VPC IP 地址
     */
    private String vpcIP;

    /**
     * EIP 地址
     */
    private String eip;

    public BLB setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public BLB setVpcIP(String vpcIP) {
        this.vpcIP = vpcIP;
        return this;
    }

    public String getVpcIP() {
        return this.vpcIP;
    }

    public BLB setEip(String eip) {
        this.eip = eip;
        return this;
    }

    public String getEip() {
        return this.eip;
    }

    @Override
    public String toString() {
        return "BLB{" + "id=" + id + "\n" + "vpcIP=" + vpcIP + "\n" + "eip=" + eip + "\n" + "}";
    }

}