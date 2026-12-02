package com.baidubce.bls.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListTaskHostRequest extends BaseBceRequest {

    /**
    * taskID
    */
    @JsonIgnore
    private String taskID;

    public String getTaskID() {
        return taskID;
    }

    public ListTaskHostRequest setTaskID(String taskID) {
        this.taskID = taskID;
        return this;
    }

    /**
    * 主机 ID 的匹配模式，可选
    */
    @JsonIgnore
    private String instanceIDPattern;

    /**
    * 主机名称的匹配模式，可选
    */
    @JsonIgnore
    private String instanceNamePattern;

    /**
    * 主机 IP 的匹配模式，可选
    */
    @JsonIgnore
    private String instanceIPPattern;

    /**
    * 主机状态的匹配模式，可选
    */
    @JsonIgnore
    private String statusPattern;

    /**
    * 主机分组 ID，可选
    */
    @JsonIgnore
    private String groupID;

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
    * 语言，可选
    */
    @JsonIgnore
    private String locale;

    public String getInstanceIDPattern() {
        return instanceIDPattern;
    }

    public ListTaskHostRequest setInstanceIDPattern(String instanceIDPattern) {
        this.instanceIDPattern = instanceIDPattern;
        return this;
    }

    public String getInstanceNamePattern() {
        return instanceNamePattern;
    }

    public ListTaskHostRequest setInstanceNamePattern(String instanceNamePattern) {
        this.instanceNamePattern = instanceNamePattern;
        return this;
    }

    public String getInstanceIPPattern() {
        return instanceIPPattern;
    }

    public ListTaskHostRequest setInstanceIPPattern(String instanceIPPattern) {
        this.instanceIPPattern = instanceIPPattern;
        return this;
    }

    public String getStatusPattern() {
        return statusPattern;
    }

    public ListTaskHostRequest setStatusPattern(String statusPattern) {
        this.statusPattern = statusPattern;
        return this;
    }

    public String getGroupID() {
        return groupID;
    }

    public ListTaskHostRequest setGroupID(String groupID) {
        this.groupID = groupID;
        return this;
    }

    public Integer getOffset() {
        return offset;
    }

    public ListTaskHostRequest setOffset(Integer offset) {
        this.offset = offset;
        return this;
    }

    public Integer getSize() {
        return size;
    }

    public ListTaskHostRequest setSize(Integer size) {
        this.size = size;
        return this;
    }

    public String getLocale() {
        return locale;
    }

    public ListTaskHostRequest setLocale(String locale) {
        this.locale = locale;
        return this;
    }

}
