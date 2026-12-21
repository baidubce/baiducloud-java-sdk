package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CancelTurnResponse extends BaseBceResponse {

    /**
    * true 表示取消信号已投递（当前有进行中的轮次）；false 表示当前没有进行中的轮次。
    */
    private Boolean cancelRequested;

    public Boolean getCancelRequested() {
        return cancelRequested;
    }

    public CancelTurnResponse setCancelRequested(Boolean cancelRequested) {
        this.cancelRequested = cancelRequested;
        return this;
    }

    @Override
    public String toString() {
        return "CancelTurnResponse{" + "cancelRequested=" + cancelRequested + "\n" + "}";
    }

}
