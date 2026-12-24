package com.baidubce.cfc.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetFunctionResponse extends BaseBceResponse {

    /**
    * code
    */
    @JsonProperty("Code")
    private CodeStorage code;

    /**
    * _configuration
    */
    @JsonProperty("Configuration")
    private FunctionConfiguration _configuration;

    /**
    * 预留并发度配置。键 ReservedConcurrentExecutions 对应预留并发执行数。未配置时省略。
    */
    @JsonProperty("Concurrency")
    private Map<String, Integer> concurrency;

    public CodeStorage getCode() {
        return code;
    }

    public GetFunctionResponse setCode(CodeStorage code) {
        this.code = code;
        return this;
    }

    public FunctionConfiguration get_configuration() {
        return _configuration;
    }

    public GetFunctionResponse set_configuration(FunctionConfiguration _configuration) {
        this._configuration = _configuration;
        return this;
    }

    public Map<String, Integer> getConcurrency() {
        return concurrency;
    }

    public GetFunctionResponse setConcurrency(Map<String, Integer> concurrency) {
        this.concurrency = concurrency;
        return this;
    }

    @Override
    public String toString() {
        return "GetFunctionResponse{" + "code=" + code + "\n" + "_configuration=" + _configuration + "\n" + "concurrency=" + concurrency + "\n" + "}";
    }

}
