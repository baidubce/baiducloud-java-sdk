package com.baidubce.agentworks.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Limits {
    /**
     * 会话总 TTL，从创建时计算。支持 30m、2h、90s 或裸秒数；声明值须落在单轮上限与会话 TTL 上限之间。
     */
    private String maxLifetime;

    /**
     * 空闲超时，从最后活跃时间起算，活跃即重置。格式同 maxLifetime；传 -1 表示永不空闲到期。开启暂停恢复时到期暂停，未开启时到期结束会话。
     */
    private String idleTimeout;

    /**
     * 单会话最大轮数。
     */
    private Integer maxTurns;

    public Limits setMaxLifetime(String maxLifetime) {
        this.maxLifetime = maxLifetime;
        return this;
    }

    public String getMaxLifetime() {
        return this.maxLifetime;
    }

    public Limits setIdleTimeout(String idleTimeout) {
        this.idleTimeout = idleTimeout;
        return this;
    }

    public String getIdleTimeout() {
        return this.idleTimeout;
    }

    public Limits setMaxTurns(Integer maxTurns) {
        this.maxTurns = maxTurns;
        return this;
    }

    public Integer getMaxTurns() {
        return this.maxTurns;
    }

    @Override
    public String toString() {
        return "Limits{" + "maxLifetime=" + maxLifetime + "\n" + "idleTimeout=" + idleTimeout + "\n" + "maxTurns=" + maxTurns + "\n" + "}";
    }

}