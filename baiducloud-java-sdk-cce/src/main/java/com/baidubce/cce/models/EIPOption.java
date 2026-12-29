package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EIPOption {
    /**
     * EIP 名称
     */
    private String eipName;

    /**
     * EIP的计费方式，可选 [ ByTraffic, ByBandwidth ]
     */
    private String eipChargeType;

    /**
     * EIP线路类型，可选[BGP(标准型BGP),BGP_S(增强型BGP),ChinaTelcom,ChinaUnicom,ChinaMobile]，默认标准BGP。
     */
    private String eipPurchaseType;

    /**
     * EIP 带宽. 按带宽计费取值范围是1-200. 按流量计费取值范围是1-1000
     */
    private Integer eipBandwidth;

    public EIPOption setEipName(String eipName) {
        this.eipName = eipName;
        return this;
    }

    public String getEipName() {
        return this.eipName;
    }

    public EIPOption setEipChargeType(String eipChargeType) {
        this.eipChargeType = eipChargeType;
        return this;
    }

    public String getEipChargeType() {
        return this.eipChargeType;
    }

    public EIPOption setEipPurchaseType(String eipPurchaseType) {
        this.eipPurchaseType = eipPurchaseType;
        return this;
    }

    public String getEipPurchaseType() {
        return this.eipPurchaseType;
    }

    public EIPOption setEipBandwidth(Integer eipBandwidth) {
        this.eipBandwidth = eipBandwidth;
        return this;
    }

    public Integer getEipBandwidth() {
        return this.eipBandwidth;
    }

    @Override
    public String toString() {
        return "EIPOption{" + "eipName=" + eipName + "\n" + "eipChargeType=" + eipChargeType + "\n" + "eipPurchaseType=" + eipPurchaseType + "\n" + "eipBandwidth=" + eipBandwidth
                + "\n" + "}";
    }

}