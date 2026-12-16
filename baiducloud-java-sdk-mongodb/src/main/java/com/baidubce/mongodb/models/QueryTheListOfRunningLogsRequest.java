package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryTheListOfRunningLogsRequest extends BaseBceRequest {

    /**
    * dbInstanceId
    */
    @JsonIgnore
    private String dbInstanceId;

    /**
    * memberId
    */
    @JsonIgnore
    private String memberId;

    /**
    * type
    */
    @JsonIgnore
    private String type;

    /**
    * startTime
    */
    @JsonIgnore
    private String startTime;

    /**
    * endTime
    */
    @JsonIgnore
    private String endTime;

    public String getDbInstanceId() {
        return dbInstanceId;
    }

    public QueryTheListOfRunningLogsRequest setDbInstanceId(String dbInstanceId) {
        this.dbInstanceId = dbInstanceId;
        return this;
    }

    public String getMemberId() {
        return memberId;
    }

    public QueryTheListOfRunningLogsRequest setMemberId(String memberId) {
        this.memberId = memberId;
        return this;
    }

    public String getType() {
        return type;
    }

    public QueryTheListOfRunningLogsRequest setType(String type) {
        this.type = type;
        return this;
    }

    public String getStartTime() {
        return startTime;
    }

    public QueryTheListOfRunningLogsRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    public String getEndTime() {
        return endTime;
    }

    public QueryTheListOfRunningLogsRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

}
