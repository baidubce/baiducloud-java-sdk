package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeServiceChangelogsRequest extends BaseBceRequest {

    /**
    * serviceId
    */
    @JsonIgnore
    private String serviceId;

    /**
    * changeType
    */
    @JsonIgnore
    private Integer changeType;

    /**
    * order
    */
    @JsonIgnore
    private String order;

    /**
    * orderBy
    */
    @JsonIgnore
    private String orderBy;

    /**
    * pageNumber
    */
    @JsonIgnore
    private Integer pageNumber;

    /**
    * pageSize
    */
    @JsonIgnore
    private Integer pageSize;

    public String getServiceId() {
        return serviceId;
    }

    public DescribeServiceChangelogsRequest setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }

    public Integer getChangeType() {
        return changeType;
    }

    public DescribeServiceChangelogsRequest setChangeType(Integer changeType) {
        this.changeType = changeType;
        return this;
    }

    public String getOrder() {
        return order;
    }

    public DescribeServiceChangelogsRequest setOrder(String order) {
        this.order = order;
        return this;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public DescribeServiceChangelogsRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public Integer getPageNumber() {
        return pageNumber;
    }

    public DescribeServiceChangelogsRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeServiceChangelogsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

}
