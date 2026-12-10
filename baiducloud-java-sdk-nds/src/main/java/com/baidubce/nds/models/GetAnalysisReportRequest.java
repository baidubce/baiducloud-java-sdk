package com.baidubce.nds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetAnalysisReportRequest extends BaseBceRequest {

    /**
    * reportId
    */
    @JsonIgnore
    private String reportId;

    public String getReportId() {
        return reportId;
    }

    public GetAnalysisReportRequest setReportId(String reportId) {
        this.reportId = reportId;
        return this;
    }

}
