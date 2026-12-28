package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeEvaluatorTagsRequest extends BaseBceRequest {

    /**
    * 按标签名称搜索，部分匹配。
    */
    private String name;

    /**
    * 按评估器名称搜索，部分匹配，只统计名称命中的评估器。
    */
    private String evaluatorName;

    /**
    * 来源。BUILTIN 表示预置，CUSTOM 表示自定义。
    */
    private String source;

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

    public DescribeEvaluatorTagsRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getEvaluatorName() {
        return evaluatorName;
    }

    public DescribeEvaluatorTagsRequest setEvaluatorName(String evaluatorName) {
        this.evaluatorName = evaluatorName;
        return this;
    }

    public String getSource() {
        return source;
    }

    public DescribeEvaluatorTagsRequest setSource(String source) {
        this.source = source;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public DescribeEvaluatorTagsRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeEvaluatorTagsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

}
