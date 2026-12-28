package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeAgentApisRequest extends BaseBceRequest {

    /**
    * 按服务名称过滤。
    */
    private String name;

    /**
    * 按创建时间 createdTimestamp 或更新时间 updatedTimestamp 排序，默认 createdTimestamp。
    */
    private String orderBy;

    /**
    * asc 为升序，desc 为降序，默认 desc。
    */
    private String order;

    /**
    * 页码，从 1 开始。
    */
    private Integer pageNo;

    /**
    * 每页返回数量，范围为 1 至 100。
    */
    private Integer pageSize;

    public String getName() {
        return name;
    }

    public DescribeAgentApisRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public DescribeAgentApisRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public String getOrder() {
        return order;
    }

    public DescribeAgentApisRequest setOrder(String order) {
        this.order = order;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public DescribeAgentApisRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeAgentApisRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

}
