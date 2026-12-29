package com.baidubce.cce.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Step {
    /**
     * 步骤名称
     */
    private String stepName;

    /**
     * 步骤状态，可选 [ todo, doing, paused, done, failed]
     */
    private String stepStatus;

    /**
     * 是否准备就绪
     */
    private Boolean ready;

    /**
     * 步骤开始时间
     */
    private String startTime;

    /**
     * 步骤结束时间
     */
    private String finishedTime;

    /**
     * 步骤花费时间
     */
    private Integer costSeconds;

    /**
     * 重试次数
     */
    private Integer retryCount;

    /**
     * 
     */
    private Object errInfo;

    /**
     * errorInfo
     */
    private ReconcileResponse errorInfo;

    public Step setStepName(String stepName) {
        this.stepName = stepName;
        return this;
    }

    public String getStepName() {
        return this.stepName;
    }

    public Step setStepStatus(String stepStatus) {
        this.stepStatus = stepStatus;
        return this;
    }

    public String getStepStatus() {
        return this.stepStatus;
    }

    public Step setReady(Boolean ready) {
        this.ready = ready;
        return this;
    }

    public Boolean getReady() {
        return this.ready;
    }

    public Step setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public Step setFinishedTime(String finishedTime) {
        this.finishedTime = finishedTime;
        return this;
    }

    public String getFinishedTime() {
        return this.finishedTime;
    }

    public Step setCostSeconds(Integer costSeconds) {
        this.costSeconds = costSeconds;
        return this;
    }

    public Integer getCostSeconds() {
        return this.costSeconds;
    }

    public Step setRetryCount(Integer retryCount) {
        this.retryCount = retryCount;
        return this;
    }

    public Integer getRetryCount() {
        return this.retryCount;
    }

    public Step setErrInfo(Object errInfo) {
        this.errInfo = errInfo;
        return this;
    }

    public Object getErrInfo() {
        return this.errInfo;
    }

    public Step setErrorInfo(ReconcileResponse errorInfo) {
        this.errorInfo = errorInfo;
        return this;
    }

    public ReconcileResponse getErrorInfo() {
        return this.errorInfo;
    }

    @Override
    public String toString() {
        return "Step{" + "stepName=" + stepName + "\n" + "stepStatus=" + stepStatus + "\n" + "ready=" + ready + "\n" + "startTime=" + startTime + "\n" + "finishedTime="
                + finishedTime + "\n" + "costSeconds=" + costSeconds + "\n" + "retryCount=" + retryCount + "\n" + "errInfo=" + errInfo + "\n" + "errorInfo=" + errorInfo + "\n"
                + "}";
    }

}