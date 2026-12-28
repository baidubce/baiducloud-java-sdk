package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeEvaluationStrategiesResponse extends BaseBceResponse {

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
    * 评估策略列表，列表项结构与3.4详情一致。
    */
    private List<EvaluationStrategy> evaluationStrategies;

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

    public DescribeEvaluationStrategiesResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeEvaluationStrategiesResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeEvaluationStrategiesResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeEvaluationStrategiesResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public List<EvaluationStrategy> getEvaluationStrategies() {
        return evaluationStrategies;
    }

    public DescribeEvaluationStrategiesResponse setEvaluationStrategies(List<EvaluationStrategy> evaluationStrategies) {
        this.evaluationStrategies = evaluationStrategies;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public DescribeEvaluationStrategiesResponse setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeEvaluationStrategiesResponse setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public DescribeEvaluationStrategiesResponse setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeEvaluationStrategiesResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n"
                + "evaluationStrategies=" + evaluationStrategies + "\n" + "pageNo=" + pageNo + "\n" + "pageSize=" + pageSize + "\n" + "totalCount=" + totalCount + "\n" + "}";
    }

}
