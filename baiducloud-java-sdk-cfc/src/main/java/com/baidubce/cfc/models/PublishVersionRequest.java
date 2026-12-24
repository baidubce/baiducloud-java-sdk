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
    * 版本描述，最多 125 个字符。成功时在 VersionDesc 中返回。
    */
    @JsonProperty("Description")
    private String description;

    /**
    * 代码包的 SHA-256 摘要。传入时须与 $LATEST 当前使用的代码包摘要一致。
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
