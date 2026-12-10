package com.baidubce.nds.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DiagnosisCategoryItem {
    /**
     * 实例ID
     */
    private String resourceInstanceId;

    /**
     * 诊断记录ID
     */
    private String diagnosisInstanceId;

    /**
     * 诊断时间，UTC格式，如2025-02-03T10:00:00Z
     */
    private String diagnosisTime;

    /**
     * 诊断结果，取值范围：normal（正常）、warning（告警）、critical（严重）
     */
    private String diagnosisInstanceResult;

    /**
     * 诊断项分类列表
     */
    private List<DiagnosisItem> diagnosisCategoryItems;

    public DiagnosisCategoryItem setResourceInstanceId(String resourceInstanceId) {
        this.resourceInstanceId = resourceInstanceId;
        return this;
    }

    public String getResourceInstanceId() {
        return this.resourceInstanceId;
    }

    public DiagnosisCategoryItem setDiagnosisInstanceId(String diagnosisInstanceId) {
        this.diagnosisInstanceId = diagnosisInstanceId;
        return this;
    }

    public String getDiagnosisInstanceId() {
        return this.diagnosisInstanceId;
    }

    public DiagnosisCategoryItem setDiagnosisTime(String diagnosisTime) {
        this.diagnosisTime = diagnosisTime;
        return this;
    }

    public String getDiagnosisTime() {
        return this.diagnosisTime;
    }

    public DiagnosisCategoryItem setDiagnosisInstanceResult(String diagnosisInstanceResult) {
        this.diagnosisInstanceResult = diagnosisInstanceResult;
        return this;
    }

    public String getDiagnosisInstanceResult() {
        return this.diagnosisInstanceResult;
    }

    public DiagnosisCategoryItem setDiagnosisCategoryItems(List<DiagnosisItem> diagnosisCategoryItems) {
        this.diagnosisCategoryItems = diagnosisCategoryItems;
        return this;
    }

    public List<DiagnosisItem> getDiagnosisCategoryItems() {
        return this.diagnosisCategoryItems;
    }

    @Override
    public String toString() {
        return "DiagnosisCategoryItem{" + "resourceInstanceId=" + resourceInstanceId + "\n" + "diagnosisInstanceId=" + diagnosisInstanceId + "\n" + "diagnosisTime="
                + diagnosisTime + "\n" + "diagnosisInstanceResult=" + diagnosisInstanceResult + "\n" + "diagnosisCategoryItems=" + diagnosisCategoryItems + "\n" + "}";
    }

}