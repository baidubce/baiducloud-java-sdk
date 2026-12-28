package com.baidubce.cce.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SubscriptionConfig {
    /**
     * 必填。是否开启报告订阅
     */
    private Boolean isSubscriptionEnabled;

    /**
     * 必填。报告发送频率
     */
    private String subscriptionFrequency;

    /**
     * 必填。接收方式列表，每个元素为 [发送方式, 发送地址, 描述] 三元组，如 ["email", "123@baidu.com", "这是描述"]
     */
    private List<List<String>> receiveMethod;

    public SubscriptionConfig setIsSubscriptionEnabled(Boolean isSubscriptionEnabled) {
        this.isSubscriptionEnabled = isSubscriptionEnabled;
        return this;
    }

    public Boolean getIsSubscriptionEnabled() {
        return this.isSubscriptionEnabled;
    }

    public SubscriptionConfig setSubscriptionFrequency(String subscriptionFrequency) {
        this.subscriptionFrequency = subscriptionFrequency;
        return this;
    }

    public String getSubscriptionFrequency() {
        return this.subscriptionFrequency;
    }

    public SubscriptionConfig setReceiveMethod(List<List<String>> receiveMethod) {
        this.receiveMethod = receiveMethod;
        return this;
    }

    public List<List<String>> getReceiveMethod() {
        return this.receiveMethod;
    }

    @Override
    public String toString() {
        return "SubscriptionConfig{" + "isSubscriptionEnabled=" + isSubscriptionEnabled + "\n" + "subscriptionFrequency=" + subscriptionFrequency + "\n" + "receiveMethod="
                + receiveMethod + "\n" + "}";
    }

}