package com.baidubce.nds.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class StartAnalysisResponse extends BaseBceResponse {

    /**
    * 分析报告ID
    */
    private String reportId;

    public String getReportId() {
        return reportId;
    }

    public StartAnalysisResponse setReportId(String reportId) {
        this.reportId = reportId;
        return this;
    }

    @Override
    public String toString() {
        return "StartAnalysisResponse{" + "reportId=" + reportId + "\n" + "}";
    }

}
