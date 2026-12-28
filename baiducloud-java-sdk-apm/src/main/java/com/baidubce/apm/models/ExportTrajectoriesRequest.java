package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExportTrajectoriesRequest extends BaseBceRequest {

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
    * 排序字段，默认值为startTime，可选项为 startTime - 开始时间。
    */
    private String orderBy;

    /**
    * 排序方向为desc(降序) / asc(升序)。
    */
    private String order;

    /**
    * 下载文件格式。支持 CSV 和 JSONL，区分大小写。
    */
    private String exportFormat;

    /**
    * 需要导出的记录数，取值 1 到 5000。
    */
    private Integer exportCount;

    public String getBeginTime() {
        return beginTime;
    }

    public ExportTrajectoriesRequest setBeginTime(String beginTime) {
        this.beginTime = beginTime;
        return this;
    }

    public String getEndTime() {
        return endTime;
    }

    public ExportTrajectoriesRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    public List<Filter> getFilters() {
        return filters;
    }

    public ExportTrajectoriesRequest setFilters(List<Filter> filters) {
        this.filters = filters;
        return this;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public ExportTrajectoriesRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public String getOrder() {
        return order;
    }

    public ExportTrajectoriesRequest setOrder(String order) {
        this.order = order;
        return this;
    }

    public String getExportFormat() {
        return exportFormat;
    }

    public ExportTrajectoriesRequest setExportFormat(String exportFormat) {
        this.exportFormat = exportFormat;
        return this;
    }

    public Integer getExportCount() {
        return exportCount;
    }

    public ExportTrajectoriesRequest setExportCount(Integer exportCount) {
        this.exportCount = exportCount;
        return this;
    }

}
