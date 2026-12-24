package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetEventSourceMappingResponse extends BaseBceResponse {

    /**
    * 事件源映射唯一标识。
    */
    @JsonProperty("UUID")
    private String uuid;

    /**
    * 单批消费的最大消息数。
    */
    @JsonProperty("BatchSize")
    private Integer batchSize;

    /**
    * 所关联函数的 BRN。
    */
    @JsonProperty("FunctionBrn")
    private String functionBrn;

    /**
    * 所关联函数的 ARN，值与 FunctionBrn 一致。
    */
    @JsonProperty("FunctionArn")
    private String functionArn;

    /**
    * 事件源标识，如消息主题。
    */
    @JsonProperty("EventSourceBrn")
    private String eventSourceBrn;

    /**
    * 事件源 ARN，值与 EventSourceBrn 一致。
    */
    @JsonProperty("EventSourceArn")
    private String eventSourceArn;

    /**
    * 事件源类型。
    */
    @JsonProperty("Type")
    private String type;

    /**
    * 所关联函数的名称。
    */
    @JsonProperty("FunctionName")
    private String functionName;

    /**
    * 消费起点。部分事件源类型会省略。
    */
    @JsonProperty("StartingPosition")
    private String startingPosition;

    /**
    * 映射状态，取值 Enabled 或 Disabled。
    */
    @JsonProperty("State")
    private String state;

    /**
    * 状态变化原因。
    */
    @JsonProperty("StateTransitionReason")
    private String stateTransitionReason;

    /**
    * 最近一次处理结果。
    */
    @JsonProperty("LastProcessingResult")
    private String lastProcessingResult;

    /**
    * 最近修改时间，使用 RFC 3339 格式。
    */
    @JsonProperty("LastModified")
    private String lastModified;

    /**
    * 关联的工作空间 ID。
    */
    @JsonProperty("WorkspaceID")
    private String workspaceID;

    /**
    * 消息服务集群 ID。
    */
    private String clusterID;

    /**
    * 消费组 ID。
    */
    @JsonProperty("ConsumerGroupId")
    private String consumerGroupId;

    /**
    * DataHub 的 MetaHost 接入点。
    */
    @JsonProperty("MetaHostEndpoint")
    private String metaHostEndpoint;

    /**
    * DataHub 的 MetaHost 端口。
    */
    @JsonProperty("MetaHostPort")
    private Integer metaHostPort;

    /**
    * DataHub 集群名称。
    */
    @JsonProperty("ClusterName")
    private String clusterName;

    /**
    * DataHub Pipe 名称。
    */
    @JsonProperty("PipeName")
    private String pipeName;

    /**
    * DataHub 订阅的 Pipelet 数量。范围为 1 至 100。
    */
    @JsonProperty("PipeletNum")
    private Integer pipeletNum;

    /**
    * DataHub 起始消费位置。-1 为最新消息，-2 为最早消息，也可传正整数消息 ID。
    */
    @JsonProperty("StartPoint")
    private Long startPoint;

    /**
    * DataHub ACL 用户名。
    */
    @JsonProperty("ACLName")
    private String acLName;

    /**
    * RocketMQ 认证方式，取值 acl 或 none。其他类型返回空字符串。
    */
    @JsonProperty("AuthMode")
    private String authMode;

    public String getUuid() {
        return uuid;
    }

    public GetEventSourceMappingResponse setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }

    public Integer getBatchSize() {
        return batchSize;
    }

    public GetEventSourceMappingResponse setBatchSize(Integer batchSize) {
        this.batchSize = batchSize;
        return this;
    }

    public String getFunctionBrn() {
        return functionBrn;
    }

    public GetEventSourceMappingResponse setFunctionBrn(String functionBrn) {
        this.functionBrn = functionBrn;
        return this;
    }

    public String getFunctionArn() {
        return functionArn;
    }

    public GetEventSourceMappingResponse setFunctionArn(String functionArn) {
        this.functionArn = functionArn;
        return this;
    }

    public String getEventSourceBrn() {
        return eventSourceBrn;
    }

    public GetEventSourceMappingResponse setEventSourceBrn(String eventSourceBrn) {
        this.eventSourceBrn = eventSourceBrn;
        return this;
    }

    public String getEventSourceArn() {
        return eventSourceArn;
    }

    public GetEventSourceMappingResponse setEventSourceArn(String eventSourceArn) {
        this.eventSourceArn = eventSourceArn;
        return this;
    }

    public String getType() {
        return type;
    }

    public GetEventSourceMappingResponse setType(String type) {
        this.type = type;
        return this;
    }

    public String getFunctionName() {
        return functionName;
    }

    public GetEventSourceMappingResponse setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public String getStartingPosition() {
        return startingPosition;
    }

    public GetEventSourceMappingResponse setStartingPosition(String startingPosition) {
        this.startingPosition = startingPosition;
        return this;
    }

    public String getState() {
        return state;
    }

    public GetEventSourceMappingResponse setState(String state) {
        this.state = state;
        return this;
    }

    public String getStateTransitionReason() {
        return stateTransitionReason;
    }

    public GetEventSourceMappingResponse setStateTransitionReason(String stateTransitionReason) {
        this.stateTransitionReason = stateTransitionReason;
        return this;
    }

    public String getLastProcessingResult() {
        return lastProcessingResult;
    }

    public GetEventSourceMappingResponse setLastProcessingResult(String lastProcessingResult) {
        this.lastProcessingResult = lastProcessingResult;
        return this;
    }

    public String getLastModified() {
        return lastModified;
    }

    public GetEventSourceMappingResponse setLastModified(String lastModified) {
        this.lastModified = lastModified;
        return this;
    }

    public String getWorkspaceID() {
        return workspaceID;
    }

    public GetEventSourceMappingResponse setWorkspaceID(String workspaceID) {
        this.workspaceID = workspaceID;
        return this;
    }

    public String getClusterID() {
        return clusterID;
    }

    public GetEventSourceMappingResponse setClusterID(String clusterID) {
        this.clusterID = clusterID;
        return this;
    }

    public String getConsumerGroupId() {
        return consumerGroupId;
    }

    public GetEventSourceMappingResponse setConsumerGroupId(String consumerGroupId) {
        this.consumerGroupId = consumerGroupId;
        return this;
    }

    public String getMetaHostEndpoint() {
        return metaHostEndpoint;
    }

    public GetEventSourceMappingResponse setMetaHostEndpoint(String metaHostEndpoint) {
        this.metaHostEndpoint = metaHostEndpoint;
        return this;
    }

    public Integer getMetaHostPort() {
        return metaHostPort;
    }

    public GetEventSourceMappingResponse setMetaHostPort(Integer metaHostPort) {
        this.metaHostPort = metaHostPort;
        return this;
    }

    public String getClusterName() {
        return clusterName;
    }

    public GetEventSourceMappingResponse setClusterName(String clusterName) {
        this.clusterName = clusterName;
        return this;
    }

    public String getPipeName() {
        return pipeName;
    }

    public GetEventSourceMappingResponse setPipeName(String pipeName) {
        this.pipeName = pipeName;
        return this;
    }

    public Integer getPipeletNum() {
        return pipeletNum;
    }

    public GetEventSourceMappingResponse setPipeletNum(Integer pipeletNum) {
        this.pipeletNum = pipeletNum;
        return this;
    }

    public Long getStartPoint() {
        return startPoint;
    }

    public GetEventSourceMappingResponse setStartPoint(Long startPoint) {
        this.startPoint = startPoint;
        return this;
    }

    public String getAcLName() {
        return acLName;
    }

    public GetEventSourceMappingResponse setAcLName(String acLName) {
        this.acLName = acLName;
        return this;
    }

    public String getAuthMode() {
        return authMode;
    }

    public GetEventSourceMappingResponse setAuthMode(String authMode) {
        this.authMode = authMode;
        return this;
    }

    @Override
    public String toString() {
        return "GetEventSourceMappingResponse{" + "uuid=" + uuid + "\n" + "batchSize=" + batchSize + "\n" + "functionBrn=" + functionBrn + "\n" + "functionArn=" + functionArn
                + "\n" + "eventSourceBrn=" + eventSourceBrn + "\n" + "eventSourceArn=" + eventSourceArn + "\n" + "type=" + type + "\n" + "functionName=" + functionName + "\n"
                + "startingPosition=" + startingPosition + "\n" + "state=" + state + "\n" + "stateTransitionReason=" + stateTransitionReason + "\n" + "lastProcessingResult="
                + lastProcessingResult + "\n" + "lastModified=" + lastModified + "\n" + "workspaceID=" + workspaceID + "\n" + "clusterID=" + clusterID + "\n" + "consumerGroupId="
                + consumerGroupId + "\n" + "metaHostEndpoint=" + metaHostEndpoint + "\n" + "metaHostPort=" + metaHostPort + "\n" + "clusterName=" + clusterName + "\n"
                + "pipeName=" + pipeName + "\n" + "pipeletNum=" + pipeletNum + "\n" + "startPoint=" + startPoint + "\n" + "acLName=" + acLName + "\n" + "authMode=" + authMode
                + "\n" + "}";
    }

}
