package com.baidubce.cfc.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AliasConfiguration {
    /**
     * 别名的唯一性资源标志符。
     */
    @JsonProperty("AliasBrn")
    private String aliasBrn;

    /**
     * 同AliasBrn，兼容AWS Lambda。
     */
    @JsonProperty("AliasArn")
    private String aliasArn;

    /**
     * 函数的名称，由数字、字母、-或\_组成。长度限制为64个字符。
     */
    @JsonProperty("FunctionName")
    private String functionName;

    /**
     * 函数版本。$LATEST表示最新，否则由数字组成。1-32字符。
     */
    @JsonProperty("FunctionVersion")
    private String functionVersion;

    /**
     * 别名名称。1-128字符。
     */
    @JsonProperty("Name")
    private String name;

    /**
     * 一个简短的说明，0-256字符。
     */
    @JsonProperty("Description")
    private String description;

    /**
     * 用户ID（由数字、字母、下划线组成），长度限制128字符。
     */
    @JsonProperty("Uid")
    private String uid;

    /**
     * 别名最新更新时间。[ISO-8601 格式](https://www.w3.org/TR/NOTE-datetime) (YYYY-MM-DDThh:mm:ss.sTZD)。
     */
    @JsonProperty("UpdatedAt")
    private String updatedAt;

    /**
     * 别名创建时间。[ISO-8601 格式](https://www.w3.org/TR/NOTE-datetime) (YYYY-MM-DDThh:mm:ss.sTZD)。
     */
    @JsonProperty("CreatedAt")
    private String createdAt;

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

    @Override
    public String toString() {
        return "AliasConfiguration{" + "aliasBrn=" + aliasBrn + "\n" + "aliasArn=" + aliasArn + "\n" + "functionName=" + functionName + "\n" + "functionVersion=" + functionVersion
                + "\n" + "name=" + name + "\n" + "description=" + description + "\n" + "uid=" + uid + "\n" + "updatedAt=" + updatedAt + "\n" + "createdAt=" + createdAt + "\n"
                + "}";
    }

}