package com.baidubce.bls.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribePipelineTaskResponse extends BaseBceResponse {

    /**
    * 请求是否成功，成功为 true
    */
    private Boolean success;

    /**
    * 请求码，成功为 OK
    */
    private String code;

    /**
    * pipeline
    */
    private Pipeline pipeline;

    public Boolean getSuccess() {
        return success;
    }

    public DescribePipelineTaskResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribePipelineTaskResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public Pipeline getPipeline() {
        return pipeline;
    }

    public DescribePipelineTaskResponse setPipeline(Pipeline pipeline) {
        this.pipeline = pipeline;
        return this;
    }

    @Override
    public String toString() {
        return "DescribePipelineTaskResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "pipeline=" + pipeline + "\n" + "}";
    }

}
