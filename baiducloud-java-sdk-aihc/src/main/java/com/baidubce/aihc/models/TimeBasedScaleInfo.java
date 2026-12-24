package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class TimeBasedScaleInfo {
    /**
     * 必填。到达设定时间后的目标实例数
     */
    private Integer desiredReplicas;

    /**
     * 必填。周期类型：day（每天）、week（每周）、month（每月）、cron（cron表达式）
     */
    private String type;

    /**
     * type不为cron时填写。时，0～23
     */
    private Integer hour;

    /**
     * type不为cron时填写。分，0～59
     */
    private Integer minute;

    /**
     * type不为cron时填写。秒，0～59
     */
    private Integer second;

    /**
     * type为week时填写。星期，0～6
     */
    private Integer dayOfWeek;

    /**
     * type为month时填写。日期，1～31
     */
    private Integer dayOfMonth;

    /**
     * type为cron时必填。6段cron表达式：秒 分 时 日 月 周
     */
    private String cron;

    public TimeBasedScaleInfo setDesiredReplicas(Integer desiredReplicas) {
        this.desiredReplicas = desiredReplicas;
        return this;
    }

    public Integer getDesiredReplicas() {
        return this.desiredReplicas;
    }

    public TimeBasedScaleInfo setType(String type) {
        this.type = type;
        return this;
    }

    public String getType() {
        return this.type;
    }

    public TimeBasedScaleInfo setHour(Integer hour) {
        this.hour = hour;
        return this;
    }

    public Integer getHour() {
        return this.hour;
    }

    public TimeBasedScaleInfo setMinute(Integer minute) {
        this.minute = minute;
        return this;
    }

    public Integer getMinute() {
        return this.minute;
    }

    public TimeBasedScaleInfo setSecond(Integer second) {
        this.second = second;
        return this;
    }

    public Integer getSecond() {
        return this.second;
    }

    public TimeBasedScaleInfo setDayOfWeek(Integer dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
        return this;
    }

    public Integer getDayOfWeek() {
        return this.dayOfWeek;
    }

    public TimeBasedScaleInfo setDayOfMonth(Integer dayOfMonth) {
        this.dayOfMonth = dayOfMonth;
        return this;
    }

    public Integer getDayOfMonth() {
        return this.dayOfMonth;
    }

    public TimeBasedScaleInfo setCron(String cron) {
        this.cron = cron;
        return this;
    }

    public String getCron() {
        return this.cron;
    }

    @Override
    public String toString() {
        return "TimeBasedScaleInfo{" + "desiredReplicas=" + desiredReplicas + "\n" + "type=" + type + "\n" + "hour=" + hour + "\n" + "minute=" + minute + "\n" + "second=" + second
                + "\n" + "dayOfWeek=" + dayOfWeek + "\n" + "dayOfMonth=" + dayOfMonth + "\n" + "cron=" + cron + "\n" + "}";
    }

}