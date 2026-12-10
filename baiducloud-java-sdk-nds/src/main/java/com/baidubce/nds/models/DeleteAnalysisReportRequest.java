package com.baidubce.nds.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteAnalysisReportRequest extends BaseBceRequest {

    /**
    * reportId
    */
    @JsonIgnore
    private String reportId;

    /**
    * clientToken
    */
    @JsonIgnore
    private String clientToken;

    public String getReportId() {
        return reportId;
    }

    public DeleteAnalysisReportRequest setReportId(String reportId) {
        this.reportId = reportId;
        return this;
    }

    public String getClientToken() {
        return clientToken;
    }

    public DeleteAnalysisReportRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }

}
