package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeTrajectoriesRequest extends BaseBceRequest {

    /**
    * 开始时间，UTC时间。
    */
    private String beginTime;

    /**
    * 结束时间，UTC时间。
    */
    private String endTime;

    /**
    * 过滤项列表。
    */
    private List<Filter> filters;

    /**
    * 排序字段，可选项为 startTime - 开始时间。
    */
    private String orderBy;

    /**
    * 排序方向为 desc(降序) / asc(升序)。
    */
    private String order;

    /**
    * 翻页游标，首次请求可省略，后续请求原样传入上一页的 nextMarker。
    */
    private String marker;

    public String getBeginTime() {
        return beginTime;
    }

    public DescribeTrajectoriesRequest setBeginTime(String beginTime) {
        this.beginTime = beginTime;
        return this;
    }

    public String getEndTime() {
        return endTime;
    }

    public DescribeTrajectoriesRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    public List<Filter> getFilters() {
        return filters;
    }

    public DescribeTrajectoriesRequest setFilters(List<Filter> filters) {
        this.filters = filters;
        return this;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public DescribeTrajectoriesRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public String getOrder() {
        return order;
    }

    public DescribeTrajectoriesRequest setOrder(String order) {
        this.order = order;
        return this;
    }

    public String getMarker() {
        return marker;
    }

    public DescribeTrajectoriesRequest setMarker(String marker) {
        this.marker = marker;
        return this;
    }

}
