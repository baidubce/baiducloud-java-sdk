package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExperimentRunStrategy {
    /**
     * 实验策略 ID。
     */
    private String id;

    /**
     * 实验策略名称。
     */
    private String name;

    /**
     * 输入数据集ID。
     */
    private String datasetId;

    /**
     * evaluation
     */
    private ExperimentRunEvaluation evaluation;

    public ExperimentRunStrategy setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public ExperimentRunStrategy setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public ExperimentRunStrategy setDatasetId(String datasetId) {
        this.datasetId = datasetId;
        return this;
    }

    public String getDatasetId() {
        return this.datasetId;
    }

    public ExperimentRunStrategy setEvaluation(ExperimentRunEvaluation evaluation) {
        this.evaluation = evaluation;
        return this;
    }

    public ExperimentRunEvaluation getEvaluation() {
        return this.evaluation;
    }

    @Override
    public String toString() {
        return "ExperimentRunStrategy{" + "id=" + id + "\n" + "name=" + name + "\n" + "datasetId=" + datasetId + "\n" + "evaluation=" + evaluation + "\n" + "}";
    }

}