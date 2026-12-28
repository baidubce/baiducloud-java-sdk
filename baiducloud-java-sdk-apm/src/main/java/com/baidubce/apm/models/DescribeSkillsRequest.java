package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeSkillsRequest extends BaseBceRequest {

    /**
    * 按名称搜索，部分匹配。
    */
    private String name;

    /**
    * 按skill ID批量查询，多值之间为「或」。
    */
    private List<String> ids;

    /**
    * 按skill来源搜索，可选项为 BUILTIN - 系统预置 CUSTOM - 用户自定义。
    */
    private String source;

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

    public DescribeSkillsRequest setName(String name) {
        this.name = name;
        return this;
    }

    public List<String> getIds() {
        return ids;
    }

    public DescribeSkillsRequest setIds(List<String> ids) {
        this.ids = ids;
        return this;
    }

    public String getSource() {
        return source;
    }

    public DescribeSkillsRequest setSource(String source) {
        this.source = source;
        return this;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public DescribeSkillsRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public String getOrder() {
        return order;
    }

    public DescribeSkillsRequest setOrder(String order) {
        this.order = order;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public DescribeSkillsRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeSkillsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

}
