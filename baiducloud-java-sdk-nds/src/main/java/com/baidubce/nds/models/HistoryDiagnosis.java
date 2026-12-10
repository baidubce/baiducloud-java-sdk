package com.baidubce.nds.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class HistoryDiagnosis {
    /**
     * 诊断记录ID
     */
    private String diagnosisInstanceId;

    /**
     * 诊断状态，取值范围：diagnosing（诊断中）、diagnosisSucceeded（诊断完成）、diagnosisFailed（诊断失败）
     */
    private String diagnosisInstanceStatus;

    /**
     * 诊断结果，取值范围：normal（正常）、warning（告警）、critical（严重）
     */
    private String diagnosisInstanceResult;

    /**
     * 诊断时间，UTC格式，如2025-02-03T10:00:00Z
     */
    private String diagnosisTime;

    public HistoryDiagnosis setDiagnosisInstanceId(String diagnosisInstanceId) {
        this.diagnosisInstanceId = diagnosisInstanceId;
        return this;
    }

    public String getDiagnosisInstanceId() {
        return this.diagnosisInstanceId;
    }

    public HistoryDiagnosis setDiagnosisInstanceStatus(String diagnosisInstanceStatus) {
        this.diagnosisInstanceStatus = diagnosisInstanceStatus;
        return this;
    }

    public String getDiagnosisInstanceStatus() {
        return this.diagnosisInstanceStatus;
    }

    public HistoryDiagnosis setDiagnosisInstanceResult(String diagnosisInstanceResult) {
        this.diagnosisInstanceResult = diagnosisInstanceResult;
        return this;
    }

    public String getDiagnosisInstanceResult() {
        return this.diagnosisInstanceResult;
    }

    public HistoryDiagnosis setDiagnosisTime(String diagnosisTime) {
        this.diagnosisTime = diagnosisTime;
        return this;
    }

    public String getDiagnosisTime() {
        return this.diagnosisTime;
    }

    @Override
    public String toString() {
        return "HistoryDiagnosis{" + "diagnosisInstanceId=" + diagnosisInstanceId + "\n" + "diagnosisInstanceStatus=" + diagnosisInstanceStatus + "\n" + "diagnosisInstanceResult="
                + diagnosisInstanceResult + "\n" + "diagnosisTime=" + diagnosisTime + "\n" + "}";
    }

}