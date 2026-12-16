package com.baidubce.mongodb.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryErrorLogsRequest extends BaseBceRequest {

    /**
    * instanceId
    */
    @JsonIgnore
    private String instanceId;

    /**
    * queryErrorLogRecords
    */
    @JsonIgnore
    private String queryErrorLogRecords;

    /**
    * memberId
    */
    @JsonIgnore
    private String memberId;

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
    private Integer limit;

    /**
    * marker
    */
    @JsonIgnore
    private String marker;

    public String getInstanceId() {
        return instanceId;
    }

    public QueryErrorLogsRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getQueryErrorLogRecords() {
        return queryErrorLogRecords;
    }

    public QueryErrorLogsRequest setQueryErrorLogRecords(String queryErrorLogRecords) {
        this.queryErrorLogRecords = queryErrorLogRecords;
        return this;
    }

    public String getMemberId() {
        return memberId;
    }

    public QueryErrorLogsRequest setMemberId(String memberId) {
        this.memberId = memberId;
        return this;
    }

    public String getStartTime() {
        return startTime;
    }

    public QueryErrorLogsRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    public String getEndTime() {
        return endTime;
    }

    public QueryErrorLogsRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    public Integer getLimit() {
        return limit;
    }

    public QueryErrorLogsRequest setLimit(Integer limit) {
        this.limit = limit;
        return this;
    }

    public String getMarker() {
        return marker;
    }

    public QueryErrorLogsRequest setMarker(String marker) {
        this.marker = marker;
        return this;
    }

}
