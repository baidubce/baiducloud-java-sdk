package com.baidubce.nds.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DiagnosisInstance {
    /**
     * 实例ID
     */
    private String resourceInstanceId;

    /**
     * 实例类型
     */
    private String resourceType;

    /**
     * 实例所属地域
     */
    private String resourceRegion;

    /**
     * 诊断任务描述信息
     */
    private String description;

    /**
     * 累计诊断次数
     */
    private Integer count;

    /**
     * 最近一次诊断任务状态，取值范围：diagnosing（诊断中）、diagnosisSucceeded（诊断完成）、diagnosisFailed（诊断失败）
     */
    private String diagnosisInstanceStatus;

    /**
     * 最近一次诊断时间，UTC格式，如2025-02-03T10:00:00Z
     */
    private String diagnosisTime;

    /**
     * 最近一次诊断结果，取值范围：normal（正常）、warning（告警）、critical（严重）
     */
    private String diagnosisInstanceResult;

    /**
     * 最近一次诊断记录ID
     */
    private String diagnosisInstanceId;

    /**
     * 实例是否已删除
     */
    private Boolean resourceDeleted;

    public DiagnosisInstance setResourceInstanceId(String resourceInstanceId) {
        this.resourceInstanceId = resourceInstanceId;
        return this;
    }

    public String getResourceInstanceId() {
        return this.resourceInstanceId;
    }

    public DiagnosisInstance setResourceType(String resourceType) {
        this.resourceType = resourceType;
        return this;
    }

    public String getResourceType() {
        return this.resourceType;
    }

    public DiagnosisInstance setResourceRegion(String resourceRegion) {
        this.resourceRegion = resourceRegion;
        return this;
    }

    public String getResourceRegion() {
        return this.resourceRegion;
    }

    public DiagnosisInstance setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public DiagnosisInstance setCount(Integer count) {
        this.count = count;
        return this;
    }

    public Integer getCount() {
        return this.count;
    }

    public DiagnosisInstance setDiagnosisInstanceStatus(String diagnosisInstanceStatus) {
        this.diagnosisInstanceStatus = diagnosisInstanceStatus;
        return this;
    }

    public String getDiagnosisInstanceStatus() {
        return this.diagnosisInstanceStatus;
    }

    public DiagnosisInstance setDiagnosisTime(String diagnosisTime) {
        this.diagnosisTime = diagnosisTime;
        return this;
    }

    public String getDiagnosisTime() {
        return this.diagnosisTime;
    }

    public DiagnosisInstance setDiagnosisInstanceResult(String diagnosisInstanceResult) {
        this.diagnosisInstanceResult = diagnosisInstanceResult;
        return this;
    }

    public String getDiagnosisInstanceResult() {
        return this.diagnosisInstanceResult;
    }

    public DiagnosisInstance setDiagnosisInstanceId(String diagnosisInstanceId) {
        this.diagnosisInstanceId = diagnosisInstanceId;
        return this;
    }

    public String getDiagnosisInstanceId() {
        return this.diagnosisInstanceId;
    }

    public DiagnosisInstance setResourceDeleted(Boolean resourceDeleted) {
        this.resourceDeleted = resourceDeleted;
        return this;
    }

    public Boolean getResourceDeleted() {
        return this.resourceDeleted;
    }

    @Override
    public String toString() {
        return "DiagnosisInstance{" + "resourceInstanceId=" + resourceInstanceId + "\n" + "resourceType=" + resourceType + "\n" + "resourceRegion=" + resourceRegion + "\n"
                + "description=" + description + "\n" + "count=" + count + "\n" + "diagnosisInstanceStatus=" + diagnosisInstanceStatus + "\n" + "diagnosisTime=" + diagnosisTime
                + "\n" + "diagnosisInstanceResult=" + diagnosisInstanceResult + "\n" + "diagnosisInstanceId=" + diagnosisInstanceId + "\n" + "resourceDeleted=" + resourceDeleted
                + "\n" + "}";
    }

}