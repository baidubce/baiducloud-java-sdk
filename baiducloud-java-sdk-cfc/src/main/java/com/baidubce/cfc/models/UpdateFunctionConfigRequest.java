package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateFunctionConfigRequest extends BaseBceRequest {

    /**
    * functionName
    */
    @JsonIgnore
    private String functionName;

    /**
    * qualifier
    */
    @JsonIgnore
    private String qualifier;

    /**
    * 函数版本，须与 URL 指定的版本一致。
    */
    @JsonProperty("Version")
    private String version;

    /**
    * 更换后的运行时，须使用当前地域支持的版本。
    */
    @JsonProperty("Runtime")
    private String runtime;

    /**
    * 函数描述，最多 255 个字符。
    */
    @JsonProperty("Description")
    private String description;

    /**
    * 函数入口，例如 index.handler，最长 128 个字符。
    */
    @JsonProperty("Handler")
    private String handler;

    /**
    * 运行内存，单位为 MB。最小为 128，须为 128 的整数倍，上限由运行时和账号配额决定。
    */
    @JsonProperty("MemorySize")
    private Integer memorySize;

    /**
    * 执行超时时间，单位为秒，最小为 1。上限取决于运行环境和账号配额。
    */
    @JsonProperty("Timeout")
    private Integer timeout;

    /**
    * environment
    */
    @JsonProperty("Environment")
    private Environment environment;

    /**
    * 执行角色，最长 64 个字符。
    */
    @JsonProperty("Role")
    private String role;

    /**
    * 日志输出类型，可取 none、bos、bls、kafka 或 fluentd_kafka。
    */
    @JsonProperty("LogType")
    private String logType;

    /**
    * 日志输出位置。使用 BOS 时须以 bos:// 开头，使用 Kafka 时须包含 topic=。
    */
    @JsonProperty("LogBosDir")
    private String logBosDir;

    /**
    * 使用 BLS 时指定的日志集。
    */
    @JsonProperty("BlsLogSet")
    private String blsLogSet;

    /**
    * 异步调用的死信主题。
    */
    @JsonProperty("DeadLetterTopic")
    private String deadLetterTopic;

    /**
    * vpcConfig
    */
    @JsonProperty("VpcConfig")
    private VpcConfig vpcConfig;

    /**
    * 单个实例允许的并发执行数。
    */
    @JsonProperty("PodConcurrentQuota")
    private Integer podConcurrentQuota;

    /**
    * 函数所属服务的名称。
    */
    @JsonProperty("ServiceName")
    private String serviceName;

    public String getFunctionName() {
        return functionName;
    }

    public UpdateFunctionConfigRequest setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public String getQualifier() {
        return qualifier;
    }

    public UpdateFunctionConfigRequest setQualifier(String qualifier) {
        this.qualifier = qualifier;
        return this;
    }

    public String getVersion() {
        return version;
    }

    public UpdateFunctionConfigRequest setVersion(String version) {
        this.version = version;
        return this;
    }

    public String getRuntime() {
        return runtime;
    }

    public UpdateFunctionConfigRequest setRuntime(String runtime) {
        this.runtime = runtime;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public UpdateFunctionConfigRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getHandler() {
        return handler;
    }

    public UpdateFunctionConfigRequest setHandler(String handler) {
        this.handler = handler;
        return this;
    }

    public Integer getMemorySize() {
        return memorySize;
    }

    public UpdateFunctionConfigRequest setMemorySize(Integer memorySize) {
        this.memorySize = memorySize;
        return this;
    }

    public Integer getTimeout() {
        return timeout;
    }

    public UpdateFunctionConfigRequest setTimeout(Integer timeout) {
        this.timeout = timeout;
        return this;
    }

    public Environment getEnvironment() {
        return environment;
    }

    public UpdateFunctionConfigRequest setEnvironment(Environment environment) {
        this.environment = environment;
        return this;
    }

    public String getRole() {
        return role;
    }

    public UpdateFunctionConfigRequest setRole(String role) {
        this.role = role;
        return this;
    }

    public String getLogType() {
        return logType;
    }

    public UpdateFunctionConfigRequest setLogType(String logType) {
        this.logType = logType;
        return this;
    }

    public String getLogBosDir() {
        return logBosDir;
    }

    public UpdateFunctionConfigRequest setLogBosDir(String logBosDir) {
        this.logBosDir = logBosDir;
        return this;
    }

    public String getBlsLogSet() {
        return blsLogSet;
    }

    public UpdateFunctionConfigRequest setBlsLogSet(String blsLogSet) {
        this.blsLogSet = blsLogSet;
        return this;
    }

    public String getDeadLetterTopic() {
        return deadLetterTopic;
    }

    public UpdateFunctionConfigRequest setDeadLetterTopic(String deadLetterTopic) {
        this.deadLetterTopic = deadLetterTopic;
        return this;
    }

    public VpcConfig getVpcConfig() {
        return vpcConfig;
    }

    public UpdateFunctionConfigRequest setVpcConfig(VpcConfig vpcConfig) {
        this.vpcConfig = vpcConfig;
        return this;
    }

    public Integer getPodConcurrentQuota() {
        return podConcurrentQuota;
    }

    public UpdateFunctionConfigRequest setPodConcurrentQuota(Integer podConcurrentQuota) {
        this.podConcurrentQuota = podConcurrentQuota;
        return this;
    }

    public String getServiceName() {
        return serviceName;
    }

    public UpdateFunctionConfigRequest setServiceName(String serviceName) {
        this.serviceName = serviceName;
        return this;
    }

}
