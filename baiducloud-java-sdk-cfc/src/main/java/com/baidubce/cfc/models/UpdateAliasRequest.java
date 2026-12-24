package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateAliasRequest extends BaseBceRequest {

    /**
    * functionName
    */
    @JsonIgnore
    private String functionName;

    /**
    * aliasName
    */
    @JsonIgnore
    private String aliasName;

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
    * 键为已发布的附加版本号，值为分配给它的流量比例，范围为 0 至 1。提供时只能包含一个版本，不可传空对象。省略时取消原有的附加版本。
    */
    @JsonProperty("AdditionalVersionWeights")
    private Map<String, Double> additionalVersionWeights;

    public String getFunctionName() {
        return functionName;
    }

    public UpdateAliasRequest setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public String getAliasName() {
        return aliasName;
    }

    public UpdateAliasRequest setAliasName(String aliasName) {
        this.aliasName = aliasName;
        return this;
    }

    public String getFunctionVersion() {
        return functionVersion;
    }

    public UpdateAliasRequest setFunctionVersion(String functionVersion) {
        this.functionVersion = functionVersion;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public UpdateAliasRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public Map<String, Double> getAdditionalVersionWeights() {
        return additionalVersionWeights;
    }

    public UpdateAliasRequest setAdditionalVersionWeights(Map<String, Double> additionalVersionWeights) {
        this.additionalVersionWeights = additionalVersionWeights;
        return this;
    }

}
