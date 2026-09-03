package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateAliasInformationResponse extends BaseBceResponse {

    /**
    * 别名的唯一性资源标志符
    */
    @JsonProperty("AliasBrn")
    private String aliasBrn;

    /**
    * 别名资源名称，兼容 AWS Lambda
    */
    @JsonProperty("AliasArn")
    private String aliasArn;

    /**
    * 函数名称
    */
    @JsonProperty("FunctionName")
    private String functionName;

    /**
    * 函数版本，$LATEST 或数字版本
    */
    @JsonProperty("FunctionVersion")
    private String functionVersion;

    /**
    * 别名名称
    */
    @JsonProperty("Name")
    private String name;

    /**
    * 别名描述
    */
    @JsonProperty("Description")
    private String description;

    /**
    * 用户 ID
    */
    @JsonProperty("Uid")
    private String uid;

    /**
    * 别名最新更新时间，ISO-8601 格式
    */
    @JsonProperty("UpdatedAt")
    private String updatedAt;

    /**
    * 别名创建时间，ISO-8601 格式
    */
    @JsonProperty("CreatedAt")
    private String createdAt;

    public String getAliasBrn() {
        return aliasBrn;
    }

    public UpdateAliasInformationResponse setAliasBrn(String aliasBrn) {
        this.aliasBrn = aliasBrn;
        return this;
    }

    public String getAliasArn() {
        return aliasArn;
    }

    public UpdateAliasInformationResponse setAliasArn(String aliasArn) {
        this.aliasArn = aliasArn;
        return this;
    }

    public String getFunctionName() {
        return functionName;
    }

    public UpdateAliasInformationResponse setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public String getFunctionVersion() {
        return functionVersion;
    }

    public UpdateAliasInformationResponse setFunctionVersion(String functionVersion) {
        this.functionVersion = functionVersion;
        return this;
    }

    public String getName() {
        return name;
    }

    public UpdateAliasInformationResponse setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public UpdateAliasInformationResponse setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getUid() {
        return uid;
    }

    public UpdateAliasInformationResponse setUid(String uid) {
        this.uid = uid;
        return this;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public UpdateAliasInformationResponse setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public UpdateAliasInformationResponse setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    @Override
    public String toString() {
        return "UpdateAliasInformationResponse{" + "aliasBrn=" + aliasBrn + "\n" + "aliasArn=" + aliasArn + "\n" + "functionName=" + functionName + "\n" + "functionVersion="
                + functionVersion + "\n" + "name=" + name + "\n" + "description=" + description + "\n" + "uid=" + uid + "\n" + "updatedAt=" + updatedAt + "\n" + "createdAt="
                + createdAt + "\n" + "}";
    }

}
