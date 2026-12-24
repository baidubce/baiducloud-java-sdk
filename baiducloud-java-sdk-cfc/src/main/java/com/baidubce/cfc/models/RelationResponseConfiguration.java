package com.baidubce.cfc.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class RelationResponseConfiguration {
    /**
     * 触发器名称。API Gateway 写入时使用 API 名称，须与 Source 中的名称一致，长度为 4 至 100 个字符，以中文或英文字母开头，后续可用中文、英文字母、数字和下划线。
     */
    @JsonProperty("Name")
    private String name;

    /**
     * API Gateway 分组 ID。创建或更新时须与 Source 中的分组 ID 一致，查询时原样返回。
     */
    @JsonProperty("GroupID")
    private String groupID;

    /**
     * API Gateway 查询返回的 API 名称。写入时使用 Name。
     */
    @JsonProperty("ApiName")
    private String apiName;

    /**
     * API Gateway 查询返回的 API 标识。
     */
    @JsonProperty("ApiID")
    private String apiID;

    /**
     * API Gateway 分组名称。
     */
    @JsonProperty("GroupName")
    private String groupName;

    /**
     * 目标函数 BRN。API Gateway 从 Target 取得该值。
     */
    @JsonProperty("FunctionBrn")
    private String functionBrn;

    /**
     * HTTP 请求方法。API Gateway 可指定 GET、POST、PUT、DELETE、PATCH、OPTIONS、HEAD、CONNECT、TRACE 或 ANY。
     */
    @JsonProperty("Method")
    private String method;

    /**
     * API Gateway 的认证方式，支持 ANONYMOUS 和 APP。
     */
    @JsonProperty("AuthConfig")
    private String authConfig;

    /**
     * API Gateway 使用的请求协议。
     */
    @JsonProperty("Protocol")
    private String protocol;

    /**
     * API Gateway 的目标部署阶段。
     */
    @JsonProperty("DeployStage")
    private String deployStage;

    /**
     * API Gateway 查询返回的已部署阶段标签列表。
     */
    @JsonProperty("StageTag")
    private List<String> stageTag;

    /**
     * 触发器的访问域名前缀。
     */
    @JsonProperty("EndpointPrefix")
    private String endpointPrefix;

    /**
     * 网关接口或服务描述。
     */
    @JsonProperty("Description")
    private String description;

    /**
     * HTTP 或 API Gateway 的请求路径。
     */
    @JsonProperty("ResourcePath")
    private String resourcePath;

    /**
     * HTTP 触发器的认证方式。根据认证方式填写 JwtConfig 或 BearerConfig。
     */
    @JsonProperty("AuthType")
    private String authType;

    /**
     * HTTP 触发器是否按二进制处理输入。
     */
    @JsonProperty("IsBinary")
    private Boolean isBinary;

    /**
     * HTTP 触发器是否禁止公网访问。
     */
    @JsonProperty("InternetForbidden")
    private Boolean internetForbidden;

    /**
     * jwtConfig
     */
    @JsonProperty("JwtConfig")
    private TriggerJwtConfig jwtConfig;

    /**
     * bearerConfig
     */
    @JsonProperty("BearerConfig")
    private TriggerBearerConfig bearerConfig;

    /**
     * HTTP 触发器或定时规则的 BRN。
     */
    @JsonProperty("Brn")
    private String brn;

    /**
     * 按触发源填写。BOS 使用字符串数组，CDN 和 CFC Edge 使用单个字符串。请直接传事件类型或数组。
     */
    @JsonProperty("EventType")
    private Object eventType;

    /**
     * BOS 事件对应的资源范围。
     */
    @JsonProperty("Resource")
    private String resource;

    /**
     * BOS 或 CDN 触发器的状态。
     */
    @JsonProperty("Status")
    private String status;

    /**
     * BOS 对象键的前缀筛选条件。
     */
    @JsonProperty("Prefix")
    private String prefix;

    /**
     * BOS 对象键的后缀筛选条件。
     */
    @JsonProperty("Suffix")
    private String suffix;

    /**
     * CDN 触发域名或 AI 网关的自定义域名列表。
     */
    @JsonProperty("Domains")
    private List<String> domains;

    /**
     * CFC Edge 触发域名。
     */
    @JsonProperty("Domain")
    private String domain;

    /**
     * CFC Edge 触发路径。
     */
    @JsonProperty("Path")
    private String path;

    /**
     * 触发器备注。
     */
    @JsonProperty("Remark")
    private String remark;

    /**
     * 定时触发器规则的唯一标识。查询时可从 Data.UUID 读取，更新时使用外层 RelationId。
     */
    @JsonProperty("UUID")
    private String uuid;

    /**
     * 定时触发器的启用状态，取值为字符串 Enabled 或 Disabled。
     */
    @JsonProperty("Enabled")
    private String enabled;

    /**
     * 定时触发器传递给函数的事件文本。
     */
    @JsonProperty("Input")
    private String input;

    /**
     * 定时触发规则，支持 cron 和 rate 表达式。
     */
    @JsonProperty("ScheduleExpression")
    private String scheduleExpression;

    /**
     * AI 网关实例 ID。
     */
    @JsonProperty("InstanceId")
    private String instanceId;

    /**
     * AI 网关的 MCP 服务名称。
     */
    @JsonProperty("McpServiceName")
    private String mcpServiceName;

    /**
     * AI 网关对外提供服务的路径，同一实例内唯一。
     */
    @JsonProperty("AccessPath")
    private String accessPath;

    /**
     * 函数实例中提供服务的路径。
     */
    @JsonProperty("UpstreamPath")
    private String upstreamPath;

    /**
     * AI 网关是否启用认证。
     */
    @JsonProperty("AuthEnabled")
    private Boolean authEnabled;

    /**
     * AI 网关允许访问服务的消费者列表。
     */
    @JsonProperty("AllowedConsumers")
    private List<String> allowedConsumers;

    /**
     * MCP 服务类型。
     */
    @JsonProperty("McpServiceType")
    private String mcpServiceType;

    /**
     * MCP 服务传输协议。
     */
    @JsonProperty("McpProtocol")
    private String mcpProtocol;

    /**
     * AI 网关查询返回的 MCP 服务主机列表。
     */
    @JsonProperty("McpServerHosts")
    private List<String> mcpServerHosts;

    /**
     * AI 网关服务的创建时间。
     */
    @JsonProperty("CreateTime")
    private String createTime;

    /**
     * BLS 日志流名称。
     */
    @JsonProperty("LogStreamName")
    private String logStreamName;

    /**
     * BLS 日志集标识。
     */
    @JsonProperty("Logrecord")
    private String logrecord;

    /**
     * BLS 触发间隔，单位为分钟，按字符串传入。
     */
    @JsonProperty("TriggerInterval")
    private String triggerInterval;

    public RelationResponseConfiguration setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public RelationResponseConfiguration setGroupID(String groupID) {
        this.groupID = groupID;
        return this;
    }

    public String getGroupID() {
        return this.groupID;
    }

    public RelationResponseConfiguration setApiName(String apiName) {
        this.apiName = apiName;
        return this;
    }

    public String getApiName() {
        return this.apiName;
    }

    public RelationResponseConfiguration setApiID(String apiID) {
        this.apiID = apiID;
        return this;
    }

    public String getApiID() {
        return this.apiID;
    }

    public RelationResponseConfiguration setGroupName(String groupName) {
        this.groupName = groupName;
        return this;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public RelationResponseConfiguration setFunctionBrn(String functionBrn) {
        this.functionBrn = functionBrn;
        return this;
    }

    public String getFunctionBrn() {
        return this.functionBrn;
    }

    public RelationResponseConfiguration setMethod(String method) {
        this.method = method;
        return this;
    }

    public String getMethod() {
        return this.method;
    }

    public RelationResponseConfiguration setAuthConfig(String authConfig) {
        this.authConfig = authConfig;
        return this;
    }

    public String getAuthConfig() {
        return this.authConfig;
    }

    public RelationResponseConfiguration setProtocol(String protocol) {
        this.protocol = protocol;
        return this;
    }

    public String getProtocol() {
        return this.protocol;
    }

    public RelationResponseConfiguration setDeployStage(String deployStage) {
        this.deployStage = deployStage;
        return this;
    }

    public String getDeployStage() {
        return this.deployStage;
    }

    public RelationResponseConfiguration setStageTag(List<String> stageTag) {
        this.stageTag = stageTag;
        return this;
    }

    public List<String> getStageTag() {
        return this.stageTag;
    }

    public RelationResponseConfiguration setEndpointPrefix(String endpointPrefix) {
        this.endpointPrefix = endpointPrefix;
        return this;
    }

    public String getEndpointPrefix() {
        return this.endpointPrefix;
    }

    public RelationResponseConfiguration setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public RelationResponseConfiguration setResourcePath(String resourcePath) {
        this.resourcePath = resourcePath;
        return this;
    }

    public String getResourcePath() {
        return this.resourcePath;
    }

    public RelationResponseConfiguration setAuthType(String authType) {
        this.authType = authType;
        return this;
    }

    public String getAuthType() {
        return this.authType;
    }

    public RelationResponseConfiguration setIsBinary(Boolean isBinary) {
        this.isBinary = isBinary;
        return this;
    }

    public Boolean getIsBinary() {
        return this.isBinary;
    }

    public RelationResponseConfiguration setInternetForbidden(Boolean internetForbidden) {
        this.internetForbidden = internetForbidden;
        return this;
    }

    public Boolean getInternetForbidden() {
        return this.internetForbidden;
    }

    public RelationResponseConfiguration setJwtConfig(TriggerJwtConfig jwtConfig) {
        this.jwtConfig = jwtConfig;
        return this;
    }

    public TriggerJwtConfig getJwtConfig() {
        return this.jwtConfig;
    }

    public RelationResponseConfiguration setBearerConfig(TriggerBearerConfig bearerConfig) {
        this.bearerConfig = bearerConfig;
        return this;
    }

    public TriggerBearerConfig getBearerConfig() {
        return this.bearerConfig;
    }

    public RelationResponseConfiguration setBrn(String brn) {
        this.brn = brn;
        return this;
    }

    public String getBrn() {
        return this.brn;
    }

    public RelationResponseConfiguration setEventType(Object eventType) {
        this.eventType = eventType;
        return this;
    }

    public Object getEventType() {
        return this.eventType;
    }

    public RelationResponseConfiguration setResource(String resource) {
        this.resource = resource;
        return this;
    }

    public String getResource() {
        return this.resource;
    }

    public RelationResponseConfiguration setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getStatus() {
        return this.status;
    }

    public RelationResponseConfiguration setPrefix(String prefix) {
        this.prefix = prefix;
        return this;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public RelationResponseConfiguration setSuffix(String suffix) {
        this.suffix = suffix;
        return this;
    }

    public String getSuffix() {
        return this.suffix;
    }

    public RelationResponseConfiguration setDomains(List<String> domains) {
        this.domains = domains;
        return this;
    }

    public List<String> getDomains() {
        return this.domains;
    }

    public RelationResponseConfiguration setDomain(String domain) {
        this.domain = domain;
        return this;
    }

    public String getDomain() {
        return this.domain;
    }

    public RelationResponseConfiguration setPath(String path) {
        this.path = path;
        return this;
    }

    public String getPath() {
        return this.path;
    }

    public RelationResponseConfiguration setRemark(String remark) {
        this.remark = remark;
        return this;
    }

    public String getRemark() {
        return this.remark;
    }

    public RelationResponseConfiguration setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }

    public String getUuid() {
        return this.uuid;
    }

    public RelationResponseConfiguration setEnabled(String enabled) {
        this.enabled = enabled;
        return this;
    }

    public String getEnabled() {
        return this.enabled;
    }

    public RelationResponseConfiguration setInput(String input) {
        this.input = input;
        return this;
    }

    public String getInput() {
        return this.input;
    }

    public RelationResponseConfiguration setScheduleExpression(String scheduleExpression) {
        this.scheduleExpression = scheduleExpression;
        return this;
    }

    public String getScheduleExpression() {
        return this.scheduleExpression;
    }

    public RelationResponseConfiguration setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }

    public String getInstanceId() {
        return this.instanceId;
    }

    public RelationResponseConfiguration setMcpServiceName(String mcpServiceName) {
        this.mcpServiceName = mcpServiceName;
        return this;
    }

    public String getMcpServiceName() {
        return this.mcpServiceName;
    }

    public RelationResponseConfiguration setAccessPath(String accessPath) {
        this.accessPath = accessPath;
        return this;
    }

    public String getAccessPath() {
        return this.accessPath;
    }

    public RelationResponseConfiguration setUpstreamPath(String upstreamPath) {
        this.upstreamPath = upstreamPath;
        return this;
    }

    public String getUpstreamPath() {
        return this.upstreamPath;
    }

    public RelationResponseConfiguration setAuthEnabled(Boolean authEnabled) {
        this.authEnabled = authEnabled;
        return this;
    }

    public Boolean getAuthEnabled() {
        return this.authEnabled;
    }

    public RelationResponseConfiguration setAllowedConsumers(List<String> allowedConsumers) {
        this.allowedConsumers = allowedConsumers;
        return this;
    }

    public List<String> getAllowedConsumers() {
        return this.allowedConsumers;
    }

    public RelationResponseConfiguration setMcpServiceType(String mcpServiceType) {
        this.mcpServiceType = mcpServiceType;
        return this;
    }

    public String getMcpServiceType() {
        return this.mcpServiceType;
    }

    public RelationResponseConfiguration setMcpProtocol(String mcpProtocol) {
        this.mcpProtocol = mcpProtocol;
        return this;
    }

    public String getMcpProtocol() {
        return this.mcpProtocol;
    }

    public RelationResponseConfiguration setMcpServerHosts(List<String> mcpServerHosts) {
        this.mcpServerHosts = mcpServerHosts;
        return this;
    }

    public List<String> getMcpServerHosts() {
        return this.mcpServerHosts;
    }

    public RelationResponseConfiguration setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public RelationResponseConfiguration setLogStreamName(String logStreamName) {
        this.logStreamName = logStreamName;
        return this;
    }

    public String getLogStreamName() {
        return this.logStreamName;
    }

    public RelationResponseConfiguration setLogrecord(String logrecord) {
        this.logrecord = logrecord;
        return this;
    }

    public String getLogrecord() {
        return this.logrecord;
    }

    public RelationResponseConfiguration setTriggerInterval(String triggerInterval) {
        this.triggerInterval = triggerInterval;
        return this;
    }

    public String getTriggerInterval() {
        return this.triggerInterval;
    }

    @Override
    public String toString() {
        return "RelationResponseConfiguration{" + "name=" + name + "\n" + "groupID=" + groupID + "\n" + "apiName=" + apiName + "\n" + "apiID=" + apiID + "\n" + "groupName="
                + groupName + "\n" + "functionBrn=" + functionBrn + "\n" + "method=" + method + "\n" + "authConfig=" + authConfig + "\n" + "protocol=" + protocol + "\n"
                + "deployStage=" + deployStage + "\n" + "stageTag=" + stageTag + "\n" + "endpointPrefix=" + endpointPrefix + "\n" + "description=" + description + "\n"
                + "resourcePath=" + resourcePath + "\n" + "authType=" + authType + "\n" + "isBinary=" + isBinary + "\n" + "internetForbidden=" + internetForbidden + "\n"
                + "jwtConfig=" + jwtConfig + "\n" + "bearerConfig=" + bearerConfig + "\n" + "brn=" + brn + "\n" + "eventType=" + eventType + "\n" + "resource=" + resource + "\n"
                + "status=" + status + "\n" + "prefix=" + prefix + "\n" + "suffix=" + suffix + "\n" + "domains=" + domains + "\n" + "domain=" + domain + "\n" + "path=" + path
                + "\n" + "remark=" + remark + "\n" + "uuid=" + uuid + "\n" + "enabled=" + enabled + "\n" + "input=" + input + "\n" + "scheduleExpression=" + scheduleExpression
                + "\n" + "instanceId=" + instanceId + "\n" + "mcpServiceName=" + mcpServiceName + "\n" + "accessPath=" + accessPath + "\n" + "upstreamPath=" + upstreamPath + "\n"
                + "authEnabled=" + authEnabled + "\n" + "allowedConsumers=" + allowedConsumers + "\n" + "mcpServiceType=" + mcpServiceType + "\n" + "mcpProtocol=" + mcpProtocol
                + "\n" + "mcpServerHosts=" + mcpServerHosts + "\n" + "createTime=" + createTime + "\n" + "logStreamName=" + logStreamName + "\n" + "logrecord=" + logrecord + "\n"
                + "triggerInterval=" + triggerInterval + "\n" + "}";
    }

}