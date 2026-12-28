package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeAnnotationQueuesResponse extends BaseBceResponse {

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
    * 本次查到的队列列表。
    */
    private List<AnnotationQueueSummary> queues;

    /**
    * 当前页码。
    */
    private Integer pageNo;

    /**
    * 当前每页条数。
    */
    private Integer pageSize;

    /**
    * 当前租户和实例内符合查询条件的队列总数，按分页前的结果计算。
    */
    private Integer totalCount;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeAnnotationQueuesResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeAnnotationQueuesResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeAnnotationQueuesResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeAnnotationQueuesResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public List<AnnotationQueueSummary> getQueues() {
        return queues;
    }

    public DescribeAnnotationQueuesResponse setQueues(List<AnnotationQueueSummary> queues) {
        this.queues = queues;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public DescribeAnnotationQueuesResponse setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeAnnotationQueuesResponse setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public DescribeAnnotationQueuesResponse setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeAnnotationQueuesResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n"
                + "queues=" + queues + "\n" + "pageNo=" + pageNo + "\n" + "pageSize=" + pageSize + "\n" + "totalCount=" + totalCount + "\n" + "}";
    }

}
