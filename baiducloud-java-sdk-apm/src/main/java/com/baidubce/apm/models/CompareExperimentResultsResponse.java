package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CompareExperimentResultsResponse extends BaseBceResponse {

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
    * 实验对比结果。
    */
    private List<ExperimentComparison> compareResults;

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
    private Long totalCount;

    public Boolean getSuccess() {
        return success;
    }

    public CompareExperimentResultsResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public CompareExperimentResultsResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public CompareExperimentResultsResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public CompareExperimentResultsResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public List<ExperimentComparison> getCompareResults() {
        return compareResults;
    }

    public CompareExperimentResultsResponse setCompareResults(List<ExperimentComparison> compareResults) {
        this.compareResults = compareResults;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public CompareExperimentResultsResponse setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public CompareExperimentResultsResponse setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public Long getTotalCount() {
        return totalCount;
    }

    public CompareExperimentResultsResponse setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    @Override
    public String toString() {
        return "CompareExperimentResultsResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n"
                + "compareResults=" + compareResults + "\n" + "pageNo=" + pageNo + "\n" + "pageSize=" + pageSize + "\n" + "totalCount=" + totalCount + "\n" + "}";
    }

}
