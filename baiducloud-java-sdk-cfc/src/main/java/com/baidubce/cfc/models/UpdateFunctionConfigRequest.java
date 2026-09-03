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
    * 超时时间。
    */
    @JsonProperty("Timeout")
    private Integer timeout;

    /**
    * 一个简短的说明。
    */
    @JsonProperty("Description")
    private String description;

    /**
    * 入口。
    */
    @JsonProperty("Handler")
    private String handler;

    /**
    * 运行语言，支持 nodejs6.11/nodejs8.4/nodejs8.5/nodejs10/nodejs12/python2/python3/java8/java8_stream/golang/php7/lua5.3/dotnetcore2.2/powershell6.2 。
    */
    @JsonProperty("Runtime")
    private String runtime;

    /**
    * environment
    */
    @JsonProperty("Environment")
    private Environment environment;

    /**
    * 内存大小。
    */
    @JsonProperty("MemorySize")
    private Integer memorySize;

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
    * vpcConfig
    */
    @JsonProperty("VpcConfig")
    private VpcConfig vpcConfig;

    /**
    * 函数死信队列配置
    */
    @JsonProperty("DeadLetterTopic")
    private String deadLetterTopic;

    public String getFunctionName() {
        return functionName;
    }

    public UpdateFunctionConfigRequest setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public Integer getTimeout() {
        return timeout;
    }

    public UpdateFunctionConfigRequest setTimeout(Integer timeout) {
        this.timeout = timeout;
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

    public String getRuntime() {
        return runtime;
    }

    public UpdateFunctionConfigRequest setRuntime(String runtime) {
        this.runtime = runtime;
        return this;
    }

    public Environment getEnvironment() {
        return environment;
    }

    public UpdateFunctionConfigRequest setEnvironment(Environment environment) {
        this.environment = environment;
        return this;
    }

    public Integer getMemorySize() {
        return memorySize;
    }

    public UpdateFunctionConfigRequest setMemorySize(Integer memorySize) {
        this.memorySize = memorySize;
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

    public VpcConfig getVpcConfig() {
        return vpcConfig;
    }

    public UpdateFunctionConfigRequest setVpcConfig(VpcConfig vpcConfig) {
        this.vpcConfig = vpcConfig;
        return this;
    }

    public String getDeadLetterTopic() {
        return deadLetterTopic;
    }

    public UpdateFunctionConfigRequest setDeadLetterTopic(String deadLetterTopic) {
        this.deadLetterTopic = deadLetterTopic;
        return this;
    }

}
