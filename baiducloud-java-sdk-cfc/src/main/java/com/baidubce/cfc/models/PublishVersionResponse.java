package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PublishVersionResponse extends BaseBceResponse {

    /**
    * 用户 ID
    */
    @JsonProperty("Uid")
    private String uid;

    /**
    * 函数描述
    */
    @JsonProperty("Description")
    private String description;

    /**
    * 函数唯一资源标志符
    */
    @JsonProperty("FunctionBrn")
    private String functionBrn;

    /**
    * 区域，如 bj、su、gz
    */
    @JsonProperty("Region")
    private String region;

    /**
    * 超时时间，1-300 秒
    */
    @JsonProperty("Timeout")
    private Integer timeout;

    /**
    * 版本描述
    */
    @JsonProperty("VersionDesc")
    private String versionDesc;

    /**
    * 函数最新更新时间，ISO-8601 格式
    */
    @JsonProperty("UpdatedAt")
    private String updatedAt;

    /**
    * 函数最后修改时间
    */
    @JsonProperty("LastModified")
    private String lastModified;

    /**
    * 函数代码包 SHA256
    */
    @JsonProperty("CodeSha256")
    private String codeSha256;

    /**
    * 函数包大小，单位 bytes
    */
    @JsonProperty("CodeSize")
    private Integer codeSize;

    /**
    * 函数 ARN
    */
    @JsonProperty("FunctionArn")
    private String functionArn;

    /**
    * 函数名称
    */
    @JsonProperty("FunctionName")
    private String functionName;

    /**
    * 函数入口
    */
    @JsonProperty("Handler")
    private String handler;

    /**
    * 函数版本
    */
    @JsonProperty("Version")
    private String version;

    /**
    * 运行语言
    */
    @JsonProperty("Runtime")
    private String runtime;

    /**
    * 内存大小，单位 MB
    */
    @JsonProperty("MemorySize")
    private Integer memorySize;

    /**
    * 环境变量参数
    */
    @JsonProperty("Environment")
    private Map<String, String> environment;

    /**
    * 单次提交唯一标志
    */
    @JsonProperty("CommitId")
    private String commitId;

    /**
    * 函数执行角色
    */
    @JsonProperty("Role")
    private String role;

    /**
    * 日志类型
    */
    @JsonProperty("LogType")
    private String logType;

    /**
    * 日志存储路径
    */
    @JsonProperty("LogBosDir")
    private String logBosDir;

    public String getUid() {
        return uid;
    }

    public PublishVersionResponse setUid(String uid) {
        this.uid = uid;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public PublishVersionResponse setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getFunctionBrn() {
        return functionBrn;
    }

    public PublishVersionResponse setFunctionBrn(String functionBrn) {
        this.functionBrn = functionBrn;
        return this;
    }

    public String getRegion() {
        return region;
    }

    public PublishVersionResponse setRegion(String region) {
        this.region = region;
        return this;
    }

    public Integer getTimeout() {
        return timeout;
    }

    public PublishVersionResponse setTimeout(Integer timeout) {
        this.timeout = timeout;
        return this;
    }

    public String getVersionDesc() {
        return versionDesc;
    }

    public PublishVersionResponse setVersionDesc(String versionDesc) {
        this.versionDesc = versionDesc;
        return this;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public PublishVersionResponse setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public String getLastModified() {
        return lastModified;
    }

    public PublishVersionResponse setLastModified(String lastModified) {
        this.lastModified = lastModified;
        return this;
    }

    public String getCodeSha256() {
        return codeSha256;
    }

    public PublishVersionResponse setCodeSha256(String codeSha256) {
        this.codeSha256 = codeSha256;
        return this;
    }

    public Integer getCodeSize() {
        return codeSize;
    }

    public PublishVersionResponse setCodeSize(Integer codeSize) {
        this.codeSize = codeSize;
        return this;
    }

    public String getFunctionArn() {
        return functionArn;
    }

    public PublishVersionResponse setFunctionArn(String functionArn) {
        this.functionArn = functionArn;
        return this;
    }

    public String getFunctionName() {
        return functionName;
    }

    public PublishVersionResponse setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public String getHandler() {
        return handler;
    }

    public PublishVersionResponse setHandler(String handler) {
        this.handler = handler;
        return this;
    }

    public String getVersion() {
        return version;
    }

    public PublishVersionResponse setVersion(String version) {
        this.version = version;
        return this;
    }

    public String getRuntime() {
        return runtime;
    }

    public PublishVersionResponse setRuntime(String runtime) {
        this.runtime = runtime;
        return this;
    }

    public Integer getMemorySize() {
        return memorySize;
    }

    public PublishVersionResponse setMemorySize(Integer memorySize) {
        this.memorySize = memorySize;
        return this;
    }

    public Map<String, String> getEnvironment() {
        return environment;
    }

    public PublishVersionResponse setEnvironment(Map<String, String> environment) {
        this.environment = environment;
        return this;
    }

    public String getCommitId() {
        return commitId;
    }

    public PublishVersionResponse setCommitId(String commitId) {
        this.commitId = commitId;
        return this;
    }

    public String getRole() {
        return role;
    }

    public PublishVersionResponse setRole(String role) {
        this.role = role;
        return this;
    }

    public String getLogType() {
        return logType;
    }

    public PublishVersionResponse setLogType(String logType) {
        this.logType = logType;
        return this;
    }

    public String getLogBosDir() {
        return logBosDir;
    }

    public PublishVersionResponse setLogBosDir(String logBosDir) {
        this.logBosDir = logBosDir;
        return this;
    }

    @Override
    public String toString() {
        return "PublishVersionResponse{" + "uid=" + uid + "\n" + "description=" + description + "\n" + "functionBrn=" + functionBrn + "\n" + "region=" + region + "\n" + "timeout="
                + timeout + "\n" + "versionDesc=" + versionDesc + "\n" + "updatedAt=" + updatedAt + "\n" + "lastModified=" + lastModified + "\n" + "codeSha256=" + codeSha256
                + "\n" + "codeSize=" + codeSize + "\n" + "functionArn=" + functionArn + "\n" + "functionName=" + functionName + "\n" + "handler=" + handler + "\n" + "version="
                + version + "\n" + "runtime=" + runtime + "\n" + "memorySize=" + memorySize + "\n" + "environment=" + environment + "\n" + "commitId=" + commitId + "\n" + "role="
                + role + "\n" + "logType=" + logType + "\n" + "logBosDir=" + logBosDir + "\n" + "}";
    }

}
