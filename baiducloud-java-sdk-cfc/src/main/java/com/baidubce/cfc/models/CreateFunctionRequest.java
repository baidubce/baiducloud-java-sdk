package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateFunctionRequest extends BaseBceRequest {

    /**
    * 函数名称，长度为 1 至 64 个字符，可使用字母、数字、连字符和下划线。
    */
    @JsonProperty("FunctionName")
    private String functionName;

    /**
    * 函数运行时，须使用当前地域支持的版本。
    */
    @JsonProperty("Runtime")
    private String runtime;

    /**
    * code
    */
    @JsonProperty("Code")
    private Code code;

    /**
    * 是否在创建后发布首个编号版本。默认为 false。该参数与 Code 同级。
    */
    @JsonProperty("Publish")
    private Boolean publish;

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

    public CreateFunctionRequest setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public String getRuntime() {
        return runtime;
    }

    public CreateFunctionRequest setRuntime(String runtime) {
        this.runtime = runtime;
        return this;
    }

    public Code getCode() {
        return code;
    }

    public CreateFunctionRequest setCode(Code code) {
        this.code = code;
        return this;
    }

    public Boolean getPublish() {
        return publish;
    }

    public CreateFunctionRequest setPublish(Boolean publish) {
        this.publish = publish;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateFunctionRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getHandler() {
        return handler;
    }

    public CreateFunctionRequest setHandler(String handler) {
        this.handler = handler;
        return this;
    }

    public Integer getMemorySize() {
        return memorySize;
    }

    public CreateFunctionRequest setMemorySize(Integer memorySize) {
        this.memorySize = memorySize;
        return this;
    }

    public Integer getTimeout() {
        return timeout;
    }

    public CreateFunctionRequest setTimeout(Integer timeout) {
        this.timeout = timeout;
        return this;
    }

    public Environment getEnvironment() {
        return environment;
    }

    public CreateFunctionRequest setEnvironment(Environment environment) {
        this.environment = environment;
        return this;
    }

    public String getRole() {
        return role;
    }

    public CreateFunctionRequest setRole(String role) {
        this.role = role;
        return this;
    }

    public String getLogType() {
        return logType;
    }

    public CreateFunctionRequest setLogType(String logType) {
        this.logType = logType;
        return this;
    }

    public String getLogBosDir() {
        return logBosDir;
    }

    public CreateFunctionRequest setLogBosDir(String logBosDir) {
        this.logBosDir = logBosDir;
        return this;
    }

    public String getBlsLogSet() {
        return blsLogSet;
    }

    public CreateFunctionRequest setBlsLogSet(String blsLogSet) {
        this.blsLogSet = blsLogSet;
        return this;
    }

    public String getDeadLetterTopic() {
        return deadLetterTopic;
    }

    public CreateFunctionRequest setDeadLetterTopic(String deadLetterTopic) {
        this.deadLetterTopic = deadLetterTopic;
        return this;
    }

    public VpcConfig getVpcConfig() {
        return vpcConfig;
    }

    public CreateFunctionRequest setVpcConfig(VpcConfig vpcConfig) {
        this.vpcConfig = vpcConfig;
        return this;
    }

    public Integer getPodConcurrentQuota() {
        return podConcurrentQuota;
    }

    public CreateFunctionRequest setPodConcurrentQuota(Integer podConcurrentQuota) {
        this.podConcurrentQuota = podConcurrentQuota;
        return this;
    }

    public String getServiceName() {
        return serviceName;
    }

    public CreateFunctionRequest setServiceName(String serviceName) {
        this.serviceName = serviceName;
        return this;
    }

}
