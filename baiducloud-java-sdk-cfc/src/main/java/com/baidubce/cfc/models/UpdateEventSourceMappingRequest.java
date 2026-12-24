package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateEventSourceMappingRequest extends BaseBceRequest {

    /**
    * UUID
    */
    @JsonIgnore
    private String UUID;

    /**
    * 单批消费的最大消息数。RocketMQ 为 1 至 32，其他类型为 1 至 1000。
    */
    @JsonProperty("BatchSize")
    private Integer batchSize;

    /**
    * 是否启用。省略时保持原设置。
    */
    @JsonProperty("Enabled")
    private Boolean enabled;

    /**
    * 新的函数名称或函数 BRN。省略时保留原函数。DataHub 必须提供完整配置。
    */
    @JsonProperty("FunctionName")
    private String functionName;

    /**
    * 事件源标识。DataHub 根据 Pipe 配置生成该值。
    */
    @JsonProperty("EventSourceBrn")
    private String eventSourceBrn;

    /**
    * 用于校验 BatchSize 的事件源类型。更新 RocketMQ 映射时传 rocketmq。
    */
    @JsonProperty("Type")
    private String type;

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

    public String getUUID() {
        return UUID;
    }

    public UpdateEventSourceMappingRequest setUUID(String UUID) {
        this.UUID = UUID;
        return this;
    }

    public Integer getBatchSize() {
        return batchSize;
    }

    public UpdateEventSourceMappingRequest setBatchSize(Integer batchSize) {
        this.batchSize = batchSize;
        return this;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public UpdateEventSourceMappingRequest setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public String getFunctionName() {
        return functionName;
    }

    public UpdateEventSourceMappingRequest setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public String getEventSourceBrn() {
        return eventSourceBrn;
    }

    public UpdateEventSourceMappingRequest setEventSourceBrn(String eventSourceBrn) {
        this.eventSourceBrn = eventSourceBrn;
        return this;
    }

    public String getType() {
        return type;
    }

    public UpdateEventSourceMappingRequest setType(String type) {
        this.type = type;
        return this;
    }

    public String getMetaHostEndpoint() {
        return metaHostEndpoint;
    }

    public UpdateEventSourceMappingRequest setMetaHostEndpoint(String metaHostEndpoint) {
        this.metaHostEndpoint = metaHostEndpoint;
        return this;
    }

    public Integer getMetaHostPort() {
        return metaHostPort;
    }

    public UpdateEventSourceMappingRequest setMetaHostPort(Integer metaHostPort) {
        this.metaHostPort = metaHostPort;
        return this;
    }

    public String getClusterName() {
        return clusterName;
    }

    public UpdateEventSourceMappingRequest setClusterName(String clusterName) {
        this.clusterName = clusterName;
        return this;
    }

    public String getPipeName() {
        return pipeName;
    }

    public UpdateEventSourceMappingRequest setPipeName(String pipeName) {
        this.pipeName = pipeName;
        return this;
    }

    public Integer getPipeletNum() {
        return pipeletNum;
    }

    public UpdateEventSourceMappingRequest setPipeletNum(Integer pipeletNum) {
        this.pipeletNum = pipeletNum;
        return this;
    }

    public Long getStartPoint() {
        return startPoint;
    }

    public UpdateEventSourceMappingRequest setStartPoint(Long startPoint) {
        this.startPoint = startPoint;
        return this;
    }

    public String getAcLName() {
        return acLName;
    }

    public UpdateEventSourceMappingRequest setAcLName(String acLName) {
        this.acLName = acLName;
        return this;
    }

    public String getAcLPassword() {
        return acLPassword;
    }

    public UpdateEventSourceMappingRequest setAcLPassword(String acLPassword) {
        this.acLPassword = acLPassword;
        return this;
    }

}
