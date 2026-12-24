package com.baidubce.cfc.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EventSourceMapping {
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

    public EventSourceMapping setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }

    public String getUuid() {
        return this.uuid;
    }

    public EventSourceMapping setBatchSize(Integer batchSize) {
        this.batchSize = batchSize;
        return this;
    }

    public Integer getBatchSize() {
        return this.batchSize;
    }

    public EventSourceMapping setFunctionBrn(String functionBrn) {
        this.functionBrn = functionBrn;
        return this;
    }

    public String getFunctionBrn() {
        return this.functionBrn;
    }

    public EventSourceMapping setFunctionArn(String functionArn) {
        this.functionArn = functionArn;
        return this;
    }

    public String getFunctionArn() {
        return this.functionArn;
    }

    public EventSourceMapping setEventSourceBrn(String eventSourceBrn) {
        this.eventSourceBrn = eventSourceBrn;
        return this;
    }

    public String getEventSourceBrn() {
        return this.eventSourceBrn;
    }

    public EventSourceMapping setEventSourceArn(String eventSourceArn) {
        this.eventSourceArn = eventSourceArn;
        return this;
    }

    public String getEventSourceArn() {
        return this.eventSourceArn;
    }

    public EventSourceMapping setType(String type) {
        this.type = type;
        return this;
    }

    public String getType() {
        return this.type;
    }

    public EventSourceMapping setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public String getFunctionName() {
        return this.functionName;
    }

    public EventSourceMapping setStartingPosition(String startingPosition) {
        this.startingPosition = startingPosition;
        return this;
    }

    public String getStartingPosition() {
        return this.startingPosition;
    }

    public EventSourceMapping setState(String state) {
        this.state = state;
        return this;
    }

    public String getState() {
        return this.state;
    }

    public EventSourceMapping setStateTransitionReason(String stateTransitionReason) {
        this.stateTransitionReason = stateTransitionReason;
        return this;
    }

    public String getStateTransitionReason() {
        return this.stateTransitionReason;
    }

    public EventSourceMapping setLastProcessingResult(String lastProcessingResult) {
        this.lastProcessingResult = lastProcessingResult;
        return this;
    }

    public String getLastProcessingResult() {
        return this.lastProcessingResult;
    }

    public EventSourceMapping setLastModified(String lastModified) {
        this.lastModified = lastModified;
        return this;
    }

    public String getLastModified() {
        return this.lastModified;
    }

    public EventSourceMapping setWorkspaceID(String workspaceID) {
        this.workspaceID = workspaceID;
        return this;
    }

    public String getWorkspaceID() {
        return this.workspaceID;
    }

    public EventSourceMapping setClusterID(String clusterID) {
        this.clusterID = clusterID;
        return this;
    }

    public String getClusterID() {
        return this.clusterID;
    }

    public EventSourceMapping setConsumerGroupId(String consumerGroupId) {
        this.consumerGroupId = consumerGroupId;
        return this;
    }

    public String getConsumerGroupId() {
        return this.consumerGroupId;
    }

    public EventSourceMapping setMetaHostEndpoint(String metaHostEndpoint) {
        this.metaHostEndpoint = metaHostEndpoint;
        return this;
    }

    public String getMetaHostEndpoint() {
        return this.metaHostEndpoint;
    }

    public EventSourceMapping setMetaHostPort(Integer metaHostPort) {
        this.metaHostPort = metaHostPort;
        return this;
    }

    public Integer getMetaHostPort() {
        return this.metaHostPort;
    }

    public EventSourceMapping setClusterName(String clusterName) {
        this.clusterName = clusterName;
        return this;
    }

    public String getClusterName() {
        return this.clusterName;
    }

    public EventSourceMapping setPipeName(String pipeName) {
        this.pipeName = pipeName;
        return this;
    }

    public String getPipeName() {
        return this.pipeName;
    }

    public EventSourceMapping setPipeletNum(Integer pipeletNum) {
        this.pipeletNum = pipeletNum;
        return this;
    }

    public Integer getPipeletNum() {
        return this.pipeletNum;
    }

    public EventSourceMapping setStartPoint(Long startPoint) {
        this.startPoint = startPoint;
        return this;
    }

    public Long getStartPoint() {
        return this.startPoint;
    }

    public EventSourceMapping setAcLName(String acLName) {
        this.acLName = acLName;
        return this;
    }

    public String getAcLName() {
        return this.acLName;
    }

    public EventSourceMapping setAuthMode(String authMode) {
        this.authMode = authMode;
        return this;
    }

    public String getAuthMode() {
        return this.authMode;
    }

    @Override
    public String toString() {
        return "EventSourceMapping{" + "uuid=" + uuid + "\n" + "batchSize=" + batchSize + "\n" + "functionBrn=" + functionBrn + "\n" + "functionArn=" + functionArn + "\n"
                + "eventSourceBrn=" + eventSourceBrn + "\n" + "eventSourceArn=" + eventSourceArn + "\n" + "type=" + type + "\n" + "functionName=" + functionName + "\n"
                + "startingPosition=" + startingPosition + "\n" + "state=" + state + "\n" + "stateTransitionReason=" + stateTransitionReason + "\n" + "lastProcessingResult="
                + lastProcessingResult + "\n" + "lastModified=" + lastModified + "\n" + "workspaceID=" + workspaceID + "\n" + "clusterID=" + clusterID + "\n" + "consumerGroupId="
                + consumerGroupId + "\n" + "metaHostEndpoint=" + metaHostEndpoint + "\n" + "metaHostPort=" + metaHostPort + "\n" + "clusterName=" + clusterName + "\n"
                + "pipeName=" + pipeName + "\n" + "pipeletNum=" + pipeletNum + "\n" + "startPoint=" + startPoint + "\n" + "acLName=" + acLName + "\n" + "authMode=" + authMode
                + "\n" + "}";
    }

}