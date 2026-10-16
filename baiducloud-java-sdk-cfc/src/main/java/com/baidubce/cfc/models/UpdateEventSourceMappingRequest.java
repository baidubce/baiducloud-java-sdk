package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateEventSourceMappingRequest extends BaseBceRequest {
    @com.fasterxml.jackson.annotation.JsonIgnore private String uuid;
    @JsonProperty("BatchSize") private Integer batchSize;
    @JsonProperty("Enabled") private Boolean enabled;
    @JsonProperty("EventSourceBrn") private String eventSourceBrn;
    @JsonProperty("Type") private String type;
    @JsonProperty("FunctionName") private String functionName;
    @JsonProperty("StartingPosition") private String startingPosition;
    @JsonProperty("StartingPositionTimestamp") private Long startingPositionTimestamp;
    @JsonProperty("WorkspaceID") private String workspaceID;
    @JsonProperty("ClusterID") private String clusterID;
    @JsonProperty("ConsumerGroupId") private String consumerGroupId;
    @JsonProperty("UserName") private String userName;
    @JsonProperty("Password") private String password;

    public String getUuid() {
        return uuid;
    }

    public UpdateEventSourceMappingRequest setUuid(String value) {
        this.uuid = value;
        return this;
    }

    public Integer getBatchSize() {
        return batchSize;
    }

    public UpdateEventSourceMappingRequest setBatchSize(Integer value) {
        this.batchSize = value;
        return this;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public UpdateEventSourceMappingRequest setEnabled(Boolean value) {
        this.enabled = value;
        return this;
    }

    public String getEventSourceBrn() {
        return eventSourceBrn;
    }

    public UpdateEventSourceMappingRequest setEventSourceBrn(String value) {
        this.eventSourceBrn = value;
        return this;
    }

    public String getType() {
        return type;
    }

    public UpdateEventSourceMappingRequest setType(String value) {
        this.type = value;
        return this;
    }

    public String getFunctionName() {
        return functionName;
    }

    public UpdateEventSourceMappingRequest setFunctionName(String value) {
        this.functionName = value;
        return this;
    }

    public String getStartingPosition() {
        return startingPosition;
    }

    public UpdateEventSourceMappingRequest setStartingPosition(String value) {
        this.startingPosition = value;
        return this;
    }

    public Long getStartingPositionTimestamp() {
        return startingPositionTimestamp;
    }

    public UpdateEventSourceMappingRequest setStartingPositionTimestamp(Long value) {
        this.startingPositionTimestamp = value;
        return this;
    }

    public String getWorkspaceID() {
        return workspaceID;
    }

    public UpdateEventSourceMappingRequest setWorkspaceID(String value) {
        this.workspaceID = value;
        return this;
    }

    public String getClusterID() {
        return clusterID;
    }

    public UpdateEventSourceMappingRequest setClusterID(String value) {
        this.clusterID = value;
        return this;
    }

    public String getConsumerGroupId() {
        return consumerGroupId;
    }

    public UpdateEventSourceMappingRequest setConsumerGroupId(String value) {
        this.consumerGroupId = value;
        return this;
    }

    public String getUserName() {
        return userName;
    }

    public UpdateEventSourceMappingRequest setUserName(String value) {
        this.userName = value;
        return this;
    }

    public String getPassword() {
        return password;
    }

    public UpdateEventSourceMappingRequest setPassword(String value) {
        this.password = value;
        return this;
    }

}
