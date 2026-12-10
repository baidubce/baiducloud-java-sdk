package com.baidubce.nds.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateDiagnoseResponse extends BaseBceResponse {

    /**
    * 创建的诊断实例ID
    */
    private String diagnosisInstanceId;

    public String getDiagnosisInstanceId() {
        return diagnosisInstanceId;
    }

    public CreateDiagnoseResponse setDiagnosisInstanceId(String diagnosisInstanceId) {
        this.diagnosisInstanceId = diagnosisInstanceId;
        return this;
    }

    @Override
    public String toString() {
        return "CreateDiagnoseResponse{" + "diagnosisInstanceId=" + diagnosisInstanceId + "\n" + "}";
    }

}
