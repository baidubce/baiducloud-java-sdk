package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EventSourceMapping extends BaseBceResponse {
    @JsonProperty("UUID") private String uuid;
    @JsonProperty("BatchSize") private Integer batchSize;
    @JsonProperty("Enabled") private Boolean enabled;
    @JsonProperty("FunctionBrn") private String functionBrn;
    @JsonProperty("FunctionArn") private String functionArn;
    @JsonProperty("EventSourceBrn") private String eventSourceBrn;
    @JsonProperty("EventSourceArn") private String eventSourceArn;
    @JsonProperty("Type") private String type;
    @JsonProperty("FunctionName") private String functionName;
    @JsonProperty("StartingPosition") private String startingPosition;
    @JsonProperty("StartingPositionTimestamp") private String startingPositionTimestamp;
    @JsonProperty("State") private String state;
    @JsonProperty("StateTransitionReason") private String stateTransitionReason;
    @JsonProperty("LastProcessingResult") private String lastProcessingResult;
    @JsonProperty("LastModified") private String lastModified;
    @JsonProperty("WorkspaceID") private String workspaceID;
    @JsonProperty("clusterID") private String clusterID;
    @JsonProperty("ConsumerGroupId") private String consumerGroupId;
    @JsonProperty("AuthMode") private String authMode;

    public String getUuid() {
        return uuid;
    }

    public EventSourceMapping setUuid(String value) {
        this.uuid = value;
        return this;
    }

    public Integer getBatchSize() {
        return batchSize;
    }

    public EventSourceMapping setBatchSize(Integer value) {
        this.batchSize = value;
        return this;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public EventSourceMapping setEnabled(Boolean value) {
        this.enabled = value;
        return this;
    }

    public String getFunctionBrn() {
        return functionBrn;
    }

    public EventSourceMapping setFunctionBrn(String value) {
        this.functionBrn = value;
        return this;
    }

    public String getFunctionArn() {
        return functionArn;
    }

    public EventSourceMapping setFunctionArn(String value) {
        this.functionArn = value;
        return this;
    }

    public String getEventSourceBrn() {
        return eventSourceBrn;
    }

    public EventSourceMapping setEventSourceBrn(String value) {
        this.eventSourceBrn = value;
        return this;
    }

    public String getEventSourceArn() {
        return eventSourceArn;
    }

    public EventSourceMapping setEventSourceArn(String value) {
        this.eventSourceArn = value;
        return this;
    }

    public String getType() {
        return type;
    }

    public EventSourceMapping setType(String value) {
        this.type = value;
        return this;
    }

    public String getFunctionName() {
        return functionName;
    }

    public EventSourceMapping setFunctionName(String value) {
        this.functionName = value;
        return this;
    }

    public String getStartingPosition() {
        return startingPosition;
    }

    public EventSourceMapping setStartingPosition(String value) {
        this.startingPosition = value;
        return this;
    }

    public String getStartingPositionTimestamp() {
        return startingPositionTimestamp;
    }

    public EventSourceMapping setStartingPositionTimestamp(String value) {
        this.startingPositionTimestamp = value;
        return this;
    }

    public String getState() {
        return state;
    }

    public EventSourceMapping setState(String value) {
        this.state = value;
        return this;
    }

    public String getStateTransitionReason() {
        return stateTransitionReason;
    }

    public EventSourceMapping setStateTransitionReason(String value) {
        this.stateTransitionReason = value;
        return this;
    }

    public String getLastProcessingResult() {
        return lastProcessingResult;
    }

    public EventSourceMapping setLastProcessingResult(String value) {
        this.lastProcessingResult = value;
        return this;
    }

    public String getLastModified() {
        return lastModified;
    }

    public EventSourceMapping setLastModified(String value) {
        this.lastModified = value;
        return this;
    }

    public String getWorkspaceID() {
        return workspaceID;
    }

    public EventSourceMapping setWorkspaceID(String value) {
        this.workspaceID = value;
        return this;
    }

    public String getClusterID() {
        return clusterID;
    }

    public EventSourceMapping setClusterID(String value) {
        this.clusterID = value;
        return this;
    }

    public String getConsumerGroupId() {
        return consumerGroupId;
    }

    public EventSourceMapping setConsumerGroupId(String value) {
        this.consumerGroupId = value;
        return this;
    }

    public String getAuthMode() {
        return authMode;
    }

    public EventSourceMapping setAuthMode(String value) {
        this.authMode = value;
        return this;
    }

}
