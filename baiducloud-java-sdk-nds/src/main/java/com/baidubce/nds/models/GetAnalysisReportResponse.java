package com.baidubce.nds.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetAnalysisReportResponse extends BaseBceResponse {

    /**
    * 分析报告ID
    */
    private String reportId;

    /**
    * 关联的路径ID
    */
    private String pathId;

    /**
    * 分析状态，取值：Init（初始化）、Running（分析中）、Finish（已完成）
    */
    private String status;

    /**
    * 分析结果，取值：Reachable（可达）、Unreachable（不可达）、Unknown（未知）
    */
    private String reachability;

    /**
    * 路径分析报告的详细信息，包含路径分析的详细结果和诊断信息。
    */
    private List<Node> reportDetails;

    /**
    * 网络路径的详细信息，包含源和目标的相关信息，如 ID、类型、IP 地址、端口和协议等
    */
    private String pathDetails;

    /**
    * 创建时间，UTC格式
    */
    private String createTime;

    public String getReportId() {
        return reportId;
    }

    public GetAnalysisReportResponse setReportId(String reportId) {
        this.reportId = reportId;
        return this;
    }

    public String getPathId() {
        return pathId;
    }

    public GetAnalysisReportResponse setPathId(String pathId) {
        this.pathId = pathId;
        return this;
    }

    public String getStatus() {
        return status;
    }

    public GetAnalysisReportResponse setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getReachability() {
        return reachability;
    }

    public GetAnalysisReportResponse setReachability(String reachability) {
        this.reachability = reachability;
        return this;
    }

    public List<Node> getReportDetails() {
        return reportDetails;
    }

    public GetAnalysisReportResponse setReportDetails(List<Node> reportDetails) {
        this.reportDetails = reportDetails;
        return this;
    }

    public String getPathDetails() {
        return pathDetails;
    }

    public GetAnalysisReportResponse setPathDetails(String pathDetails) {
        this.pathDetails = pathDetails;
        return this;
    }

    public String getCreateTime() {
        return createTime;
    }

    public GetAnalysisReportResponse setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }

    @Override
    public String toString() {
        return "GetAnalysisReportResponse{" + "reportId=" + reportId + "\n" + "pathId=" + pathId + "\n" + "status=" + status + "\n" + "reachability=" + reachability + "\n"
                + "reportDetails=" + reportDetails + "\n" + "pathDetails=" + pathDetails + "\n" + "createTime=" + createTime + "\n" + "}";
    }

}
