package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateExperimentStrategyRequest extends BaseBceRequest {

    /**
    * 策略名称。
    */
    private String name;

    /**
    * 描述。
    */
    private String description;

    /**
    * 输入数据集ID。
    */
    private String datasetId;

    /**
    * evaluation
    */
    private ExperimentStrategyEvaluationRequest evaluation;

    public String getName() {
        return name;
    }

    public CreateExperimentStrategyRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateExperimentStrategyRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDatasetId() {
        return datasetId;
    }

    public CreateExperimentStrategyRequest setDatasetId(String datasetId) {
        this.datasetId = datasetId;
        return this;
    }

    public ExperimentStrategyEvaluationRequest getEvaluation() {
        return evaluation;
    }

    public CreateExperimentStrategyRequest setEvaluation(ExperimentStrategyEvaluationRequest evaluation) {
        this.evaluation = evaluation;
        return this;
    }

}
