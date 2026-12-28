package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeEvaluationLLMApisRequest extends BaseBceRequest {

    /**
    * 按名称进行搜索，部分匹配。
    */
    private String name;

    /**
    * 按LLM API来源搜索，可选项为 BUILTIN - 系统预置 CUSTOM - 用户自定义。
    */
    private String source;

    /**
    * 按模型名称搜索，精确匹配。
    */
    private String modelName;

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

    public DescribeEvaluationLLMApisRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getSource() {
        return source;
    }

    public DescribeEvaluationLLMApisRequest setSource(String source) {
        this.source = source;
        return this;
    }

    public String getModelName() {
        return modelName;
    }

    public DescribeEvaluationLLMApisRequest setModelName(String modelName) {
        this.modelName = modelName;
        return this;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public DescribeEvaluationLLMApisRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public String getOrder() {
        return order;
    }

    public DescribeEvaluationLLMApisRequest setOrder(String order) {
        this.order = order;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public DescribeEvaluationLLMApisRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeEvaluationLLMApisRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

}
