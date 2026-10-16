package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateEventSourceMappingRequest extends BaseBceRequest {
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

    public Integer getBatchSize() {
        return batchSize;
    }

    public CreateEventSourceMappingRequest setBatchSize(Integer value) {
        this.batchSize = value;
        return this;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public CreateEventSourceMappingRequest setEnabled(Boolean value) {
        this.enabled = value;
        return this;
    }

    public String getEventSourceBrn() {
        return eventSourceBrn;
    }

    public CreateEventSourceMappingRequest setEventSourceBrn(String value) {
        this.eventSourceBrn = value;
        return this;
    }

    public String getType() {
        return type;
    }

    public CreateEventSourceMappingRequest setType(String value) {
        this.type = value;
        return this;
    }

    public String getFunctionName() {
        return functionName;
    }

    public CreateEventSourceMappingRequest setFunctionName(String value) {
        this.functionName = value;
        return this;
    }

    public String getStartingPosition() {
        return startingPosition;
    }

    public CreateEventSourceMappingRequest setStartingPosition(String value) {
        this.startingPosition = value;
        return this;
    }

    public Long getStartingPositionTimestamp() {
        return startingPositionTimestamp;
    }

    public CreateEventSourceMappingRequest setStartingPositionTimestamp(Long value) {
        this.startingPositionTimestamp = value;
        return this;
    }

    public String getWorkspaceID() {
        return workspaceID;
    }

    public CreateEventSourceMappingRequest setWorkspaceID(String value) {
        this.workspaceID = value;
        return this;
    }

    public String getClusterID() {
        return clusterID;
    }

    public CreateEventSourceMappingRequest setClusterID(String value) {
        this.clusterID = value;
        return this;
    }

    public String getConsumerGroupId() {
        return consumerGroupId;
    }

    public CreateEventSourceMappingRequest setConsumerGroupId(String value) {
        this.consumerGroupId = value;
        return this;
    }

    public String getUserName() {
        return userName;
    }

    public CreateEventSourceMappingRequest setUserName(String value) {
        this.userName = value;
        return this;
    }

    public String getPassword() {
        return password;
    }

    public CreateEventSourceMappingRequest setPassword(String value) {
        this.password = value;
        return this;
    }

}
