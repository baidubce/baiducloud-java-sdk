package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ServiceBriefStat {
    /**
     * 服务状态，1:部署中 2:运行中 3:未运行 4:异常
     */
    private Integer status;

    /**
     * 可用实例数
     */
    private Integer availableIns;

    /**
     * 总实例数
     */
    private Integer totalIns;

    /**
     * 是否存在坏卡风险，仅为true时返回
     */
    private Boolean hazard;

    /**
     * 异常信息（如果有）
     */
    private String reason;

    public ServiceBriefStat setStatus(Integer status) {
        this.status = status;
        return this;
    }

    public Integer getStatus() {
        return this.status;
    }

    public ServiceBriefStat setAvailableIns(Integer availableIns) {
        this.availableIns = availableIns;
        return this;
    }

    public Integer getAvailableIns() {
        return this.availableIns;
    }

    public ServiceBriefStat setTotalIns(Integer totalIns) {
        this.totalIns = totalIns;
        return this;
    }

    public Integer getTotalIns() {
        return this.totalIns;
    }

    public ServiceBriefStat setHazard(Boolean hazard) {
        this.hazard = hazard;
        return this;
    }

    public Boolean getHazard() {
        return this.hazard;
    }

    public ServiceBriefStat setReason(String reason) {
        this.reason = reason;
        return this;
    }

    public String getReason() {
        return this.reason;
    }

    @Override
    public String toString() {
        return "ServiceBriefStat{" + "status=" + status + "\n" + "availableIns=" + availableIns + "\n" + "totalIns=" + totalIns + "\n" + "hazard=" + hazard + "\n" + "reason="
                + reason + "\n" + "}";
    }

}