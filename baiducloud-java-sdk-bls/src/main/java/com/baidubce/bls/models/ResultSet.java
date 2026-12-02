package com.baidubce.bls.models;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResultSet {
    /**
     * 查询类型
     */
    private String queryType;

    /**
     * 列名列表
     */
    private List<String> columns;

    /**
     * 列类型列表
     */
    private List<String> columnTypes;

    /**
     * 结果行数据
     */
    private List<List<Object>> rows;

    /**
     * 日志记录列表，按行给出原文与元信息
     */
    private List<LogRecordInfo> logRecords;

    /**
     * 标签列表，仅在有标签时返回
     */
    private List<Map<String, String>> tags;

    /**
     * 结果总数，仅部分查询返回
     */
    private Long total;

    /**
     * 结果是否不精确，例如使用了采样
     */
    private Boolean notAccurate;

    /**
     * 是否因为 limit 截断
     */
    private Boolean hasLimit;

    /**
     * 结果是否不完整
     */
    private Boolean incomplete;

    /**
     * 采样率，仅采样查询返回
     */
    private Double sampleRate;

    public ResultSet setQueryType(String queryType) {
        this.queryType = queryType;
        return this;
    }

    public String getQueryType() {
        return this.queryType;
    }

    public ResultSet setColumns(List<String> columns) {
        this.columns = columns;
        return this;
    }

    public List<String> getColumns() {
        return this.columns;
    }

    public ResultSet setColumnTypes(List<String> columnTypes) {
        this.columnTypes = columnTypes;
        return this;
    }

    public List<String> getColumnTypes() {
        return this.columnTypes;
    }

    public ResultSet setRows(List<List<Object>> rows) {
        this.rows = rows;
        return this;
    }

    public List<List<Object>> getRows() {
        return this.rows;
    }

    public ResultSet setLogRecords(List<LogRecordInfo> logRecords) {
        this.logRecords = logRecords;
        return this;
    }

    public List<LogRecordInfo> getLogRecords() {
        return this.logRecords;
    }

    public ResultSet setTags(List<Map<String, String>> tags) {
        this.tags = tags;
        return this;
    }

    public List<Map<String, String>> getTags() {
        return this.tags;
    }

    public ResultSet setTotal(Long total) {
        this.total = total;
        return this;
    }

    public Long getTotal() {
        return this.total;
    }

    public ResultSet setNotAccurate(Boolean notAccurate) {
        this.notAccurate = notAccurate;
        return this;
    }

    public Boolean getNotAccurate() {
        return this.notAccurate;
    }

    public ResultSet setHasLimit(Boolean hasLimit) {
        this.hasLimit = hasLimit;
        return this;
    }

    public Boolean getHasLimit() {
        return this.hasLimit;
    }

    public ResultSet setIncomplete(Boolean incomplete) {
        this.incomplete = incomplete;
        return this;
    }

    public Boolean getIncomplete() {
        return this.incomplete;
    }

    public ResultSet setSampleRate(Double sampleRate) {
        this.sampleRate = sampleRate;
        return this;
    }

    public Double getSampleRate() {
        return this.sampleRate;
    }

    @Override
    public String toString() {
        return "ResultSet{" + "queryType=" + queryType + "\n" + "columns=" + columns + "\n" + "columnTypes=" + columnTypes + "\n" + "rows=" + rows + "\n" + "logRecords="
                + logRecords + "\n" + "tags=" + tags + "\n" + "total=" + total + "\n" + "notAccurate=" + notAccurate + "\n" + "hasLimit=" + hasLimit + "\n" + "incomplete="
                + incomplete + "\n" + "sampleRate=" + sampleRate + "\n" + "}";
    }

}