package com.baidubce.cloudflow.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PerformanceSetting {
    /**
     * 时段开始时间，格式 HH:MM
     */
    private String startTime;

    /**
     * 时段结束时间，格式 HH:MM
     */
    private String endTime;

    /**
     * 该时段QPS限制
     */
    private Integer qps;

    /**
     * 该时段带宽限制（MB/s）
     */
    private Integer bandWidthInMb;

    public PerformanceSetting setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public PerformanceSetting setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public PerformanceSetting setQps(Integer qps) {
        this.qps = qps;
        return this;
    }

    public Integer getQps() {
        return this.qps;
    }

    public PerformanceSetting setBandWidthInMb(Integer bandWidthInMb) {
        this.bandWidthInMb = bandWidthInMb;
        return this;
    }

    public Integer getBandWidthInMb() {
        return this.bandWidthInMb;
    }

    @Override
    public String toString() {
        return "PerformanceSetting{" + "startTime=" + startTime + "\n" + "endTime=" + endTime + "\n" + "qps=" + qps + "\n" + "bandWidthInMb=" + bandWidthInMb + "\n" + "}";
    }

}