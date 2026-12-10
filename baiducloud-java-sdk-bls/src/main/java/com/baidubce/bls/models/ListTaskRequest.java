package com.baidubce.bls.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListTaskRequest extends BaseBceRequest {

    /**
    * taskIDPattern
    */
    @JsonIgnore
    private String taskIDPattern;

    /**
    * taskNamePattern
    */
    @JsonIgnore
    private String taskNamePattern;

    /**
    * logStoreNamePattern
    */
    @JsonIgnore
    private String logStoreNamePattern;

    /**
    * logStoreName
    */
    @JsonIgnore
    private String logStoreName;

    /**
    * project
    */
    @JsonIgnore
    private String project;

    /**
    * taskStatus
    */
    @JsonIgnore
    private String taskStatus;

    /**
    * onlyTaskStatus
    */
    @JsonIgnore
    private Boolean onlyTaskStatus;

    /**
    * orderBy
    */
    @JsonIgnore
    private String orderBy;

    /**
    * orderDir
    */
    @JsonIgnore
    private String orderDir;

    /**
    * offset
    */
    @JsonIgnore
    private Integer offset;

    /**
    * size
    */
    @JsonIgnore
    private Integer size;

    /**
    * tagKey
    */
    @JsonIgnore
    private String tagKey;

    /**
    * tagValue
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
