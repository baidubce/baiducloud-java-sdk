package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProbeConf {
    /**
     * 必填。初始化检查延时，大于等于0
     */
    private Integer initialDelaySeconds;

    /**
     * 必填。检查超时时长，大于等于1
     */
    private Integer timeoutSeconds;

    /**
     * 必填。轮询检查时间间隔，大于等于1
     */
    private Integer periodSeconds;

    /**
     * 必填。连接成功次数阈值,超过该值可被认为成功，大于等于1,livenessProbe和startupProbe必须是1
     */
    private Integer successThreshold;

    /**
     * 必填。连接失败次数阈值,超过该值可被认为失败，大于等于1
     */
    private Integer failureThreshold;

    /**
     * handler
     */
    private ProbeHandlerConf handler;

    public ProbeConf setInitialDelaySeconds(Integer initialDelaySeconds) {
        this.initialDelaySeconds = initialDelaySeconds;
        return this;
    }

    public Integer getInitialDelaySeconds() {
        return this.initialDelaySeconds;
    }

    public ProbeConf setTimeoutSeconds(Integer timeoutSeconds) {
        this.timeoutSeconds = timeoutSeconds;
        return this;
    }

    public Integer getTimeoutSeconds() {
        return this.timeoutSeconds;
    }

    public ProbeConf setPeriodSeconds(Integer periodSeconds) {
        this.periodSeconds = periodSeconds;
        return this;
    }

    public Integer getPeriodSeconds() {
        return this.periodSeconds;
    }

    public ProbeConf setSuccessThreshold(Integer successThreshold) {
        this.successThreshold = successThreshold;
        return this;
    }

    public Integer getSuccessThreshold() {
        return this.successThreshold;
    }

    public ProbeConf setFailureThreshold(Integer failureThreshold) {
        this.failureThreshold = failureThreshold;
        return this;
    }

    public Integer getFailureThreshold() {
        return this.failureThreshold;
    }

    public ProbeConf setHandler(ProbeHandlerConf handler) {
        this.handler = handler;
        return this;
    }

    public ProbeHandlerConf getHandler() {
        return this.handler;
    }

    @Override
    public String toString() {
        return "ProbeConf{" + "initialDelaySeconds=" + initialDelaySeconds + "\n" + "timeoutSeconds=" + timeoutSeconds + "\n" + "periodSeconds=" + periodSeconds + "\n"
                + "successThreshold=" + successThreshold + "\n" + "failureThreshold=" + failureThreshold + "\n" + "handler=" + handler + "\n" + "}";
    }

}