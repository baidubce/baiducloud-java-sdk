package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeServiceChangelogsResponse extends BaseBceResponse {

    /**
    * 请求唯一标识
    */
    private String requestId;

    /**
    * 记录列表
    */
    private List<ServiceChangeRecord> changeLogs;

    /**
    * 符合changeType等本次过滤条件的变更记录总数
    */
    private Integer totalCount;

    /**
    * 从 1 开始
    */
    private Integer pageNumber;

    /**
    * 分页大小，默认为10
    */
    private Integer pageSize;

    /**
    * 传入排序时为createdAt；请求未传排序参数时为空字符串
    */
    private String orderBy;

    /**
    * 传入排序时回显asc或desc；请求未传排序参数时为空字符串
    */
    private String order;

    public String getRequestId() {
        return requestId;
    }

    public DescribeServiceChangelogsResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public List<ServiceChangeRecord> getChangeLogs() {
        return changeLogs;
    }

    public DescribeServiceChangelogsResponse setChangeLogs(List<ServiceChangeRecord> changeLogs) {
        this.changeLogs = changeLogs;
        return this;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public DescribeServiceChangelogsResponse setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public Integer getPageNumber() {
        return pageNumber;
    }

    public DescribeServiceChangelogsResponse setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeServiceChangelogsResponse setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public DescribeServiceChangelogsResponse setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public String getOrder() {
        return order;
    }

    public DescribeServiceChangelogsResponse setOrder(String order) {
        this.order = order;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeServiceChangelogsResponse{" + "requestId=" + requestId + "\n" + "changeLogs=" + changeLogs + "\n" + "totalCount=" + totalCount + "\n" + "pageNumber="
                + pageNumber + "\n" + "pageSize=" + pageSize + "\n" + "orderBy=" + orderBy + "\n" + "order=" + order + "\n" + "}";
    }

}
