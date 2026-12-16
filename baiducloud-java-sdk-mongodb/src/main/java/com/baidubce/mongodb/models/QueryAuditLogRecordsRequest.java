package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryAuditLogRecordsRequest extends BaseBceRequest {

    /**
    * instanceId
    */
    @JsonIgnore
    private String instanceId;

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

    /**
    * limit
    */
    @JsonIgnore
    private String limit;

    /**
    * opType
    */
    @JsonIgnore
    private String opType;

    /**
    * database
    */
    @JsonIgnore
    private String database;

    /**
    * collection
    */
    @JsonIgnore
    private String collection;

    /**
    * user
    */
    @JsonIgnore
    private String user;

    /**
    * remoteIp
    */
    @JsonIgnore
    private String remoteIp;

    public String getInstanceId() {
        return instanceId;
    }

    public QueryAuditLogRecordsRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getStartTime() {
        return startTime;
    }

    public QueryAuditLogRecordsRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    public String getEndTime() {
        return endTime;
    }

    public QueryAuditLogRecordsRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    public String getLimit() {
        return limit;
    }

    public QueryAuditLogRecordsRequest setLimit(String limit) {
        this.limit = limit;
        return this;
    }

    public String getOpType() {
        return opType;
    }

    public QueryAuditLogRecordsRequest setOpType(String opType) {
        this.opType = opType;
        return this;
    }

    public String getDatabase() {
        return database;
    }

    public QueryAuditLogRecordsRequest setDatabase(String database) {
        this.database = database;
        return this;
    }

    public String getCollection() {
        return collection;
    }

    public QueryAuditLogRecordsRequest setCollection(String collection) {
        this.collection = collection;
        return this;
    }

    public String getUser() {
        return user;
    }

    public QueryAuditLogRecordsRequest setUser(String user) {
        this.user = user;
        return this;
    }

    public String getRemoteIp() {
        return remoteIp;
    }

    public QueryAuditLogRecordsRequest setRemoteIp(String remoteIp) {
        this.remoteIp = remoteIp;
        return this;
    }

}
