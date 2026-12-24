package com.baidubce.cfc.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class FunctionConfiguration {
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
     * vpcConfig
     */
    @JsonProperty("VpcConfig")
    private VpcConfig vpcConfig;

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

    public FunctionConfiguration setUid(String uid) {
        this.uid = uid;
        return this;
    }

    public String getUid() {
        return this.uid;
    }

    public FunctionConfiguration setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public String getFunctionName() {
        return this.functionName;
    }

    public FunctionConfiguration setFunctionBrn(String functionBrn) {
        this.functionBrn = functionBrn;
        return this;
    }

    public String getFunctionBrn() {
        return this.functionBrn;
    }

    public FunctionConfiguration setFunctionArn(String functionArn) {
        this.functionArn = functionArn;
        return this;
    }

    public String getFunctionArn() {
        return this.functionArn;
    }

    public FunctionConfiguration setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public FunctionConfiguration setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getRegion() {
        return this.region;
    }

    public FunctionConfiguration setVersion(String version) {
        this.version = version;
        return this;
    }

    public String getVersion() {
        return this.version;
    }

    public FunctionConfiguration setVersionDesc(String versionDesc) {
        this.versionDesc = versionDesc;
        return this;
    }

    public String getVersionDesc() {
        return this.versionDesc;
    }

    public FunctionConfiguration setRuntime(String runtime) {
        this.runtime = runtime;
        return this;
    }

    public String getRuntime() {
        return this.runtime;
    }

    public FunctionConfiguration setHandler(String handler) {
        this.handler = handler;
        return this;
    }

    public String getHandler() {
        return this.handler;
    }

    public FunctionConfiguration setMemorySize(Integer memorySize) {
        this.memorySize = memorySize;
        return this;
    }

    public Integer getMemorySize() {
        return this.memorySize;
    }

    public FunctionConfiguration setTimeout(Integer timeout) {
        this.timeout = timeout;
        return this;
    }

    public Integer getTimeout() {
        return this.timeout;
    }

    public FunctionConfiguration setEnvironment(Environment environment) {
        this.environment = environment;
        return this;
    }

    public Environment getEnvironment() {
        return this.environment;
    }

    public FunctionConfiguration setCodeSha256(String codeSha256) {
        this.codeSha256 = codeSha256;
        return this;
    }

    public String getCodeSha256() {
        return this.codeSha256;
    }

    public FunctionConfiguration setCodeSize(Integer codeSize) {
        this.codeSize = codeSize;
        return this;
    }

    public Integer getCodeSize() {
        return this.codeSize;
    }

    public FunctionConfiguration setCommitId(String commitId) {
        this.commitId = commitId;
        return this;
    }

    public String getCommitId() {
        return this.commitId;
    }

    public FunctionConfiguration setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public String getUpdatedAt() {
        return this.updatedAt;
    }

    public FunctionConfiguration setLastModified(String lastModified) {
        this.lastModified = lastModified;
        return this;
    }

    public String getLastModified() {
        return this.lastModified;
    }

    public FunctionConfiguration setRole(String role) {
        this.role = role;
        return this;
    }

    public String getRole() {
        return this.role;
    }

    public FunctionConfiguration setLogType(String logType) {
        this.logType = logType;
        return this;
    }

    public String getLogType() {
        return this.logType;
    }

    public FunctionConfiguration setLogBosDir(String logBosDir) {
        this.logBosDir = logBosDir;
        return this;
    }

    public String getLogBosDir() {
        return this.logBosDir;
    }

    public FunctionConfiguration setBlsLogSet(String blsLogSet) {
        this.blsLogSet = blsLogSet;
        return this;
    }

    public String getBlsLogSet() {
        return this.blsLogSet;
    }

    public FunctionConfiguration setDeadLetterTopic(String deadLetterTopic) {
        this.deadLetterTopic = deadLetterTopic;
        return this;
    }

    public String getDeadLetterTopic() {
        return this.deadLetterTopic;
    }

    public FunctionConfiguration setVpcConfig(VpcConfig vpcConfig) {
        this.vpcConfig = vpcConfig;
        return this;
    }

    public VpcConfig getVpcConfig() {
        return this.vpcConfig;
    }

    public FunctionConfiguration setPodConcurrentQuota(Integer podConcurrentQuota) {
        this.podConcurrentQuota = podConcurrentQuota;
        return this;
    }

    public Integer getPodConcurrentQuota() {
        return this.podConcurrentQuota;
    }

    public FunctionConfiguration setServiceName(String serviceName) {
        this.serviceName = serviceName;
        return this;
    }

    public String getServiceName() {
        return this.serviceName;
    }

    public FunctionConfiguration setWorkspaceID(String workspaceID) {
        this.workspaceID = workspaceID;
        return this;
    }

    public String getWorkspaceID() {
        return this.workspaceID;
    }

    @Override
    public String toString() {
        return "FunctionConfiguration{" + "uid=" + uid + "\n" + "functionName=" + functionName + "\n" + "functionBrn=" + functionBrn + "\n" + "functionArn=" + functionArn + "\n"
                + "description=" + description + "\n" + "region=" + region + "\n" + "version=" + version + "\n" + "versionDesc=" + versionDesc + "\n" + "runtime=" + runtime + "\n"
                + "handler=" + handler + "\n" + "memorySize=" + memorySize + "\n" + "timeout=" + timeout + "\n" + "environment=" + environment + "\n" + "codeSha256=" + codeSha256
                + "\n" + "codeSize=" + codeSize + "\n" + "commitId=" + commitId + "\n" + "updatedAt=" + updatedAt + "\n" + "lastModified=" + lastModified + "\n" + "role=" + role
                + "\n" + "logType=" + logType + "\n" + "logBosDir=" + logBosDir + "\n" + "blsLogSet=" + blsLogSet + "\n" + "deadLetterTopic=" + deadLetterTopic + "\n"
                + "vpcConfig=" + vpcConfig + "\n" + "podConcurrentQuota=" + podConcurrentQuota + "\n" + "serviceName=" + serviceName + "\n" + "workspaceID=" + workspaceID + "\n"
                + "}";
    }

}