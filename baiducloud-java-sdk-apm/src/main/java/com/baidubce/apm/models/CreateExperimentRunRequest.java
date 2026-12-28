package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateExperimentRunRequest extends BaseBceRequest {

    /**
    * 实验策略ID。
    */
    private String experimentStrategyId;

    /**
    * 实验记录名称。
    */
    private String name;

    /**
    * 执行方式，可选项为 PLATFORM - 平台执行 LOCAL - 本地执行。
    */
    private String executeType;

    /**
    * target
    */
    private ExperimentTarget target;

    public String getExperimentStrategyId() {
        return experimentStrategyId;
    }

    public CreateExperimentRunRequest setExperimentStrategyId(String experimentStrategyId) {
        this.experimentStrategyId = experimentStrategyId;
        return this;
    }

    public String getName() {
        return name;
    }

    public CreateExperimentRunRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getExecuteType() {
        return executeType;
    }

    public CreateExperimentRunRequest setExecuteType(String executeType) {
        this.executeType = executeType;
        return this;
    }

    public ExperimentTarget getTarget() {
        return target;
    }

    public CreateExperimentRunRequest setTarget(ExperimentTarget target) {
        this.target = target;
        return this;
    }

}
