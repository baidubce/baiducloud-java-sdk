package com.baidubce.bls.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ParseSampleLogV3Request extends BaseBceRequest {

    /**
    * parse
    */
    @JsonIgnore
    private String parse;

    /**
    * 解析类型。`json`、`regex`、`separator`、`kv` 返回字段列表；`rename`、`fieldRegexFilter`、`stringReplace`、`aesEncrypt`、`aesDecrypt` 返回预览后的样例对象
    */
    private String processType;

    /**
    * processConfig
    */
    private ProcessConfig processConfig;

    public String getParse() {
        return parse;
    }

    public ParseSampleLogV3Request setParse(String parse) {
        this.parse = parse;
        return this;
    }

    public String getProcessType() {
        return processType;
    }

    public ParseSampleLogV3Request setProcessType(String processType) {
        this.processType = processType;
        return this;
    }

    public ProcessConfig getProcessConfig() {
        return processConfig;
    }

    public ParseSampleLogV3Request setProcessConfig(ProcessConfig processConfig) {
        this.processConfig = processConfig;
        return this;
    }

}
