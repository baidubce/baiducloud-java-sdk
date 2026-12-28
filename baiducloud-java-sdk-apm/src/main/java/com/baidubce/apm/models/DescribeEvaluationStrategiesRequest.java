package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeEvaluationStrategiesRequest extends BaseBceRequest {

    /**
    * 按策略名称筛选，部分匹配。
    */
    private String name;

    /**
    * datasource
    */
    private ListEvalStrategyDatasourceFilter datasource;

    /**
    * 排序字段，可选项为 createdTimestamp - 创建时间 updatedTimestamp - 更新时间（默认）。
    */
    private String orderBy;

    /**
    * 排序方向为选填，可选项为 asc - 升序 desc - 降序（默认）。
    */
    private String order;

    /**
    * 页码，从1开始计数。
    */
    private Integer pageNo;

    /**
    * 每页数量，取值[1, 100]。
    */
    private Integer pageSize;

    public String getName() {
        return name;
    }

    public DescribeEvaluationStrategiesRequest setName(String name) {
        this.name = name;
        return this;
    }

    public ListEvalStrategyDatasourceFilter getDatasource() {
        return datasource;
    }

    public DescribeEvaluationStrategiesRequest setDatasource(ListEvalStrategyDatasourceFilter datasource) {
        this.datasource = datasource;
        return this;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public DescribeEvaluationStrategiesRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public String getOrder() {
        return order;
    }

    public DescribeEvaluationStrategiesRequest setOrder(String order) {
        this.order = order;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public DescribeEvaluationStrategiesRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeEvaluationStrategiesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

}
