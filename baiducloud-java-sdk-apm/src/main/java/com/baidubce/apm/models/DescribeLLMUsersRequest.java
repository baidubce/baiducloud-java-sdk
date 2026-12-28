package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeLLMUsersRequest extends BaseBceRequest {

    /**
    * 查询开始时间，UTC，精确到秒，例如 2026-12-01T08:00:00Z。
    */
    private String beginDatetime;

    /**
    * 查询结束时间，UTC，格式与 beginDatetime 相同。建议晚于开始时间。
    */
    private String endDatetime;

    /**
    * 按 service、userId、sessionId 或 traceId 等字段筛选后统计。未传时查询全部有用户 ID 的记录。
    */
    private List<Filter> filters;

    /**
    * 排序字段，可选 userId、sessionCount、traceCount、spanCount、llmCallCount、inputTokens、outputTokens、totalTokens、durationSeconds、lastActiveTime。默认 lastActiveTime。
    */
    private String orderBy;

    /**
    * 排序方向。asc 为升序，desc 为降序，默认 desc。
    */
    private String order;

    /**
    * 页码，从 1 开始。未传或小于 1 时使用 1。
    */
    private Integer pageNo;

    /**
    * 每页条数，默认 20。小于 1 时使用 20，超过 100 时按 100 处理。
    */
    private Integer pageSize;

    public String getBeginDatetime() {
        return beginDatetime;
    }

    public DescribeLLMUsersRequest setBeginDatetime(String beginDatetime) {
        this.beginDatetime = beginDatetime;
        return this;
    }

    public String getEndDatetime() {
        return endDatetime;
    }

    public DescribeLLMUsersRequest setEndDatetime(String endDatetime) {
        this.endDatetime = endDatetime;
        return this;
    }

    public List<Filter> getFilters() {
        return filters;
    }

    public DescribeLLMUsersRequest setFilters(List<Filter> filters) {
        this.filters = filters;
        return this;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public DescribeLLMUsersRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public String getOrder() {
        return order;
    }

    public DescribeLLMUsersRequest setOrder(String order) {
        this.order = order;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public DescribeLLMUsersRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeLLMUsersRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

}
