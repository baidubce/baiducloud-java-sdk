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

    /**
    * instanceIDPattern
    */
    @JsonIgnore
    private String instanceIDPattern;

    /**
    * instanceNamePattern
    */
    @JsonIgnore
    private String instanceNamePattern;

    /**
    * instanceIPPattern
    */
    @JsonIgnore
    private String instanceIPPattern;

    /**
    * statusPattern
    */
    @JsonIgnore
    private String statusPattern;

    /**
    * groupID
    */
    @JsonIgnore
    private String groupID;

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
    * locale
    */
    @JsonIgnore
    private String locale;

    public String getTaskID() {
        return taskID;
    }

    public ListTaskHostRequest setTaskID(String taskID) {
        this.taskID = taskID;
        return this;
    }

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
