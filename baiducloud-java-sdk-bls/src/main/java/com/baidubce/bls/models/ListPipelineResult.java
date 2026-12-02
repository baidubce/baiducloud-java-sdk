package com.baidubce.bls.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListPipelineResult {
    /**
     * 当前页的加工任务。没有匹配结果时不返回该字段
     */
    private List<Pipeline> pipelines;

    /**
     * 实际使用的排序方向，`asc` 或 `desc`
     */
    private String order;

    /**
     * 实际使用的排序字段，`createdTime`、`updatedTime` 或 `name`
     */
    private String orderBy;

    /**
     * 实际使用的页码，从 1 开始。不传或小于等于 0 时为 1
     */
    private Integer pageNo;

    /**
     * 实际使用的每页条数。不传或小于等于 0 时为 10
     */
    private Integer pageSize;

    /**
     * 过滤并鉴权后的任务总数，不是当前页条数
     */
    private Integer totalCount;

    public ListPipelineResult setPipelines(List<Pipeline> pipelines) {
        this.pipelines = pipelines;
        return this;
    }

    public List<Pipeline> getPipelines() {
        return this.pipelines;
    }

    public ListPipelineResult setOrder(String order) {
        this.order = order;
        return this;
    }

    public String getOrder() {
        return this.order;
    }

    public ListPipelineResult setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public String getOrderBy() {
        return this.orderBy;
    }

    public ListPipelineResult setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageNo() {
        return this.pageNo;
    }

    public ListPipelineResult setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListPipelineResult setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public Integer getTotalCount() {
        return this.totalCount;
    }

    @Override
    public String toString() {
        return "ListPipelineResult{" + "pipelines=" + pipelines + "\n" + "order=" + order + "\n" + "orderBy=" + orderBy + "\n" + "pageNo=" + pageNo + "\n" + "pageSize=" + pageSize
                + "\n" + "totalCount=" + totalCount + "\n" + "}";
    }

}