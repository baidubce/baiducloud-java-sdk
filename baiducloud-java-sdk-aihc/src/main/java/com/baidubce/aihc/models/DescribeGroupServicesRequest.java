package com.baidubce.aihc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeGroupServicesRequest extends BaseBceRequest {

    /**
    * description
    */
    @JsonIgnore
    private String description;

    /**
    * 页码，默认 1，必须大于等于 1
    */
    private Integer pageNumber;

    /**
    * 每页条数，默认 10，必须大于等于 1
    */
    private Integer pageSize;

    /**
    * 按服务组名称模糊过滤
    */
    private String keyword;

    /**
    * 排序字段，目前只支持 `createdAt`
    */
    private String orderBy;

    /**
    * 排序方式，`asc` 或 `desc`。必须和 `orderBy` 同时填写或同时不填
    */
    private String order;

    public String getDescription() {
        return description;
    }

    public DescribeGroupServicesRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public Integer getPageNumber() {
        return pageNumber;
    }

    public DescribeGroupServicesRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeGroupServicesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public String getKeyword() {
        return keyword;
    }

    public DescribeGroupServicesRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public DescribeGroupServicesRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public String getOrder() {
        return order;
    }

    public DescribeGroupServicesRequest setOrder(String order) {
        this.order = order;
        return this;
    }

}
