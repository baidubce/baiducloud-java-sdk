package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeScoreConfigsRequest extends BaseBceRequest {

    /**
    * 配置来源。BUILTIN（系统预置）、CUSTOM（自定义）。省略时包含两种来源。
    */
    private String source;

    /**
    * 按状态筛选。ACTIVE（正常）、ARCHIVED（已归档），默认 ACTIVE。
    */
    private String state;

    /**
    * 评分类型。enum 为枚举，number 为数值，boolean 为布尔，text 为文本。
    */
    private String dataType;

    /**
    * 评分项列表按名称部分匹配。
    */
    private String name;

    /**
    * 队列选项搜索，名称或描述包含关键词即命中。与 name 同传时须同时满足。
    */
    private String keyword;

    /**
    * 按配置更新时间排序时传 updatedTimestamp。不传排序参数时按创建顺序倒序，新建项在最前。
    */
    private String orderBy;

    /**
    * asc 升序，desc 降序（默认）。单传 order 时按更新时间排序。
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

    public String getSource() {
        return source;
    }

    public DescribeScoreConfigsRequest setSource(String source) {
        this.source = source;
        return this;
    }

    public String getState() {
        return state;
    }

    public DescribeScoreConfigsRequest setState(String state) {
        this.state = state;
        return this;
    }

    public String getDataType() {
        return dataType;
    }

    public DescribeScoreConfigsRequest setDataType(String dataType) {
        this.dataType = dataType;
        return this;
    }

    public String getName() {
        return name;
    }

    public DescribeScoreConfigsRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getKeyword() {
        return keyword;
    }

    public DescribeScoreConfigsRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public DescribeScoreConfigsRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public String getOrder() {
        return order;
    }

    public DescribeScoreConfigsRequest setOrder(String order) {
        this.order = order;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public DescribeScoreConfigsRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeScoreConfigsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

}
