package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeServicesResponse extends BaseBceResponse {

    /**
    * 服务列表；无匹配服务时可能为null或空数组
    */
    private List<ServiceBriefInfo> services;

    /**
    * 条目数
    */
    private Integer totalCount;

    /**
    * 唯一标识
    */
    private String requestId;

    /**
    * 从 1 开始
    */
    private Integer pageNumber;

    /**
    * 分页大小，默认为10
    */
    private Integer pageSize;

    /**
    * 暂时只支持创建时间createdAt
    */
    private String orderBy;

    /**
    * asc或desc；与orderBy同时填写或同时省略
    */
    private String order;

    public List<ServiceBriefInfo> getServices() {
        return services;
    }

    public DescribeServicesResponse setServices(List<ServiceBriefInfo> services) {
        this.services = services;
        return this;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public DescribeServicesResponse setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeServicesResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public Integer getPageNumber() {
        return pageNumber;
    }

    public DescribeServicesResponse setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeServicesResponse setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public DescribeServicesResponse setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public String getOrder() {
        return order;
    }

    public DescribeServicesResponse setOrder(String order) {
        this.order = order;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeServicesResponse{" + "services=" + services + "\n" + "totalCount=" + totalCount + "\n" + "requestId=" + requestId + "\n" + "pageNumber=" + pageNumber
                + "\n" + "pageSize=" + pageSize + "\n" + "orderBy=" + orderBy + "\n" + "order=" + order + "\n" + "}";
    }

}
