package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetFunctionConfigurationResponse extends BaseBceResponse {

    /**
    * 函数所属用户的标识。
    */
    @JsonProperty("Uid")
    private String uid;

    /**
    * 函数名称。
    */
    @JsonProperty("FunctionName")
    private String functionName;

    /**
    * 当前函数版本的百度云资源标识。
    */
    @JsonProperty("FunctionBrn")
    private String functionBrn;

    /**
    * 与 FunctionBrn 对应的函数标识。
    */
    @JsonProperty("FunctionArn")
    private String functionArn;

    /**
    * 函数描述。
    */
    @JsonProperty("Description")
    private String description;

    /**
    * 函数所在地域。
    */
    @JsonProperty("Region")
    private String region;

    /**
    * 函数版本。$LATEST 表示当前可编辑的版本，已发布的版本使用数字字符串。
    */
    @JsonProperty("Version")
    private String version;

    /**
    * 发布版本时填写的版本描述。
    */
    @JsonProperty("VersionDesc")
    private String versionDesc;

    /**
    * 函数运行时。
    */
    @JsonProperty("Runtime")
    private String runtime;

    /**
    * 函数入口。
    */
    @JsonProperty("Handler")
    private String handler;

    /**
    * 运行内存，单位为 MB。
    */
    @JsonProperty("MemorySize")
    private Integer memorySize;

    /**
    * 执行超时时间，单位为秒。
    */
    @JsonProperty("Timeout")
    private Integer timeout;

    /**
    * environment
    */
    @JsonProperty("Environment")
    private Environment environment;

    /**
    * 代码包的 SHA-256 摘要。
    */
    @JsonProperty("CodeSha256")
    private String codeSha256;

    /**
    * 代码包大小，单位为字节。
    */
    @JsonProperty("CodeSize")
    private Integer codeSize;

    /**
    * 函数变更标识。
    */
    @JsonProperty("CommitId")
    private String commitId;

    /**
    * 函数更新时间，采用 RFC 3339 格式。
    */
    @JsonProperty("UpdatedAt")
    private String updatedAt;

    /**
    * 最后修改时间，与 UpdatedAt 相同。
    */
    @JsonProperty("LastModified")
    private String lastModified;

    /**
    * 执行函数使用的角色。
    */
    @JsonProperty("Role")
    private String role;

    /**
    * 日志输出类型。
    */
    @JsonProperty("LogType")
    private String logType;

    /**
    * 日志输出位置。
    */
    @JsonProperty("LogBosDir")
    private String logBosDir;

    /**
    * BLS 日志集。
    */
    @JsonProperty("BlsLogSet")
    private String blsLogSet;

    /**
    * 异步调用失败后的死信主题。
    */
    @JsonProperty("DeadLetterTopic")
    private String deadLetterTopic;

    /**
    * 单个函数实例的并发配额。
    */
    @JsonProperty("PodConcurrentQuota")
    private Integer podConcurrentQuota;

    /**
    * 函数所属的服务名称。
    */
    @JsonProperty("ServiceName")
    private String serviceName;

    /**
    * 函数所在的工作空间 ID。
    */
    @JsonProperty("WorkspaceID")
    private String workspaceID;

    public String getUid() {
        return uid;
    }

    public GetFunctionConfigurationResponse setUid(String uid) {
        this.uid = uid;
        return this;
    }

    public String getFunctionName() {
        return functionName;
    }

    public GetFunctionConfigurationResponse setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public String getFunctionBrn() {
        return functionBrn;
    }

    public GetFunctionConfigurationResponse setFunctionBrn(String functionBrn) {
        this.functionBrn = functionBrn;
        return this;
    }

    public String getFunctionArn() {
        return functionArn;
    }

    public GetFunctionConfigurationResponse setFunctionArn(String functionArn) {
        this.functionArn = functionArn;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public GetFunctionConfigurationResponse setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getRegion() {
        return region;
    }

    public GetFunctionConfigurationResponse setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getVersion() {
        return version;
    }

    public GetFunctionConfigurationResponse setVersion(String version) {
        this.version = version;
        return this;
    }

    public String getVersionDesc() {
        return versionDesc;
    }

    public GetFunctionConfigurationResponse setVersionDesc(String versionDesc) {
        this.versionDesc = versionDesc;
        return this;
    }

    public String getRuntime() {
        return runtime;
    }

    public GetFunctionConfigurationResponse setRuntime(String runtime) {
        this.runtime = runtime;
        return this;
    }

    public String getHandler() {
        return handler;
    }

    public GetFunctionConfigurationResponse setHandler(String handler) {
        this.handler = handler;
        return this;
    }

    public Integer getMemorySize() {
        return memorySize;
    }

    public GetFunctionConfigurationResponse setMemorySize(Integer memorySize) {
        this.memorySize = memorySize;
        return this;
    }

    public Integer getTimeout() {
        return timeout;
    }

    public GetFunctionConfigurationResponse setTimeout(Integer timeout) {
        this.timeout = timeout;
        return this;
    }

    public Environment getEnvironment() {
        return environment;
    }

    public GetFunctionConfigurationResponse setEnvironment(Environment environment) {
        this.environment = environment;
        return this;
    }

    public String getCodeSha256() {
        return codeSha256;
    }

    public GetFunctionConfigurationResponse setCodeSha256(String codeSha256) {
        this.codeSha256 = codeSha256;
        return this;
    }

    public Integer getCodeSize() {
        return codeSize;
    }

    public GetFunctionConfigurationResponse setCodeSize(Integer codeSize) {
        this.codeSize = codeSize;
        return this;
    }

    public String getCommitId() {
        return commitId;
    }

    public GetFunctionConfigurationResponse setCommitId(String commitId) {
        this.commitId = commitId;
        return this;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public GetFunctionConfigurationResponse setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public String getLastModified() {
        return lastModified;
    }

    public GetFunctionConfigurationResponse setLastModified(String lastModified) {
        this.lastModified = lastModified;
        return this;
    }

    public String getRole() {
        return role;
    }

    public GetFunctionConfigurationResponse setRole(String role) {
        this.role = role;
        return this;
    }

    public String getLogType() {
        return logType;
    }

    public GetFunctionConfigurationResponse setLogType(String logType) {
        this.logType = logType;
        return this;
    }

    public String getLogBosDir() {
        return logBosDir;
    }

    public GetFunctionConfigurationResponse setLogBosDir(String logBosDir) {
        this.logBosDir = logBosDir;
        return this;
    }

    public String getBlsLogSet() {
        return blsLogSet;
    }

    public GetFunctionConfigurationResponse setBlsLogSet(String blsLogSet) {
        this.blsLogSet = blsLogSet;
        return this;
    }

    public String getDeadLetterTopic() {
        return deadLetterTopic;
    }

    public GetFunctionConfigurationResponse setDeadLetterTopic(String deadLetterTopic) {
        this.deadLetterTopic = deadLetterTopic;
        return this;
    }

    public Integer getPodConcurrentQuota() {
        return podConcurrentQuota;
    }

    public GetFunctionConfigurationResponse setPodConcurrentQuota(Integer podConcurrentQuota) {
        this.podConcurrentQuota = podConcurrentQuota;
        return this;
    }

    public String getServiceName() {
        return serviceName;
    }

    public GetFunctionConfigurationResponse setServiceName(String serviceName) {
        this.serviceName = serviceName;
        return this;
    }

    public String getWorkspaceID() {
        return workspaceID;
    }

    public GetFunctionConfigurationResponse setWorkspaceID(String workspaceID) {
        this.workspaceID = workspaceID;
        return this;
    }

    @Override
    public String toString() {
        return "GetFunctionConfigurationResponse{" + "uid=" + uid + "\n" + "functionName=" + functionName + "\n" + "functionBrn=" + functionBrn + "\n" + "functionArn="
                + functionArn + "\n" + "description=" + description + "\n" + "region=" + region + "\n" + "version=" + version + "\n" + "versionDesc=" + versionDesc + "\n"
                + "runtime=" + runtime + "\n" + "handler=" + handler + "\n" + "memorySize=" + memorySize + "\n" + "timeout=" + timeout + "\n" + "environment=" + environment + "\n"
                + "codeSha256=" + codeSha256 + "\n" + "codeSize=" + codeSize + "\n" + "commitId=" + commitId + "\n" + "updatedAt=" + updatedAt + "\n" + "lastModified="
                + lastModified + "\n" + "role=" + role + "\n" + "logType=" + logType + "\n" + "logBosDir=" + logBosDir + "\n" + "blsLogSet=" + blsLogSet + "\n"
                + "deadLetterTopic=" + deadLetterTopic + "\n" + "podConcurrentQuota=" + podConcurrentQuota + "\n" + "serviceName=" + serviceName + "\n" + "workspaceID="
                + workspaceID + "\n" + "}";
    }

}
