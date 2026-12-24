package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateAliasRequest extends BaseBceRequest {

    /**
    * functionName
    */
    @JsonIgnore
    private String functionName;

    /**
    * 长度为 1 至 64 个字符，可使用字母、数字、连字符和下划线。
    */
    @JsonProperty("Name")
    private String name;

    /**
    * 别名指向的主版本号或 $LATEST。指定附加版本时须使用已发布的版本号。
    */
    @JsonProperty("FunctionVersion")
    private String functionVersion;

    /**
    * 别名描述，最长 125 个字符。
    */
    @JsonProperty("Description")
    private String description;

    /**
    * 键为已发布的附加版本号，值为分配给它的流量比例，范围为 0 至 1。提供时只能包含一个版本，不可传空对象。
    */
    @JsonProperty("AdditionalVersionWeights")
    private Map<String, Double> additionalVersionWeights;

    public String getFunctionName() {
        return functionName;
    }

    public CreateAliasRequest setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public String getName() {
        return name;
    }

    public CreateAliasRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getFunctionVersion() {
        return functionVersion;
    }

    public CreateAliasRequest setFunctionVersion(String functionVersion) {
        this.functionVersion = functionVersion;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateAliasRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public Map<String, Double> getAdditionalVersionWeights() {
        return additionalVersionWeights;
    }

    public CreateAliasRequest setAdditionalVersionWeights(Map<String, Double> additionalVersionWeights) {
        this.additionalVersionWeights = additionalVersionWeights;
        return this;
    }

}
