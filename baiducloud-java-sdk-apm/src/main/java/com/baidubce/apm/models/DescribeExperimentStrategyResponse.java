package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeExperimentStrategyResponse extends BaseBceResponse {

    /**
    * 请求是否成功。
    */
    private Boolean success;

    /**
    * 业务状态码。成功时为 OK。
    */
    private String code;

    /**
    * 错误说明，成功时可省略。
    */
    private String message;

    /**
    * 失败时返回的请求 ID。
    */
    private String requestId;

    /**
    * 实验策略 ID。
    */
    private String id;

    /**
    * 计划名称。
    */
    private String name;

    /**
    * 计划描述。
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

    public Boolean getSuccess() {
        return success;
    }

    public DescribeExperimentStrategyResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeExperimentStrategyResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeExperimentStrategyResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeExperimentStrategyResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public String getId() {
        return id;
    }

    public DescribeExperimentStrategyResponse setId(String id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public DescribeExperimentStrategyResponse setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public DescribeExperimentStrategyResponse setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getCreatedTimestamp() {
        return createdTimestamp;
    }

    public DescribeExperimentStrategyResponse setCreatedTimestamp(String createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
        return this;
    }

    public String getUpdatedTimestamp() {
        return updatedTimestamp;
    }

    public DescribeExperimentStrategyResponse setUpdatedTimestamp(String updatedTimestamp) {
        this.updatedTimestamp = updatedTimestamp;
        return this;
    }

    public String getDatasetId() {
        return datasetId;
    }

    public DescribeExperimentStrategyResponse setDatasetId(String datasetId) {
        this.datasetId = datasetId;
        return this;
    }

    public String getDatasetName() {
        return datasetName;
    }

    public DescribeExperimentStrategyResponse setDatasetName(String datasetName) {
        this.datasetName = datasetName;
        return this;
    }

    public ExperimentStrategyEvaluation getEvaluation() {
        return evaluation;
    }

    public DescribeExperimentStrategyResponse setEvaluation(ExperimentStrategyEvaluation evaluation) {
        this.evaluation = evaluation;
        return this;
    }

    public Long getDatasetRecordCount() {
        return datasetRecordCount;
    }

    public DescribeExperimentStrategyResponse setDatasetRecordCount(Long datasetRecordCount) {
        this.datasetRecordCount = datasetRecordCount;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeExperimentStrategyResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n" + "id="
                + id + "\n" + "name=" + name + "\n" + "description=" + description + "\n" + "createdTimestamp=" + createdTimestamp + "\n" + "updatedTimestamp=" + updatedTimestamp
                + "\n" + "datasetId=" + datasetId + "\n" + "datasetName=" + datasetName + "\n" + "evaluation=" + evaluation + "\n" + "datasetRecordCount=" + datasetRecordCount
                + "\n" + "}";
    }

}
