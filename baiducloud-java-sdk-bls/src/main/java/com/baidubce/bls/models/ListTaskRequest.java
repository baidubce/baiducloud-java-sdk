package com.baidubce.bls.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListTaskRequest extends BaseBceRequest {

    /**
    * 任务 ID 的匹配模式，可选
    */
    @JsonIgnore
    private String taskIDPattern;

    /**
    * 任务名称的匹配模式，可选
    */
    @JsonIgnore
    private String taskNamePattern;

    /**
    * 日志集名称的匹配模式，可选
    */
    @JsonIgnore
    private String logStoreNamePattern;

    /**
    * 日志集名称，可选
    */
    @JsonIgnore
    private String logStoreName;

    /**
    * 日志组名称，可选
    */
    @JsonIgnore
    private String project;

    /**
    * 任务状态，可选
    */
    @JsonIgnore
    private String taskStatus;

    /**
    * 是否只返回任务状态，可选
    */
    @JsonIgnore
    private Boolean onlyTaskStatus;

    /**
    * 排序字段，可选
    */
    @JsonIgnore
    private String orderBy;

    /**
    * 排序方向，可选
    */
    @JsonIgnore
    private String orderDir;

    /**
    * 分页偏移量，可选
    */
    @JsonIgnore
    private Integer offset;

    /**
    * 每页条数，可选
    */
    @JsonIgnore
    private Integer size;

    /**
    * 标签键，可选
    */
    @JsonIgnore
    private String tagKey;

    /**
    * 标签值，可选
    */
    @JsonIgnore
    private String tagValue;

    public String getTaskIDPattern() {
        return taskIDPattern;
    }

    public ListTaskRequest setTaskIDPattern(String taskIDPattern) {
        this.taskIDPattern = taskIDPattern;
        return this;
    }

    public String getTaskNamePattern() {
        return taskNamePattern;
    }

    public ListTaskRequest setTaskNamePattern(String taskNamePattern) {
        this.taskNamePattern = taskNamePattern;
        return this;
    }

    public String getLogStoreNamePattern() {
        return logStoreNamePattern;
    }

    public ListTaskRequest setLogStoreNamePattern(String logStoreNamePattern) {
        this.logStoreNamePattern = logStoreNamePattern;
        return this;
    }

    public String getLogStoreName() {
        return logStoreName;
    }

    public ListTaskRequest setLogStoreName(String logStoreName) {
        this.logStoreName = logStoreName;
        return this;
    }

    public String getProject() {
        return project;
    }

    public ListTaskRequest setProject(String project) {
        this.project = project;
        return this;
    }

    public String getTaskStatus() {
        return taskStatus;
    }

    public ListTaskRequest setTaskStatus(String taskStatus) {
        this.taskStatus = taskStatus;
        return this;
    }

    public Boolean getOnlyTaskStatus() {
        return onlyTaskStatus;
    }

    public ListTaskRequest setOnlyTaskStatus(Boolean onlyTaskStatus) {
        this.onlyTaskStatus = onlyTaskStatus;
        return this;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public ListTaskRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public String getOrderDir() {
        return orderDir;
    }

    public ListTaskRequest setOrderDir(String orderDir) {
        this.orderDir = orderDir;
        return this;
    }

    public Integer getOffset() {
        return offset;
    }

    public ListTaskRequest setOffset(Integer offset) {
        this.offset = offset;
        return this;
    }

    public Integer getSize() {
        return size;
    }

    public ListTaskRequest setSize(Integer size) {
        this.size = size;
        return this;
    }

    public String getTagKey() {
        return tagKey;
    }

    public ListTaskRequest setTagKey(String tagKey) {
        this.tagKey = tagKey;
        return this;
    }

    public String getTagValue() {
        return tagValue;
    }

    public ListTaskRequest setTagValue(String tagValue) {
        this.tagValue = tagValue;
        return this;
    }

}
