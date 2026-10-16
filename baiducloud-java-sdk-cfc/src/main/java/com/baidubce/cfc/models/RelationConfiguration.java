package com.baidubce.cfc.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RelationConfiguration {
    /**
     * BOS 触发器订阅的资源
     */
    @JsonProperty("Resource")
    private String resource;

    /**
     * BOS 或 CDN 触发器状态，可取 enabled 或 disabled
     */
    @JsonProperty("Status")
    private String status;

    /**
     * 触发器事件类型。BOS 场景可以传入多个事件类型；CDN 场景传入一个事件类型
     */
    @JsonProperty("EventType")
    private Object eventType;

    /**
     * BOS 触发器名称
     */
    @JsonProperty("Name")
    private String name;

    /**
     * HTTP 触发器的 URL 路径
     */
    @JsonProperty("ResourcePath")
    private String resourcePath;

    /**
     * HTTP 触发器的方法，如 GET、HEAD
     */
    @JsonProperty("Method")
    private String method;

    /**
     * HTTP 触发器的身份验证类型，可取 anonymous 或 iam
     */
    @JsonProperty("AuthType")
    private String authType;

    /**
     * HTTP trigger endpoint prefix returned by the service
     */
    @JsonProperty("EndpointPrefix")
    private String endpointPrefix;

    /**
     * BOS object key prefix filter
     */
    @JsonProperty("Prefix")
    private String prefix;

    /**
     * BOS object key suffix filter
     */
    @JsonProperty("Suffix")
    private String suffix;

    /**
     * CDN 触发器的域名列表，事件类型为域名粒度时使用
     */
    @JsonProperty("Domains")
    private List<String> domains;

    /**
     * CDN 触发器的备注信息
     */
    @JsonProperty("Remark")
    private String remark;

    /**
     * Crontab 触发器关联的函数 BRN
     */
    @JsonProperty("Brn")
    private String brn;

    /**
     * Crontab 触发器是否启用，可取 Enabled 或 Disabled
     */
    @JsonProperty("Enabled")
    private String enabled;

    /**
     * Crontab 触发器的输入配置
     */
    @JsonProperty("Input")
    private String input;

    /**
     * Crontab 触发器的计划表达式
     */
    @JsonProperty("ScheduleExpression")
    private String scheduleExpression;

    @JsonProperty("ApiID")
    private String apiID;
    @JsonProperty("ApiName")
    private String apiName;
    @JsonProperty("AuthConfig")
    private String authConfig;
    @JsonProperty("Description")
    private String description;
    @JsonProperty("FunctionBrn")
    private String functionBrn;
    @JsonProperty("GroupID")
    private String groupID;
    @JsonProperty("GroupId")
    private String groupId;
    @JsonProperty("GroupName")
    private String groupName;
    @JsonProperty("DeployStage")
    private String deployStage;
    @JsonProperty("Protocol")
    private String protocol;
    @JsonProperty("StageTag")
    private Object stageTag;
    @JsonProperty("AccessPath")
    private String accessPath;
    @JsonProperty("InstanceId")
    private String instanceId;
    @JsonProperty("McpServiceName")
    private String mcpServiceName;
    @JsonProperty("UpstreamPath")
    private String upstreamPath;
    @JsonProperty("LogStreamName")
    private String logStreamName;
    @JsonProperty("Logrecord")
    private String logrecord;
    @JsonProperty("TriggerInterval")
    private String triggerInterval;

    public RelationConfiguration setResource(String resource) {
        this.resource = resource;
        return this;
    }

    public String getResource() {
        return this.resource;
    }

    public RelationConfiguration setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getStatus() {
        return this.status;
    }

    public RelationConfiguration setEventType(Object eventType) {
        this.eventType = eventType;
        return this;
    }

    public Object getEventType() {
        return this.eventType;
    }

    public RelationConfiguration setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public RelationConfiguration setResourcePath(String resourcePath) {
        this.resourcePath = resourcePath;
        return this;
    }

    public String getResourcePath() {
        return this.resourcePath;
    }

    public RelationConfiguration setMethod(String method) {
        this.method = method;
        return this;
    }

    public String getMethod() {
        return this.method;
    }

    public RelationConfiguration setAuthType(String authType) {
        this.authType = authType;
        return this;
    }

    public String getAuthType() {
        return this.authType;
    }

    public RelationConfiguration setEndpointPrefix(String endpointPrefix) {
        this.endpointPrefix = endpointPrefix;
        return this;
    }

    public String getEndpointPrefix() {
        return this.endpointPrefix;
    }

    public RelationConfiguration setPrefix(String prefix) {
        this.prefix = prefix;
        return this;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public RelationConfiguration setSuffix(String suffix) {
        this.suffix = suffix;
        return this;
    }

    public String getSuffix() {
        return this.suffix;
    }

    public RelationConfiguration setDomains(List<String> domains) {
        this.domains = domains;
        return this;
    }

    public List<String> getDomains() {
        return this.domains;
    }

    public RelationConfiguration setRemark(String remark) {
        this.remark = remark;
        return this;
    }

    public String getRemark() {
        return this.remark;
    }

    public RelationConfiguration setBrn(String brn) {
        this.brn = brn;
        return this;
    }

    public String getBrn() {
        return this.brn;
    }

    public RelationConfiguration setEnabled(String enabled) {
        this.enabled = enabled;
        return this;
    }

    public String getEnabled() {
        return this.enabled;
    }

    public RelationConfiguration setInput(String input) {
        this.input = input;
        return this;
    }

    public String getInput() {
        return this.input;
    }

    public RelationConfiguration setScheduleExpression(String scheduleExpression) {
        this.scheduleExpression = scheduleExpression;
        return this;
    }

    public String getScheduleExpression() {
        return this.scheduleExpression;
    }

    public RelationConfiguration setApiID(String value) {
        this.apiID = value;
        return this;
    }

    public String getApiID() {
        return this.apiID;
    }

    public RelationConfiguration setApiName(String value) {
        this.apiName = value;
        return this;
    }

    public String getApiName() {
        return this.apiName;
    }

    public RelationConfiguration setAuthConfig(String value) {
        this.authConfig = value;
        return this;
    }

    public String getAuthConfig() {
        return this.authConfig;
    }

    public RelationConfiguration setDescription(String value) {
        this.description = value;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public RelationConfiguration setFunctionBrn(String value) {
        this.functionBrn = value;
        return this;
    }

    public String getFunctionBrn() {
        return this.functionBrn;
    }

    public RelationConfiguration setGroupID(String value) {
        this.groupID = value;
        return this;
    }

    public String getGroupID() {
        return this.groupID;
    }

    public RelationConfiguration setGroupId(String value) {
        this.groupId = value;
        return this;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public RelationConfiguration setGroupName(String value) {
        this.groupName = value;
        return this;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public RelationConfiguration setDeployStage(String value) {
        this.deployStage = value;
        return this;
    }

    public String getDeployStage() {
        return this.deployStage;
    }

    public RelationConfiguration setProtocol(String value) {
        this.protocol = value;
        return this;
    }

    public String getProtocol() {
        return this.protocol;
    }

    public RelationConfiguration setStageTag(Object value) {
        this.stageTag = value;
        return this;
    }

    public Object getStageTag() {
        return this.stageTag;
    }

    public RelationConfiguration setAccessPath(String value) {
        this.accessPath = value;
        return this;
    }

    public String getAccessPath() {
        return this.accessPath;
    }

    public RelationConfiguration setInstanceId(String value) {
        this.instanceId = value;
        return this;
    }

    public String getInstanceId() {
        return this.instanceId;
    }

    public RelationConfiguration setMcpServiceName(String value) {
        this.mcpServiceName = value;
        return this;
    }

    public String getMcpServiceName() {
        return this.mcpServiceName;
    }

    public RelationConfiguration setUpstreamPath(String value) {
        this.upstreamPath = value;
        return this;
    }

    public String getUpstreamPath() {
        return this.upstreamPath;
    }

    public RelationConfiguration setLogStreamName(String value) {
        this.logStreamName = value;
        return this;
    }

    public String getLogStreamName() {
        return this.logStreamName;
    }

    public RelationConfiguration setLogrecord(String value) {
        this.logrecord = value;
        return this;
    }

    public String getLogrecord() {
        return this.logrecord;
    }

    public RelationConfiguration setTriggerInterval(String value) {
        this.triggerInterval = value;
        return this;
    }

    public String getTriggerInterval() {
        return this.triggerInterval;
    }


    @Override
    public String toString() {
        return "RelationConfiguration{" + "resource=" + resource + "\n" + "status=" + status + "\n" + "eventType=" + eventType + "\n" + "name=" + name + "\n" + "resourcePath="
                + resourcePath + "\n" + "method=" + method + "\n" + "authType=" + authType + "\n" + "domains=" + domains + "\n" + "remark=" + remark + "\n" + "brn=" + brn + "\n"
                + "enabled=" + enabled + "\n" + "input=" + input + "\n" + "scheduleExpression=" + scheduleExpression + "\n" + "}";
    }

}
