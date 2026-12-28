package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeDatasetRecordsRequest extends BaseBceRequest {

    /**
    * 数据集 ID。
    */
    private String id;

    /**
    * BLS 检索表达式，例如 input:"订单"。支持中文分词。
    */
    private String query;

    /**
    * 每页数量，默认20，取值[1, 100]。
    */
    private Integer limit;

    /**
    * 翻页游标，首次请求可省略，后续请求原样传入上一页的 nextMarker。
    */
    private String marker;

    public String getId() {
        return id;
    }

    public DescribeDatasetRecordsRequest setId(String id) {
        this.id = id;
        return this;
    }

    public String getQuery() {
        return query;
    }

    public DescribeDatasetRecordsRequest setQuery(String query) {
        this.query = query;
        return this;
    }

    public Integer getLimit() {
        return limit;
    }

    public DescribeDatasetRecordsRequest setLimit(Integer limit) {
        this.limit = limit;
        return this;
    }

    public String getMarker() {
        return marker;
    }

    public DescribeDatasetRecordsRequest setMarker(String marker) {
        this.marker = marker;
        return this;
    }

}
