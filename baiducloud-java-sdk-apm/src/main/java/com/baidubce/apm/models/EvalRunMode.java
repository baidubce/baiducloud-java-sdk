package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvalRunMode {
    /**
     * 运行模式，可选项为 CONTINUOUS - 持续评估 BACKFILL - 评估历史数据。
     */
    private String mode;

    /**
     * 运行开始时间，UTC时间。
     */
    private String beginTimestamp;

    /**
     * 运行结束时间，UTC时间，未结束时不返回。
     */
    private String endTimestamp;

    /**
     * 采样率，取值(0, 1]。
     */
    private Double sampleRate;

    /**
     * 总采样条数，0表示不限制。
     */
    private Integer totalSampleCount;

    /**
     * 单周期最大采样条数，0表示不限制，仅CONTINUOUS返回。
     */
    private Integer sampleCount;

    /**
     * 采样周期，单位为秒，仅CONTINUOUS返回。
     */
    private Integer samplePeriodSeconds;

    public EvalRunMode setMode(String mode) {
        this.mode = mode;
        return this;
    }

    public String getMode() {
        return this.mode;
    }

    public EvalRunMode setBeginTimestamp(String beginTimestamp) {
        this.beginTimestamp = beginTimestamp;
        return this;
    }

    public String getBeginTimestamp() {
        return this.beginTimestamp;
    }

    public EvalRunMode setEndTimestamp(String endTimestamp) {
        this.endTimestamp = endTimestamp;
        return this;
    }

    public String getEndTimestamp() {
        return this.endTimestamp;
    }

    public EvalRunMode setSampleRate(Double sampleRate) {
        this.sampleRate = sampleRate;
        return this;
    }

    public Double getSampleRate() {
        return this.sampleRate;
    }

    public EvalRunMode setTotalSampleCount(Integer totalSampleCount) {
        this.totalSampleCount = totalSampleCount;
        return this;
    }

    public Integer getTotalSampleCount() {
        return this.totalSampleCount;
    }

    public EvalRunMode setSampleCount(Integer sampleCount) {
        this.sampleCount = sampleCount;
        return this;
    }

    public Integer getSampleCount() {
        return this.sampleCount;
    }

    public EvalRunMode setSamplePeriodSeconds(Integer samplePeriodSeconds) {
        this.samplePeriodSeconds = samplePeriodSeconds;
        return this;
    }

    public Integer getSamplePeriodSeconds() {
        return this.samplePeriodSeconds;
    }

    @Override
    public String toString() {
        return "EvalRunMode{" + "mode=" + mode + "\n" + "beginTimestamp=" + beginTimestamp + "\n" + "endTimestamp=" + endTimestamp + "\n" + "sampleRate=" + sampleRate + "\n"
                + "totalSampleCount=" + totalSampleCount + "\n" + "sampleCount=" + sampleCount + "\n" + "samplePeriodSeconds=" + samplePeriodSeconds + "\n" + "}";
    }

}