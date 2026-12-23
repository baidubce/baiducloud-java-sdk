package com.baidubce.rabbitmq.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class BillingInfo {
    /**
     * 付费方式，`Postpaid` 表示后付费，`Prepaid` 表示预付费。
     */
    private String payment;

    /**
     * 预付费购买时长。后付费订单可返回 `0`，无对应订单信息时省略。
     */
    private Integer timeLength;

    /**
     * 购买时长单位。预付费返回大写的 `MONTH`（月）或 `YEAR`（年）。后付费订单可返回空字符串，无对应订单信息时省略。
     */
    private String timeUnit;

    /**
     * 集群到期时间，使用 UTC 时间。没有到期时间时省略。
     */
    private String expireTime;

    /**
     * 是否启用自动续费。仅在运行中的预付费集群有续费信息时返回。
     */
    private Boolean autoRenewEnabled;

    /**
     * 每次自动续费的时长，未设置时省略。
     */
    private Integer autoRenewTimeLength;

    /**
     * 自动续费时长的单位，取值为 `MONTH` 或 `YEAR`，未设置时省略。
     */
    private String autoRenewTimeUnit;

    public BillingInfo setPayment(String payment) {
        this.payment = payment;
        return this;
    }

    public String getPayment() {
        return this.payment;
    }

    public BillingInfo setTimeLength(Integer timeLength) {
        this.timeLength = timeLength;
        return this;
    }

    public Integer getTimeLength() {
        return this.timeLength;
    }

    public BillingInfo setTimeUnit(String timeUnit) {
        this.timeUnit = timeUnit;
        return this;
    }

    public String getTimeUnit() {
        return this.timeUnit;
    }

    public BillingInfo setExpireTime(String expireTime) {
        this.expireTime = expireTime;
        return this;
    }

    public String getExpireTime() {
        return this.expireTime;
    }

    public BillingInfo setAutoRenewEnabled(Boolean autoRenewEnabled) {
        this.autoRenewEnabled = autoRenewEnabled;
        return this;
    }

    public Boolean getAutoRenewEnabled() {
        return this.autoRenewEnabled;
    }

    public BillingInfo setAutoRenewTimeLength(Integer autoRenewTimeLength) {
        this.autoRenewTimeLength = autoRenewTimeLength;
        return this;
    }

    public Integer getAutoRenewTimeLength() {
        return this.autoRenewTimeLength;
    }

    public BillingInfo setAutoRenewTimeUnit(String autoRenewTimeUnit) {
        this.autoRenewTimeUnit = autoRenewTimeUnit;
        return this;
    }

    public String getAutoRenewTimeUnit() {
        return this.autoRenewTimeUnit;
    }

    @Override
    public String toString() {
        return "BillingInfo{" + "payment=" + payment + "\n" + "timeLength=" + timeLength + "\n" + "timeUnit=" + timeUnit + "\n" + "expireTime=" + expireTime + "\n"
                + "autoRenewEnabled=" + autoRenewEnabled + "\n" + "autoRenewTimeLength=" + autoRenewTimeLength + "\n" + "autoRenewTimeUnit=" + autoRenewTimeUnit + "\n" + "}";
    }

}