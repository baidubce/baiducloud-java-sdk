package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateFunctionRequest extends BaseBceRequest {

    /**
    * code
    */
    @JsonProperty("Code")
    private Code code;

    /**
    * 一个简短的说明 0-256字符
    */
    @JsonProperty("Description")
    private String description;

    /**
    * environment
    */
    @JsonProperty("Environment")
    private Environment environment;

    /**
    * 您想要分配给您正在上传的函数的名称。注意，长度限制只适用于BRN。如果只指定函数名，则长度限制为64个字符。
    */
    @JsonProperty("FunctionName")
    private String functionName;

    /**
    * cfc调用的入口函数，对于node为module-name.export eg. index.handler 最大长度128
    */
    @JsonProperty("Handler")
    private String handler;

    /**
    * 内存的大小，以MB为单位，CFC使用此内存大小来推断分配给您的函数的CPU和内存数量。默认值是128mb，必须是128MB的倍数。(现在CFC提供128至1024M的内存)
    */
    @JsonProperty("MemorySize")
    private Integer memorySize;

    /**
    * 运行语言，支持 nodejs6.11/nodejs8.4/nodejs8.5/nodejs10/nodejs12/python2/python3/java8/java8_stream/golang/php7/lua5.3/dotnetcore2.2/powershell6.2
    */
    @JsonProperty("Runtime")
    private String runtime;

    /**
    * 超时时间 1-300 最大300
    */
    @JsonProperty("Timeout")
    private Integer timeout;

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

    public Code getCode() {
        return code;
    }

    public CreateFunctionRequest setCode(Code code) {
        this.code = code;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateFunctionRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public Environment getEnvironment() {
        return environment;
    }

    public CreateFunctionRequest setEnvironment(Environment environment) {
        this.environment = environment;
        return this;
    }

    public String getFunctionName() {
        return functionName;
    }

    public CreateFunctionRequest setFunctionName(String functionName) {
        this.functionName = functionName;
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

    public String getRuntime() {
        return runtime;
    }

    public CreateFunctionRequest setRuntime(String runtime) {
        this.runtime = runtime;
        return this;
    }

    public Integer getTimeout() {
        return timeout;
    }

    public CreateFunctionRequest setTimeout(Integer timeout) {
        this.timeout = timeout;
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

    public VpcConfig getVpcConfig() {
        return vpcConfig;
    }

    public CreateFunctionRequest setVpcConfig(VpcConfig vpcConfig) {
        this.vpcConfig = vpcConfig;
        return this;
    }

    public String getDeadLetterTopic() {
        return deadLetterTopic;
    }

    public CreateFunctionRequest setDeadLetterTopic(String deadLetterTopic) {
        this.deadLetterTopic = deadLetterTopic;
        return this;
    }

}
