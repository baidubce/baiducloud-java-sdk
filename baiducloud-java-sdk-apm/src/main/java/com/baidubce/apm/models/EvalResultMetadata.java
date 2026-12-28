package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvalResultMetadata {
    /**
     * 目标会话ID。
     */
    private String sessionId;

    /**
     * 目标链路ID。
     */
    private String traceId;

    /**
     * 数据集记录ID，数据来源为数据集时返回被评估的记录ID，其他来源为空。
     */
    private String datasetRecordId;

    /**
     * 评估对象，即被评估的应用名。
     */
    private String service;

    /**
     * dataSource
     */
    private EvalResultDataSource dataSource;

    /**
     * 被评估数据自身的时间，单位为毫秒时间戳。
     */
    private Long dataTimestamp;

    public EvalResultMetadata setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public EvalResultMetadata setTraceId(String traceId) {
        this.traceId = traceId;
        return this;
    }

    public String getTraceId() {
        return this.traceId;
    }

    public EvalResultMetadata setDatasetRecordId(String datasetRecordId) {
        this.datasetRecordId = datasetRecordId;
        return this;
    }

    public String getDatasetRecordId() {
        return this.datasetRecordId;
    }

    public EvalResultMetadata setService(String service) {
        this.service = service;
        return this;
    }

    public String getService() {
        return this.service;
    }

    public EvalResultMetadata setDataSource(EvalResultDataSource dataSource) {
        this.dataSource = dataSource;
        return this;
    }

    public EvalResultDataSource getDataSource() {
        return this.dataSource;
    }

    public EvalResultMetadata setDataTimestamp(Long dataTimestamp) {
        this.dataTimestamp = dataTimestamp;
        return this;
    }

    public Long getDataTimestamp() {
        return this.dataTimestamp;
    }

    @Override
    public String toString() {
        return "EvalResultMetadata{" + "sessionId=" + sessionId + "\n" + "traceId=" + traceId + "\n" + "datasetRecordId=" + datasetRecordId + "\n" + "service=" + service + "\n"
                + "dataSource=" + dataSource + "\n" + "dataTimestamp=" + dataTimestamp + "\n" + "}";
    }

}