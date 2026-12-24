package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateAliasResponse extends BaseBceResponse {

    /**
    * 别名的数值标识。
    */
    @JsonProperty("Id")
    private Long id;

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
    * 附加版本号到流量权重的映射。未配置时可能为空对象或 null。
    */
    @JsonProperty("AdditionalVersionWeights")
    private Map<String, Double> additionalVersionWeights;

    public Long getId() {
        return id;
    }

    public CreateAliasResponse setId(Long id) {
        this.id = id;
        return this;
    }

    public String getAliasBrn() {
        return aliasBrn;
    }

    public CreateAliasResponse setAliasBrn(String aliasBrn) {
        this.aliasBrn = aliasBrn;
        return this;
    }

    public String getAliasArn() {
        return aliasArn;
    }

    public CreateAliasResponse setAliasArn(String aliasArn) {
        this.aliasArn = aliasArn;
        return this;
    }

    public String getFunctionName() {
        return functionName;
    }

    public CreateAliasResponse setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public String getFunctionVersion() {
        return functionVersion;
    }

    public CreateAliasResponse setFunctionVersion(String functionVersion) {
        this.functionVersion = functionVersion;
        return this;
    }

    public String getName() {
        return name;
    }

    public CreateAliasResponse setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateAliasResponse setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getUid() {
        return uid;
    }

    public CreateAliasResponse setUid(String uid) {
        this.uid = uid;
        return this;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public CreateAliasResponse setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public CreateAliasResponse setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public Map<String, Double> getAdditionalVersionWeights() {
        return additionalVersionWeights;
    }

    public CreateAliasResponse setAdditionalVersionWeights(Map<String, Double> additionalVersionWeights) {
        this.additionalVersionWeights = additionalVersionWeights;
        return this;
    }

    @Override
    public String toString() {
        return "CreateAliasResponse{" + "id=" + id + "\n" + "aliasBrn=" + aliasBrn + "\n" + "aliasArn=" + aliasArn + "\n" + "functionName=" + functionName + "\n"
                + "functionVersion=" + functionVersion + "\n" + "name=" + name + "\n" + "description=" + description + "\n" + "uid=" + uid + "\n" + "updatedAt=" + updatedAt + "\n"
                + "createdAt=" + createdAt + "\n" + "additionalVersionWeights=" + additionalVersionWeights + "\n" + "}";
    }

}
