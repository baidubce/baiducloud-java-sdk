package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvalRunStrategy {
    /**
     * 运行模式，必填。CONTINUOUS 表示持续评估，BACKFILL 表示历史回溯。
     */
    private String mode;

    /**
     * 必填，取值(0, 1]，1表示全量。0会被拒绝。
     */
    private Double sampleRate;

    /**
     * 选填，总采样条数。CONTINUOUS取值[0, 1000000]，BACKFILL取值[0, 10000]。不传或0不限制。
     */
    private Integer totalSampleCount;

    /**
     * CONTINUOUS选填，单周期最大采样条数，取值[0, 10000]，不传或0不限制。
     */
    private Integer sampleCount;

    /**
     * CONTINUOUS必填，取值[10, 86400]。
     */
    private Integer samplePeriodSeconds;

    /**
     * 回溯开始时间，使用 UTC 时间。BACKFILL 模式需成对提供，数据集来源可同时省略，CONTINUOUS 模式请省略。
     */
    private String beginTimestamp;

    /**
     * 回溯结束时间，使用 UTC 时间。BACKFILL 模式需成对提供，数据集来源可同时省略，CONTINUOUS 模式请省略。
     */
    private String endTimestamp;

    public EvalRunStrategy setMode(String mode) {
        this.mode = mode;
        return this;
    }

    public String getMode() {
        return this.mode;
    }

    public EvalRunStrategy setSampleRate(Double sampleRate) {
        this.sampleRate = sampleRate;
        return this;
    }

    public Double getSampleRate() {
        return this.sampleRate;
    }

    public EvalRunStrategy setTotalSampleCount(Integer totalSampleCount) {
        this.totalSampleCount = totalSampleCount;
        return this;
    }

    public Integer getTotalSampleCount() {
        return this.totalSampleCount;
    }

    public EvalRunStrategy setSampleCount(Integer sampleCount) {
        this.sampleCount = sampleCount;
        return this;
    }

    public Integer getSampleCount() {
        return this.sampleCount;
    }

    public EvalRunStrategy setSamplePeriodSeconds(Integer samplePeriodSeconds) {
        this.samplePeriodSeconds = samplePeriodSeconds;
        return this;
    }

    public Integer getSamplePeriodSeconds() {
        return this.samplePeriodSeconds;
    }

    public EvalRunStrategy setBeginTimestamp(String beginTimestamp) {
        this.beginTimestamp = beginTimestamp;
        return this;
    }

    public String getBeginTimestamp() {
        return this.beginTimestamp;
    }

    public EvalRunStrategy setEndTimestamp(String endTimestamp) {
        this.endTimestamp = endTimestamp;
        return this;
    }

    public String getEndTimestamp() {
        return this.endTimestamp;
    }

    @Override
    public String toString() {
        return "EvalRunStrategy{" + "mode=" + mode + "\n" + "sampleRate=" + sampleRate + "\n" + "totalSampleCount=" + totalSampleCount + "\n" + "sampleCount=" + sampleCount + "\n"
                + "samplePeriodSeconds=" + samplePeriodSeconds + "\n" + "beginTimestamp=" + beginTimestamp + "\n" + "endTimestamp=" + endTimestamp + "\n" + "}";
    }

}