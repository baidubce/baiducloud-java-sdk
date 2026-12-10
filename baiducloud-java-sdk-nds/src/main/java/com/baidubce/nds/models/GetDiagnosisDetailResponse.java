package com.baidubce.nds.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetDiagnosisDetailResponse extends BaseBceResponse {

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
    private List<DiagnosisCategoryItem> diagnosisCategoryItems;

    public String getResourceInstanceId() {
        return resourceInstanceId;
    }

    public GetDiagnosisDetailResponse setResourceInstanceId(String resourceInstanceId) {
        this.resourceInstanceId = resourceInstanceId;
        return this;
    }

    public String getDiagnosisInstanceId() {
        return diagnosisInstanceId;
    }

    public GetDiagnosisDetailResponse setDiagnosisInstanceId(String diagnosisInstanceId) {
        this.diagnosisInstanceId = diagnosisInstanceId;
        return this;
    }

    public String getDiagnosisTime() {
        return diagnosisTime;
    }

    public GetDiagnosisDetailResponse setDiagnosisTime(String diagnosisTime) {
        this.diagnosisTime = diagnosisTime;
        return this;
    }

    public String getDiagnosisInstanceResult() {
        return diagnosisInstanceResult;
    }

    public GetDiagnosisDetailResponse setDiagnosisInstanceResult(String diagnosisInstanceResult) {
        this.diagnosisInstanceResult = diagnosisInstanceResult;
        return this;
    }

    public List<DiagnosisCategoryItem> getDiagnosisCategoryItems() {
        return diagnosisCategoryItems;
    }

    public GetDiagnosisDetailResponse setDiagnosisCategoryItems(List<DiagnosisCategoryItem> diagnosisCategoryItems) {
        this.diagnosisCategoryItems = diagnosisCategoryItems;
        return this;
    }

    @Override
    public String toString() {
        return "GetDiagnosisDetailResponse{" + "resourceInstanceId=" + resourceInstanceId + "\n" + "diagnosisInstanceId=" + diagnosisInstanceId + "\n" + "diagnosisTime="
                + diagnosisTime + "\n" + "diagnosisInstanceResult=" + diagnosisInstanceResult + "\n" + "diagnosisCategoryItems=" + diagnosisCategoryItems + "\n" + "}";
    }

}
