package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeExperimentStrategiesRequest extends BaseBceRequest {

    /**
    * 按策略名称筛选。
    */
    private String name;

    /**
    * 按数据集id筛选。
    */
    private String datasetId;

    /**
    * 按评估项目判定模型id筛选。
    */
    private String evaluationLlmApiId;

    /**
    * 排序字段，可选项为 createdTimestamp - 创建时间（默认） updatedTimestamp - 更新时间。
    */
    private String orderBy;

    /**
    * 排序方向为选填，可选项为 asc - 升序 desc - 降序（默认）。
    */
    private String order;

    /**
    * 页码，从1开始计数。
    */
    private Integer pageNo;

    /**
    * 每页数量，取值[1, 100]。
    */
    private Integer pageSize;

    public String getName() {
        return name;
    }

    public DescribeExperimentStrategiesRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getDatasetId() {
        return datasetId;
    }

    public DescribeExperimentStrategiesRequest setDatasetId(String datasetId) {
        this.datasetId = datasetId;
        return this;
    }

    public String getEvaluationLlmApiId() {
        return evaluationLlmApiId;
    }

    public DescribeExperimentStrategiesRequest setEvaluationLlmApiId(String evaluationLlmApiId) {
        this.evaluationLlmApiId = evaluationLlmApiId;
        return this;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public DescribeExperimentStrategiesRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public String getOrder() {
        return order;
    }

    public DescribeExperimentStrategiesRequest setOrder(String order) {
        this.order = order;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public DescribeExperimentStrategiesRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeExperimentStrategiesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

}
