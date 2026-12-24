package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateEventSourceMappingRequest extends BaseBceRequest {

    /**
    * 函数名称或函数 BRN。
    */
    @JsonProperty("FunctionName")
    private String functionName;

    /**
    * Kafka 或 RocketMQ 消息主题，使用这些事件源时必填。
    */
    @JsonProperty("EventSourceBrn")
    private String eventSourceBrn;

    /**
    * Kafka 或 RocketMQ 消费起点，使用这些事件源时必填。取值为 LATEST 或 TRIM_HORIZON。
    */
    @JsonProperty("StartingPosition")
    private String startingPosition;

    /**
    * 单批消费的最大消息数。RocketMQ 为 1 至 32，其他类型为 1 至 1000。
    */
    @JsonProperty("BatchSize")
    private Integer batchSize;

    /**
    * 是否启用，默认启用。
    */
    @JsonProperty("Enabled")
    private Boolean enabled;

    /**
    * 事件源类型，如 bms、exclusive_kafka、rocketmq 或 datahub_topic。
    */
    @JsonProperty("Type")
    private String type;

    /**
    * 可选时间字段，JSON 值使用 RFC 3339 格式。消费起点由 StartingPosition 指定。
    */
    @JsonProperty("StartingPositionTimestamp")
    private String startingPositionTimestamp;

    /**
    * 集群 ID。专享 Kafka 和 RocketMQ 需指定。
    */
    private String clusterID;

    /**
    * RocketMQ 消费组 ID。使用 RocketMQ 时必填。
    */
    @JsonProperty("ConsumerGroupId")
    private String consumerGroupId;

    /**
    * RocketMQ ACL 用户名。
    */
    @JsonProperty("UserName")
    private String userName;

    /**
    * RocketMQ ACL 密码。
    */
    @JsonProperty("Password")
    private String password;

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
    * DataHub ACL 密码。
    */
    @JsonProperty("ACLPassword")
    private String acLPassword;

    public String getFunctionName() {
        return functionName;
    }

    public CreateEventSourceMappingRequest setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public String getEventSourceBrn() {
        return eventSourceBrn;
    }

    public CreateEventSourceMappingRequest setEventSourceBrn(String eventSourceBrn) {
        this.eventSourceBrn = eventSourceBrn;
        return this;
    }

    public String getStartingPosition() {
        return startingPosition;
    }

    public CreateEventSourceMappingRequest setStartingPosition(String startingPosition) {
        this.startingPosition = startingPosition;
        return this;
    }

    public Integer getBatchSize() {
        return batchSize;
    }

    public CreateEventSourceMappingRequest setBatchSize(Integer batchSize) {
        this.batchSize = batchSize;
        return this;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public CreateEventSourceMappingRequest setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public String getType() {
        return type;
    }

    public CreateEventSourceMappingRequest setType(String type) {
        this.type = type;
        return this;
    }

    public String getStartingPositionTimestamp() {
        return startingPositionTimestamp;
    }

    public CreateEventSourceMappingRequest setStartingPositionTimestamp(String startingPositionTimestamp) {
        this.startingPositionTimestamp = startingPositionTimestamp;
        return this;
    }

    public String getClusterID() {
        return clusterID;
    }

    public CreateEventSourceMappingRequest setClusterID(String clusterID) {
        this.clusterID = clusterID;
        return this;
    }

    public String getConsumerGroupId() {
        return consumerGroupId;
    }

    public CreateEventSourceMappingRequest setConsumerGroupId(String consumerGroupId) {
        this.consumerGroupId = consumerGroupId;
        return this;
    }

    public String getUserName() {
        return userName;
    }

    public CreateEventSourceMappingRequest setUserName(String userName) {
        this.userName = userName;
        return this;
    }

    public String getPassword() {
        return password;
    }

    public CreateEventSourceMappingRequest setPassword(String password) {
        this.password = password;
        return this;
    }

    public String getMetaHostEndpoint() {
        return metaHostEndpoint;
    }

    public CreateEventSourceMappingRequest setMetaHostEndpoint(String metaHostEndpoint) {
        this.metaHostEndpoint = metaHostEndpoint;
        return this;
    }

    public Integer getMetaHostPort() {
        return metaHostPort;
    }

    public CreateEventSourceMappingRequest setMetaHostPort(Integer metaHostPort) {
        this.metaHostPort = metaHostPort;
        return this;
    }

    public String getClusterName() {
        return clusterName;
    }

    public CreateEventSourceMappingRequest setClusterName(String clusterName) {
        this.clusterName = clusterName;
        return this;
    }

    public String getPipeName() {
        return pipeName;
    }

    public CreateEventSourceMappingRequest setPipeName(String pipeName) {
        this.pipeName = pipeName;
        return this;
    }

    public Integer getPipeletNum() {
        return pipeletNum;
    }

    public CreateEventSourceMappingRequest setPipeletNum(Integer pipeletNum) {
        this.pipeletNum = pipeletNum;
        return this;
    }

    public Long getStartPoint() {
        return startPoint;
    }

    public CreateEventSourceMappingRequest setStartPoint(Long startPoint) {
        this.startPoint = startPoint;
        return this;
    }

    public String getAcLName() {
        return acLName;
    }

    public CreateEventSourceMappingRequest setAcLName(String acLName) {
        this.acLName = acLName;
        return this;
    }

    public String getAcLPassword() {
        return acLPassword;
    }

    public CreateEventSourceMappingRequest setAcLPassword(String acLPassword) {
        this.acLPassword = acLPassword;
        return this;
    }

}
