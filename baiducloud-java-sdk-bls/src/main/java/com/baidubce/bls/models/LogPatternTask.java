package com.baidubce.bls.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class LogPatternTask {
    /**
     * 任务 ID，与创建接口返回的 `result.id` 一致
     */
    private String id;

    /**
     * 日志组名称
     */
    private String project;

    /**
     * 日志集名称
     */
    private String logstoreName;

    /**
     * 日志流名称；不限日志流时不返回该字段
     */
    private String logStreamName;

    /**
     * 检索语句
     */
    private String query;

    /**
     * 参与聚类的字段
     */
    private List<String> sourceFields;

    /**
     * 分组字段
     */
    private List<String> aggFields;

    /**
     * 实际参与训练的采样行数
     */
    private Long trainRows;

    /**
     * 任务状态：`0` 训练中、`1` 成功、`2` 失败。接口顶层的 `status` 是该值的字符串形式
     */
    private Integer status;

    /**
     * 失败错误码，仅失败时返回
     */
    private String errorCode;

    /**
     * 失败原因，仅失败时返回
     */
    private String errorMsg;

    /**
     * 任务开始时间（毫秒时间戳）
     */
    private Long startTime;

    /**
     * 任务结束时间（毫秒时间戳）
     */
    private Long endTime;

    /**
     * 任务创建时间（毫秒时间戳）
     */
    private Long createTime;

    /**
     * 任务更新时间（毫秒时间戳）
     */
    private Long updateTime;

    /**
     * 聚类查询起始时间，UTC 时间，ISO8601 格式
     */
    private String from;

    /**
     * 聚类查询结束时间，UTC 时间，ISO8601 格式
     */
    private String to;

    public LogPatternTask setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public LogPatternTask setProject(String project) {
        this.project = project;
        return this;
    }

    public String getProject() {
        return this.project;
    }

    public LogPatternTask setLogstoreName(String logstoreName) {
        this.logstoreName = logstoreName;
        return this;
    }

    public String getLogstoreName() {
        return this.logstoreName;
    }

    public LogPatternTask setLogStreamName(String logStreamName) {
        this.logStreamName = logStreamName;
        return this;
    }

    public String getLogStreamName() {
        return this.logStreamName;
    }

    public LogPatternTask setQuery(String query) {
        this.query = query;
        return this;
    }

    public String getQuery() {
        return this.query;
    }

    public LogPatternTask setSourceFields(List<String> sourceFields) {
        this.sourceFields = sourceFields;
        return this;
    }

    public List<String> getSourceFields() {
        return this.sourceFields;
    }

    public LogPatternTask setAggFields(List<String> aggFields) {
        this.aggFields = aggFields;
        return this;
    }

    public List<String> getAggFields() {
        return this.aggFields;
    }

    public LogPatternTask setTrainRows(Long trainRows) {
        this.trainRows = trainRows;
        return this;
    }

    public Long getTrainRows() {
        return this.trainRows;
    }

    public LogPatternTask setStatus(Integer status) {
        this.status = status;
        return this;
    }

    public Integer getStatus() {
        return this.status;
    }

    public LogPatternTask setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public LogPatternTask setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public LogPatternTask setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }

    public Long getStartTime() {
        return this.startTime;
    }

    public LogPatternTask setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }

    public Long getEndTime() {
        return this.endTime;
    }

    public LogPatternTask setCreateTime(Long createTime) {
        this.createTime = createTime;
        return this;
    }

    public Long getCreateTime() {
        return this.createTime;
    }

    public LogPatternTask setUpdateTime(Long updateTime) {
        this.updateTime = updateTime;
        return this;
    }

    public Long getUpdateTime() {
        return this.updateTime;
    }

    public LogPatternTask setFrom(String from) {
        this.from = from;
        return this;
    }

    public String getFrom() {
        return this.from;
    }

    public LogPatternTask setTo(String to) {
        this.to = to;
        return this;
    }

    public String getTo() {
        return this.to;
    }

    @Override
    public String toString() {
        return "LogPatternTask{" + "id=" + id + "\n" + "project=" + project + "\n" + "logstoreName=" + logstoreName + "\n" + "logStreamName=" + logStreamName + "\n" + "query="
                + query + "\n" + "sourceFields=" + sourceFields + "\n" + "aggFields=" + aggFields + "\n" + "trainRows=" + trainRows + "\n" + "status=" + status + "\n"
                + "errorCode=" + errorCode + "\n" + "errorMsg=" + errorMsg + "\n" + "startTime=" + startTime + "\n" + "endTime=" + endTime + "\n" + "createTime=" + createTime
                + "\n" + "updateTime=" + updateTime + "\n" + "from=" + from + "\n" + "to=" + to + "\n" + "}";
    }

}