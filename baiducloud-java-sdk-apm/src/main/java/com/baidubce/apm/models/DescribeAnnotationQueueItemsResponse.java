package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeAnnotationQueueItemsResponse extends BaseBceResponse {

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
    * 当前页的队列待办列表。
    */
    private List<AnnotationQueueItem> items;

    /**
    * 当前页码。
    */
    private Integer pageNo;

    /**
    * 当前每页条数。
    */
    private Integer pageSize;

    /**
    * 该队列中满足全部筛选条件的待办总数，按分页前的结果计算。
    */
    private Integer totalCount;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeAnnotationQueueItemsResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeAnnotationQueueItemsResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeAnnotationQueueItemsResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeAnnotationQueueItemsResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public List<AnnotationQueueItem> getItems() {
        return items;
    }

    public DescribeAnnotationQueueItemsResponse setItems(List<AnnotationQueueItem> items) {
        this.items = items;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public DescribeAnnotationQueueItemsResponse setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeAnnotationQueueItemsResponse setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public DescribeAnnotationQueueItemsResponse setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeAnnotationQueueItemsResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n"
                + "items=" + items + "\n" + "pageNo=" + pageNo + "\n" + "pageSize=" + pageSize + "\n" + "totalCount=" + totalCount + "\n" + "}";
    }

}
