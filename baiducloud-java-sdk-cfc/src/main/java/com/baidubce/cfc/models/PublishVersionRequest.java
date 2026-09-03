package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PublishVersionRequest extends BaseBceRequest {

    /**
    * functionName
    */
    @JsonIgnore
    private String functionName;

    /**
    * 版本描述 0-125
    */
    @JsonProperty("Description")
    private String description;

    /**
    * 您想要发布的部署包的SHA256散列。这将为您发布的代码提供验证。如果您提供此参数，则该值必须与发布成功的Latest版本的SHA256匹配
    */
    @JsonProperty("CodeSha256")
    private String codeSha256;

    public String getFunctionName() {
        return functionName;
    }

    public PublishVersionRequest setFunctionName(String functionName) {
        this.functionName = functionName;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public PublishVersionRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getCodeSha256() {
        return codeSha256;
    }

    public PublishVersionRequest setCodeSha256(String codeSha256) {
        this.codeSha256 = codeSha256;
        return this;
    }

}
