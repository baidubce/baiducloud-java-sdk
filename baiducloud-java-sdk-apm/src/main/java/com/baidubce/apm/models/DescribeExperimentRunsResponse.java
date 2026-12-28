package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeExperimentRunsResponse extends BaseBceResponse {

    /**
    * 请求是否成功。
    */
    private Boolean success;

    /**
    * 业务状态码。成功时为 OK。
    */
    private String code;

    /**
    * 错误说明，成功时可省略。
    */
    private String message;

    /**
    * 失败时返回的请求 ID。
    */
    private String requestId;

    /**
    * 实验记录列表。
    */
    private List<ExperimentRun> experimentRuns;

    /**
    * 页码，从1开始计数。
    */
    private Integer pageNo;

    /**
    * 每页数量。
    */
    private Integer pageSize;

    /**
    * 总数量。
    */
    private Integer totalCount;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeExperimentRunsResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeExperimentRunsResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeExperimentRunsResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeExperimentRunsResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public List<ExperimentRun> getExperimentRuns() {
        return experimentRuns;
    }

    public DescribeExperimentRunsResponse setExperimentRuns(List<ExperimentRun> experimentRuns) {
        this.experimentRuns = experimentRuns;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public DescribeExperimentRunsResponse setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeExperimentRunsResponse setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public DescribeExperimentRunsResponse setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeExperimentRunsResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n"
                + "experimentRuns=" + experimentRuns + "\n" + "pageNo=" + pageNo + "\n" + "pageSize=" + pageSize + "\n" + "totalCount=" + totalCount + "\n" + "}";
    }

}
