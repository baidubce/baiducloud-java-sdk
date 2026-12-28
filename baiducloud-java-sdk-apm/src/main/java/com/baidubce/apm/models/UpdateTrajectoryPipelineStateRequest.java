package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateTrajectoryPipelineStateRequest extends BaseBceRequest {

    /**
    * trajectory采集任务状态，可选项为 RUNNING - 启动 PAUSED - 暂停。
    */
    private String state;

    public String getState() {
        return state;
    }

    public UpdateTrajectoryPipelineStateRequest setState(String state) {
        this.state = state;
        return this;
    }

}
