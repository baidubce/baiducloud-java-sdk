package com.baidubce.cfc.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AliasConfiguration {
    /**
     * 别名的百度云资源标识。
     */
    @JsonProperty("AliasBrn")
    private String aliasBrn;

    /**
     * 与 AliasBrn 相同。
     */
    @JsonProperty("AliasArn")
    private String aliasArn;

    /**
     * 函数名称。
     */
    @JsonProperty("FunctionName")
    private String functionName;

    /**
     * 别名指向的主版本。
     */
    @JsonProperty("FunctionVersion")
    private String functionVersion;

    /**
     * 别名。
     */
    @JsonProperty("Name")
    private String name;

    /**
     * 别名描述。
     */
    @JsonProperty("Description")
    private String description;

    /**
     * 函数所属用户的标识。
     */
    @JsonProperty("Uid")
    private String uid;

    /**
     * 最后修改时间，采用 RFC 3339 格式。
     */
    @JsonProperty("UpdatedAt")
    private String updatedAt;

    /**
     * 创建时间，采用 RFC 3339 格式。
     */
    @JsonProperty("CreatedAt")
    private String createdAt;

    /**
     * 附加版本号，未配置时为空。
     */
    @JsonProperty("AdditionalVersion")
    private String additionalVersion;

    /**
     * 分配给附加版本的流量比例，范围为 0 至 1。
     */
    @JsonProperty("AdditionalVersionWeight")
    private Double additionalVersionWeight;

    public AliasConfiguration setAliasBrn(String aliasBrn) {
        this.aliasBrn = aliasBrn;
        return this;
    }

    public String getAliasBrn() {
        return this.aliasBrn;
    }

    public AliasConfiguration setAliasArn(String aliasArn) {
        this.aliasArn = aliasArn;
        return this;
    }

    public String getAliasArn() {
        return this.aliasArn;
    }

    public AliasConfiguration setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public String getFunctionName() {
        return this.functionName;
    }

    public AliasConfiguration setFunctionVersion(String functionVersion) {
        this.functionVersion = functionVersion;
        return this;
    }

    public String getFunctionVersion() {
        return this.functionVersion;
    }

    public AliasConfiguration setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public AliasConfiguration setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public AliasConfiguration setUid(String uid) {
        this.uid = uid;
        return this;
    }

    public String getUid() {
        return this.uid;
    }

    public AliasConfiguration setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public String getUpdatedAt() {
        return this.updatedAt;
    }

    public AliasConfiguration setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public String getCreatedAt() {
        return this.createdAt;
    }

    public AliasConfiguration setAdditionalVersion(String additionalVersion) {
        this.additionalVersion = additionalVersion;
        return this;
    }

    public String getAdditionalVersion() {
        return this.additionalVersion;
    }

    public AliasConfiguration setAdditionalVersionWeight(Double additionalVersionWeight) {
        this.additionalVersionWeight = additionalVersionWeight;
        return this;
    }

    public Double getAdditionalVersionWeight() {
        return this.additionalVersionWeight;
    }

    @Override
    public String toString() {
        return "AliasConfiguration{" + "aliasBrn=" + aliasBrn + "\n" + "aliasArn=" + aliasArn + "\n" + "functionName=" + functionName + "\n" + "functionVersion=" + functionVersion
                + "\n" + "name=" + name + "\n" + "description=" + description + "\n" + "uid=" + uid + "\n" + "updatedAt=" + updatedAt + "\n" + "createdAt=" + createdAt + "\n"
                + "additionalVersion=" + additionalVersion + "\n" + "additionalVersionWeight=" + additionalVersionWeight + "\n" + "}";
    }

}