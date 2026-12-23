package com.baidubce.rabbitmq.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Billing {
    /**
     * 必填。付费方式，区分大小写。`Postpaid` 表示后付费，`Prepaid` 表示预付费。
     */
    private String payment;

    /**
     * 购买时长。`payment` 为 `Prepaid` 时必填。按月可选 1～12、24 或 36 个月，按年可选 1～3 年。
     */
    private Integer timeLength;

    /**
     * 购买时长单位。`payment` 为 `Prepaid` 时必填。`month` 表示月，`year` 表示年。
     */
    private String timeUnit;

    /**
     * 可选。是否开启自动续费，仅预付费生效，默认值为 `false`。
     */
    private Boolean autoRenewEnabled;

    /**
     * 每次自动续费的时长。`payment` 为 `Prepaid` 且 `autoRenewEnabled` 为 `true` 时必填，取值范围与 `timeLength` 相同。
     */
    private Integer autoRenewTimeLength;

    /**
     * 自动续费周期单位。`payment` 为 `Prepaid` 且 `autoRenewEnabled` 为 `true` 时必填。可选 `month` 或 `year`。
     */
    private String autoRenewTimeUnit;

    /**
     * 可选。本次购买使用的代金券 ID 列表。
     */
    private List<String> couponIds;

    /**
     * 可选。是否自动支付本次预付费订单，默认值为 `false`。
     */
    private Boolean isAutoPay;

    public Billing setPayment(String payment) {
        this.payment = payment;
        return this;
    }

    public String getPayment() {
        return this.payment;
    }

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
        return "Billing{" + "payment=" + payment + "\n" + "timeLength=" + timeLength + "\n" + "timeUnit=" + timeUnit + "\n" + "autoRenewEnabled=" + autoRenewEnabled + "\n"
                + "autoRenewTimeLength=" + autoRenewTimeLength + "\n" + "autoRenewTimeUnit=" + autoRenewTimeUnit + "\n" + "couponIds=" + couponIds + "\n" + "isAutoPay="
                + isAutoPay + "\n" + "}";
    }

}