package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeScoreConfigRequest extends BaseBceRequest {

    /**
    * 评分项配置 ID。
    */
    private String scoreConfigId;

    public String getScoreConfigId() {
        return scoreConfigId;
    }

    public DescribeScoreConfigRequest setScoreConfigId(String scoreConfigId) {
        this.scoreConfigId = scoreConfigId;
        return this;
    }

}
