package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeEvaluationRunsResponse extends BaseBceResponse {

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
    * 评估任务列表。
    */
    private List<EvaluationRun> evaluationRuns;

    /**
    * 页码，从1开始计数。
    */
    private Integer pageNo;

    /**
    * 每页数量。
    */
    private Integer pageSize;

    /**
    * 统计数据 已评估总数 = successCount + failedCount。
    */
    private Integer totalCount;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeEvaluationRunsResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeEvaluationRunsResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeEvaluationRunsResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeEvaluationRunsResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public List<EvaluationRun> getEvaluationRuns() {
        return evaluationRuns;
    }

    public DescribeEvaluationRunsResponse setEvaluationRuns(List<EvaluationRun> evaluationRuns) {
        this.evaluationRuns = evaluationRuns;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public DescribeEvaluationRunsResponse setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeEvaluationRunsResponse setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public DescribeEvaluationRunsResponse setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeEvaluationRunsResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n"
                + "evaluationRuns=" + evaluationRuns + "\n" + "pageNo=" + pageNo + "\n" + "pageSize=" + pageSize + "\n" + "totalCount=" + totalCount + "\n" + "}";
    }

}
