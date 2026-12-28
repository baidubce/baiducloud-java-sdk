package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExportDatasetRecordsRequest extends BaseBceRequest {

    /**
    * 数据集 ID。
    */
    private String id;

    /**
    * 查询语句，支持 BLS 语法。
    */
    private String query;

    /**
    * 下载文件格式。支持 CSV 和 JSONL，区分大小写。
    */
    private String exportFormat;

    /**
    * 需要导出的记录数，取值 1 到 5000。
    */
    private Integer exportCount;

    public String getId() {
        return id;
    }

    public ExportDatasetRecordsRequest setId(String id) {
        this.id = id;
        return this;
    }

    public String getQuery() {
        return query;
    }

    public ExportDatasetRecordsRequest setQuery(String query) {
        this.query = query;
        return this;
    }

    public String getExportFormat() {
        return exportFormat;
    }

    public ExportDatasetRecordsRequest setExportFormat(String exportFormat) {
        this.exportFormat = exportFormat;
        return this;
    }

    public Integer getExportCount() {
        return exportCount;
    }

    public ExportDatasetRecordsRequest setExportCount(Integer exportCount) {
        this.exportCount = exportCount;
        return this;
    }

}
