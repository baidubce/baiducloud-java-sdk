package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PreviewDatasetRecordsRequest extends BaseBceRequest {

    /**
    * 按应用名称过滤，留空表示全部。
    */
    private List<String> serviceNames;

    /**
    * 按 BLS 检索语法过滤。
    */
    private String query;

    /**
    * 过滤粒度，必填 SPAN 粒度为trace中任意span命中则命中 TRACE 粒度为trace需要命中。
    */
    private String granule;

    /**
    * 开始时间，默认最近一小时。UTC 时间。
    */
    private String beginTimestamp;

    /**
    * 结束时间，默认最近一小时。UTC 时间。
    */
    private String endTimestamp;

    /**
    * columnMapping
    */
    private Mapping columnMapping;

    /**
    * 预览返回条数，默认3条，最大100。
    */
    private Integer limit;

    /**
    * 限定预览的 Trace ID。
    */
    private String traceId;

    /**
    * 源 Trace 的 UTC 开始时间。指定时必须同时提供 traceId，按该时间确定预览窗口。
    */
    private String traceStartTimestamp;

    public List<String> getServiceNames() {
        return serviceNames;
    }

    public PreviewDatasetRecordsRequest setServiceNames(List<String> serviceNames) {
        this.serviceNames = serviceNames;
        return this;
    }

    public String getQuery() {
        return query;
    }

    public PreviewDatasetRecordsRequest setQuery(String query) {
        this.query = query;
        return this;
    }

    public String getGranule() {
        return granule;
    }

    public PreviewDatasetRecordsRequest setGranule(String granule) {
        this.granule = granule;
        return this;
    }

    public String getBeginTimestamp() {
        return beginTimestamp;
    }

    public PreviewDatasetRecordsRequest setBeginTimestamp(String beginTimestamp) {
        this.beginTimestamp = beginTimestamp;
        return this;
    }

    public String getEndTimestamp() {
        return endTimestamp;
    }

    public PreviewDatasetRecordsRequest setEndTimestamp(String endTimestamp) {
        this.endTimestamp = endTimestamp;
        return this;
    }

    public Mapping getColumnMapping() {
        return columnMapping;
    }

    public PreviewDatasetRecordsRequest setColumnMapping(Mapping columnMapping) {
        this.columnMapping = columnMapping;
        return this;
    }

    public Integer getLimit() {
        return limit;
    }

    public PreviewDatasetRecordsRequest setLimit(Integer limit) {
        this.limit = limit;
        return this;
    }

    public String getTraceId() {
        return traceId;
    }

    public PreviewDatasetRecordsRequest setTraceId(String traceId) {
        this.traceId = traceId;
        return this;
    }

    public String getTraceStartTimestamp() {
        return traceStartTimestamp;
    }

    public PreviewDatasetRecordsRequest setTraceStartTimestamp(String traceStartTimestamp) {
        this.traceStartTimestamp = traceStartTimestamp;
        return this;
    }

}
