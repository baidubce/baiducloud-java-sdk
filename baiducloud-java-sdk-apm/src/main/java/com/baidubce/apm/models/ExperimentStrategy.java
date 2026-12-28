package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExperimentStrategy {
    /**
     * 实验策略 ID。
     */
    private String id;

    /**
     * 实验策略名称。
     */
    private String name;

    /**
     * 策略描述。
     */
    private String description;

    /**
     * 创建时间，使用 UTC 时间。
     */
    private String createdTimestamp;

    /**
     * 最近更新时间，使用 UTC 时间。
     */
    private String updatedTimestamp;

    /**
     * 输入数据集ID。
     */
    private String datasetId;

    /**
     * 数据集名称。
     */
    private String datasetName;

    /**
     * evaluation
     */
    private ExperimentStrategyEvaluation evaluation;

    /**
     * 数据集记录数。
     */
    private Long datasetRecordCount;

    public ExperimentStrategy setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public ExperimentStrategy setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public ExperimentStrategy setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public ExperimentStrategy setCreatedTimestamp(String createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
        return this;
    }

    public String getCreatedTimestamp() {
        return this.createdTimestamp;
    }

    public ExperimentStrategy setUpdatedTimestamp(String updatedTimestamp) {
        this.updatedTimestamp = updatedTimestamp;
        return this;
    }

    public String getUpdatedTimestamp() {
        return this.updatedTimestamp;
    }

    public ExperimentStrategy setDatasetId(String datasetId) {
        this.datasetId = datasetId;
        return this;
    }

    public String getDatasetId() {
        return this.datasetId;
    }

    public ExperimentStrategy setDatasetName(String datasetName) {
        this.datasetName = datasetName;
        return this;
    }

    public String getDatasetName() {
        return this.datasetName;
    }

    public ExperimentStrategy setEvaluation(ExperimentStrategyEvaluation evaluation) {
        this.evaluation = evaluation;
        return this;
    }

    public ExperimentStrategyEvaluation getEvaluation() {
        return this.evaluation;
    }

    public ExperimentStrategy setDatasetRecordCount(Long datasetRecordCount) {
        this.datasetRecordCount = datasetRecordCount;
        return this;
    }

    public Long getDatasetRecordCount() {
        return this.datasetRecordCount;
    }

    @Override
    public String toString() {
        return "ExperimentStrategy{" + "id=" + id + "\n" + "name=" + name + "\n" + "description=" + description + "\n" + "createdTimestamp=" + createdTimestamp + "\n"
                + "updatedTimestamp=" + updatedTimestamp + "\n" + "datasetId=" + datasetId + "\n" + "datasetName=" + datasetName + "\n" + "evaluation=" + evaluation + "\n"
                + "datasetRecordCount=" + datasetRecordCount + "\n" + "}";
    }

}