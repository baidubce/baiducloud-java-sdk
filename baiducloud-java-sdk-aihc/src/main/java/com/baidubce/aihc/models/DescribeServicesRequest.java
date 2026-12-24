package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeServicesRequest extends BaseBceRequest {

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

    /**
    * orderBy
    */
    @JsonIgnore
    private String orderBy;

    /**
    * order
    */
    @JsonIgnore
    private String order;

    /**
    * keyword
    */
    @JsonIgnore
    private String keyword;

    /**
    * description
    */
    @JsonIgnore
    private String description;

    public Integer getPageNumber() {
        return pageNumber;
    }

    public DescribeServicesRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeServicesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public DescribeServicesRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public String getOrder() {
        return order;
    }

    public DescribeServicesRequest setOrder(String order) {
        this.order = order;
        return this;
    }

    public String getKeyword() {
        return keyword;
    }

    public DescribeServicesRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public DescribeServicesRequest setDescription(String description) {
        this.description = description;
        return this;
    }

}
