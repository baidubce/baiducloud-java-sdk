package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class InstancePreChargingOption {
    /**
     * 购买时间
     */
    private Integer purchaseTime;

    /**
     * 购买时间单位
     */
    private String purchaseTimeUnit;

    /**
     * 是
     */
    private Boolean autoRenew;

    /**
     * 续费单位
     */
    private String autoRenewTimeUnit;

    /**
     * 续费时间
     */
    private Integer autoRenewTime;

    public InstancePreChargingOption setPurchaseTime(Integer purchaseTime) {
        this.purchaseTime = purchaseTime;
        return this;
    }

    public Integer getPurchaseTime() {
        return this.purchaseTime;
    }

    public InstancePreChargingOption setPurchaseTimeUnit(String purchaseTimeUnit) {
        this.purchaseTimeUnit = purchaseTimeUnit;
        return this;
    }

    public String getPurchaseTimeUnit() {
        return this.purchaseTimeUnit;
    }

    public InstancePreChargingOption setAutoRenew(Boolean autoRenew) {
        this.autoRenew = autoRenew;
        return this;
    }

    public Boolean getAutoRenew() {
        return this.autoRenew;
    }

    public InstancePreChargingOption setAutoRenewTimeUnit(String autoRenewTimeUnit) {
        this.autoRenewTimeUnit = autoRenewTimeUnit;
        return this;
    }

    public String getAutoRenewTimeUnit() {
        return this.autoRenewTimeUnit;
    }

    public InstancePreChargingOption setAutoRenewTime(Integer autoRenewTime) {
        this.autoRenewTime = autoRenewTime;
        return this;
    }

    public Integer getAutoRenewTime() {
        return this.autoRenewTime;
    }

    @Override
    public String toString() {
        return "InstancePreChargingOption{" + "purchaseTime=" + purchaseTime + "\n" + "purchaseTimeUnit=" + purchaseTimeUnit + "\n" + "autoRenew=" + autoRenew + "\n"
                + "autoRenewTimeUnit=" + autoRenewTimeUnit + "\n" + "autoRenewTime=" + autoRenewTime + "\n" + "}";
    }

}