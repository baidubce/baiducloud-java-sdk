package com.baidubce.rocketmq.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Billing {
    /**
     * 预付费时长。
     */
    private Integer timeLength;

    /**
     * 时长单位。
     */
    private String timeUnit;

    /**
     * 是否自动续费。
     */
    private Boolean autoRenewEnabled;

    /**
     * 自动续费时长。
     */
    private Integer autoRenewTimeLength;

    /**
     * 自动续费时长单位。
     */
    private String autoRenewTimeUnit;

    /**
     * 代金券列表。
     */
    private List<String> couponIds;

    /**
     * 是否自动扣费。
     */
    private Boolean isAutoPay;

    public Billing setTimeLength(Integer timeLength) {
        this.timeLength = timeLength;
        return this;
    }

    public Integer getTimeLength() {
        return this.timeLength;
    }

    public Billing setTimeUnit(String timeUnit) {
        this.timeUnit = timeUnit;
        return this;
    }

    public String getTimeUnit() {
        return this.timeUnit;
    }

    public Billing setAutoRenewEnabled(Boolean autoRenewEnabled) {
        this.autoRenewEnabled = autoRenewEnabled;
        return this;
    }

    public Boolean getAutoRenewEnabled() {
        return this.autoRenewEnabled;
    }

    public Billing setAutoRenewTimeLength(Integer autoRenewTimeLength) {
        this.autoRenewTimeLength = autoRenewTimeLength;
        return this;
    }

    public Integer getAutoRenewTimeLength() {
        return this.autoRenewTimeLength;
    }

    public Billing setAutoRenewTimeUnit(String autoRenewTimeUnit) {
        this.autoRenewTimeUnit = autoRenewTimeUnit;
        return this;
    }

    public String getAutoRenewTimeUnit() {
        return this.autoRenewTimeUnit;
    }

    public Billing setCouponIds(List<String> couponIds) {
        this.couponIds = couponIds;
        return this;
    }

    public List<String> getCouponIds() {
        return this.couponIds;
    }

    public Billing setIsAutoPay(Boolean isAutoPay) {
        this.isAutoPay = isAutoPay;
        return this;
    }

    public Boolean getIsAutoPay() {
        return this.isAutoPay;
    }

    @Override
    public String toString() {
        return "Billing{" + "timeLength=" + timeLength + "\n" + "timeUnit=" + timeUnit + "\n" + "autoRenewEnabled=" + autoRenewEnabled + "\n" + "autoRenewTimeLength="
                + autoRenewTimeLength + "\n" + "autoRenewTimeUnit=" + autoRenewTimeUnit + "\n" + "couponIds=" + couponIds + "\n" + "isAutoPay=" + isAutoPay + "\n" + "}";
    }

}