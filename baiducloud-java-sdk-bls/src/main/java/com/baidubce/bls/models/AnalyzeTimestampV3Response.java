package com.baidubce.bls.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AnalyzeTimestampV3Response extends BaseBceResponse {

    /**
    * 请求是否成功，成功为 true
    */
    private Boolean success;

    /**
    * 请求码，成功为 `OK`
    */
    private String code;

    /**
    * result
    */
    private ParseTimestampResult result;

    public Boolean getSuccess() {
        return success;
    }

    public AnalyzeTimestampV3Response setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public AnalyzeTimestampV3Response setCode(String code) {
        this.code = code;
        return this;
    }

    public ParseTimestampResult getResult() {
        return result;
    }

    public AnalyzeTimestampV3Response setResult(ParseTimestampResult result) {
        this.result = result;
        return this;
    }

    @Override
    public String toString() {
        return "AnalyzeTimestampV3Response{" + "success=" + success + "\n" + "code=" + code + "\n" + "result=" + result + "\n" + "}";
    }

}
