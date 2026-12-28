package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdatePipelineStateRequest extends BaseBceRequest {

    /**
    * 数据处理管道 ID。
    */
    private String id;

    /**
    * 目标状态，可选项为 RUNNING - 启用 PAUSED - 停用。
    */
    private String state;

    public String getId() {
        return id;
    }

    public UpdatePipelineStateRequest setId(String id) {
        this.id = id;
        return this;
    }

    public String getState() {
        return state;
    }

    public UpdatePipelineStateRequest setState(String state) {
        this.state = state;
        return this;
    }

}
