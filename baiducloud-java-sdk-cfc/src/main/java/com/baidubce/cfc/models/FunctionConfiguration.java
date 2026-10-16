package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class FunctionConfiguration extends BaseBceResponse {
    /**
     * 用户ID（由数字、字母、下划线组成），长度限制128字符。
     */
    @JsonProperty("Uid")
    private String uid;

    /**
     * 一个简短的说明，0-256字符。
     */
    @JsonProperty("Description")
    private String description;

    /**
     * 函数的唯一性资源标志符，1-170字符。
     */
    @JsonProperty("FunctionBrn")
    private String functionBrn;

    /**
     * 区域，现有 bj（北京）、 su（苏州）、 gz（广州）。
     */
    @JsonProperty("Region")
    private String region;

    /**
     * 超时时间 1-300，最大300。
     */
    @JsonProperty("Timeout")
    private Integer timeout;

    /**
     * 版本描述，0-256字符。
     */
    @JsonProperty("VersionDesc")
    private String versionDesc;

    /**
     * 函数最新更新时间。[ISO-8601 格式](https://www.w3.org/TR/NOTE-datetime) (YYYY-MM-DDThh:mm:ss.sTZD)。
     */
    @JsonProperty("UpdatedAt")
    private String updatedAt;

    /**
     * 同UpdateAt，兼容AWS Lambda。
     */
    @JsonProperty("LastModified")
    private String lastModified;

    /**
     * 函数代码包的SHA256散列。
     */
    @JsonProperty("CodeSha256")
    private String codeSha256;

    /**
     * 函数包的大小，单位bytes。
     */
    @JsonProperty("CodeSize")
    private Integer codeSize;

    /**
     * 同FunctionBrn，兼容AWS Lambda。
     */
    @JsonProperty("FunctionArn")
    private String functionArn;

    /**
     * 函数的名称，由数字、字母、-或\_组成。长度限制为64个字符。
     */
    @JsonProperty("FunctionName")
    private String functionName;

    /**
     * CFC调用的入口函数，对于node为module-name.export eg. index.handler 最大长度为128字符。
     */
    @JsonProperty("Handler")
    private String handler;

    /**
     * 版本。$LATEST表示最新，否则由数字组成。1-32字符。
     */
    @JsonProperty("Version")
    private String version;

    /**
     * 运行语言。nodejs6.11、nodejs8.5、python2、java8。
     */
    @JsonProperty("Runtime")
    private String runtime;

    /**
     * 
     */
    @JsonProperty("MemorySize")
    private Integer memorySize;

    /**
     * environment
     */
    @JsonProperty("Environment")
    private Environment environment;

    /**
     * 单次提交的唯一标志。
     */
    @JsonProperty("CommitId")
    private String commitId;

    /**
     * 函数的执行者角色。
     */
    @JsonProperty("Role")
    private String role;

    /**
     * 日志类型 bos（对象存储） / none。
     */
    @JsonProperty("LogType")
    private String logType;

    /**
     * 日志存储的 Bucket 路径。
     */
    @JsonProperty("LogBosDir")
    private String logBosDir;

    /**
     * 函数死信队列配置。
     */
    @JsonProperty("DeadLetterTopic")
    private String deadLetterTopic;

    public FunctionConfiguration setUid(String uid) {
        this.uid = uid;
        return this;
    }

    public String getUid() {
        return this.uid;
    }

    public FunctionConfiguration setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public FunctionConfiguration setFunctionBrn(String functionBrn) {
        this.functionBrn = functionBrn;
        return this;
    }

    public String getFunctionBrn() {
        return this.functionBrn;
    }

    public FunctionConfiguration setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getRegion() {
        return this.region;
    }

    public FunctionConfiguration setTimeout(Integer timeout) {
        this.timeout = timeout;
        return this;
    }

    public Integer getTimeout() {
        return this.timeout;
    }

    public FunctionConfiguration setVersionDesc(String versionDesc) {
        this.versionDesc = versionDesc;
        return this;
    }

    public String getVersionDesc() {
        return this.versionDesc;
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

    public FunctionConfiguration setFunctionArn(String functionArn) {
        this.functionArn = functionArn;
        return this;
    }

    public String getFunctionArn() {
        return this.functionArn;
    }

    public FunctionConfiguration setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public String getFunctionName() {
        return this.functionName;
    }

    public FunctionConfiguration setHandler(String handler) {
        this.handler = handler;
        return this;
    }

    public String getHandler() {
        return this.handler;
    }

    public FunctionConfiguration setVersion(String version) {
        this.version = version;
        return this;
    }

    public String getVersion() {
        return this.version;
    }

    public FunctionConfiguration setRuntime(String runtime) {
        this.runtime = runtime;
        return this;
    }

    public String getRuntime() {
        return this.runtime;
    }

    public FunctionConfiguration setMemorySize(Integer memorySize) {
        this.memorySize = memorySize;
        return this;
    }

    public Integer getMemorySize() {
        return this.memorySize;
    }

    public FunctionConfiguration setEnvironment(Environment environment) {
        this.environment = environment;
        return this;
    }

    public Environment getEnvironment() {
        return this.environment;
    }

    public FunctionConfiguration setCommitId(String commitId) {
        this.commitId = commitId;
        return this;
    }

    public String getCommitId() {
        return this.commitId;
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

    public FunctionConfiguration setDeadLetterTopic(String deadLetterTopic) {
        this.deadLetterTopic = deadLetterTopic;
        return this;
    }

    public String getDeadLetterTopic() {
        return this.deadLetterTopic;
    }

    @Override
    public String toString() {
        return "FunctionConfiguration{" + "uid=" + uid + "\n" + "description=" + description + "\n" + "functionBrn=" + functionBrn + "\n" + "region=" + region + "\n" + "timeout="
                + timeout + "\n" + "versionDesc=" + versionDesc + "\n" + "updatedAt=" + updatedAt + "\n" + "lastModified=" + lastModified + "\n" + "codeSha256=" + codeSha256
                + "\n" + "codeSize=" + codeSize + "\n" + "functionArn=" + functionArn + "\n" + "functionName=" + functionName + "\n" + "handler=" + handler + "\n" + "version="
                + version + "\n" + "runtime=" + runtime + "\n" + "memorySize=" + memorySize + "\n" + "environment=" + environment + "\n" + "commitId=" + commitId + "\n" + "role="
                + role + "\n" + "logType=" + logType + "\n" + "logBosDir=" + logBosDir + "\n" + "deadLetterTopic=" + deadLetterTopic + "\n" + "}";
    }

}
