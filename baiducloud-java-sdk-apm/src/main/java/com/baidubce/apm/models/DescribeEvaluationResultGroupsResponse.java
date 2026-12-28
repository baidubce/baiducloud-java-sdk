package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeEvaluationResultGroupsResponse extends BaseBceResponse {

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
    * 按数据聚合的评估结果列表，按数据时间（dataTimestamp）降序，同时间按聚合键升序。
    */
    private List<EvaluationResultGroup> evaluationResultGroups;

    /**
    * 页码，从1开始计数。
    */
    private Integer pageNo;

    /**
    * 每页数量。
    */
    private Integer pageSize;

    /**
    * 该条数据上的评估结果数量统计 评估结果总数 = 成功 + 失败。
    */
    private Integer totalCount;

    /**
    * 结果是否不完整为BLS未扫完时间范围内的数据，或组内明细超过上限时为true，此时totalCount与组内统计可能偏小。
    */
    private Boolean incomplete;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeEvaluationResultGroupsResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeEvaluationResultGroupsResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeEvaluationResultGroupsResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeEvaluationResultGroupsResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public List<EvaluationResultGroup> getEvaluationResultGroups() {
        return evaluationResultGroups;
    }

    public DescribeEvaluationResultGroupsResponse setEvaluationResultGroups(List<EvaluationResultGroup> evaluationResultGroups) {
        this.evaluationResultGroups = evaluationResultGroups;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public DescribeEvaluationResultGroupsResponse setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeEvaluationResultGroupsResponse setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public DescribeEvaluationResultGroupsResponse setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public Boolean getIncomplete() {
        return incomplete;
    }

    public DescribeEvaluationResultGroupsResponse setIncomplete(Boolean incomplete) {
        this.incomplete = incomplete;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeEvaluationResultGroupsResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n"
                + "evaluationResultGroups=" + evaluationResultGroups + "\n" + "pageNo=" + pageNo + "\n" + "pageSize=" + pageSize + "\n" + "totalCount=" + totalCount + "\n"
                + "incomplete=" + incomplete + "\n" + "}";
    }

}
