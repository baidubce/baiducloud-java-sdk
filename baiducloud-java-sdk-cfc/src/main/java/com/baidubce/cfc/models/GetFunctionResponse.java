package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetFunctionResponse extends BaseBceResponse {

    @JsonProperty("Code")
    private Code code;

    @JsonProperty("Configuration")
    private FunctionConfiguration configuration;

    public Code getCode() {
        return code;
    }

    public GetFunctionResponse setCode(Code code) {
        this.code = code;
        return this;
    }

    public FunctionConfiguration getConfiguration() {
        return configuration;
    }

    public GetFunctionResponse setConfiguration(FunctionConfiguration configuration) {
        this.configuration = configuration;
        return this;
    }
}
