package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateExperimentStrategyRequest extends BaseBceRequest {

    /**
    * 实验策略 ID。
    */
    private String id;

    /**
    * 计划名称。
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

    public String getId() {
        return id;
    }

    public UpdateExperimentStrategyRequest setId(String id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public UpdateExperimentStrategyRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public UpdateExperimentStrategyRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDatasetId() {
        return datasetId;
    }

    public UpdateExperimentStrategyRequest setDatasetId(String datasetId) {
        this.datasetId = datasetId;
        return this;
    }

    public ExperimentStrategyEvaluationRequest getEvaluation() {
        return evaluation;
    }

    public UpdateExperimentStrategyRequest setEvaluation(ExperimentStrategyEvaluationRequest evaluation) {
        this.evaluation = evaluation;
        return this;
    }

}
