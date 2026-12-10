package com.baidubce.nds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetDiagnosisDetailRequest extends BaseBceRequest {

    /**
    * diagnosisInstanceId
    */
    @JsonIgnore
    private String diagnosisInstanceId;

    public String getDiagnosisInstanceId() {
        return diagnosisInstanceId;
    }

    public GetDiagnosisDetailRequest setDiagnosisInstanceId(String diagnosisInstanceId) {
        this.diagnosisInstanceId = diagnosisInstanceId;
        return this;
    }

}
