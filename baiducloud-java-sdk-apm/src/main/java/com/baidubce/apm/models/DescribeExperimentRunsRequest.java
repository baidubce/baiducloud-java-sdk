package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeExperimentRunsRequest extends BaseBceRequest {

    /**
    * 按实验策略 ID 筛选。
    */
    private String experimentStrategyId;

    /**
    * 按执行方式筛选。
    */
    private String executeType;

    /**
    * 按数据集ID筛选。
    */
    private String datasetId;

    /**
    * 按执行状态筛选，可选项为 PENDING - 待运行 RUNNING - 运行中 COMPLETED - 已完成 FAILED - 失败 CANCELED - 已取消。
    */
    private String state;

    /**
    * 按实验记录名称筛选。
    */
    private String name;

    /**
    * 按评估器ID筛选。
    */
    private String evaluatorId;

    /**
    * 按实验对象LLM ID筛选。
    */
    private String targetLlmId;

    /**
    * 按实验对象Agent ID筛选。
    */
    private String targetAgentId;

    /**
    * 按实验记录ID筛选，最多填写5个记录ID。
    */
    private List<String> ids;

    /**
    * 筛选开始时间，UTC时间。
    */
    private String beginTimestamp;

    /**
    * 筛选结束时间，UTC时间。
    */
    private String endTimestamp;

    /**
    * 排序字段，可选项为 createdTimestamp - 创建时间（默认） updatedTimestamp - 更新时间 evaluationNormalizedScore - 归一化得分 duration - 耗时 totalTokens - 总token数。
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

    public String getExperimentStrategyId() {
        return experimentStrategyId;
    }

    public DescribeExperimentRunsRequest setExperimentStrategyId(String experimentStrategyId) {
        this.experimentStrategyId = experimentStrategyId;
        return this;
    }

    public String getExecuteType() {
        return executeType;
    }

    public DescribeExperimentRunsRequest setExecuteType(String executeType) {
        this.executeType = executeType;
        return this;
    }

    public String getDatasetId() {
        return datasetId;
    }

    public DescribeExperimentRunsRequest setDatasetId(String datasetId) {
        this.datasetId = datasetId;
        return this;
    }

    public String getState() {
        return state;
    }

    public DescribeExperimentRunsRequest setState(String state) {
        this.state = state;
        return this;
    }

    public String getName() {
        return name;
    }

    public DescribeExperimentRunsRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getEvaluatorId() {
        return evaluatorId;
    }

    public DescribeExperimentRunsRequest setEvaluatorId(String evaluatorId) {
        this.evaluatorId = evaluatorId;
        return this;
    }

    public String getTargetLlmId() {
        return targetLlmId;
    }

    public DescribeExperimentRunsRequest setTargetLlmId(String targetLlmId) {
        this.targetLlmId = targetLlmId;
        return this;
    }

    public String getTargetAgentId() {
        return targetAgentId;
    }

    public DescribeExperimentRunsRequest setTargetAgentId(String targetAgentId) {
        this.targetAgentId = targetAgentId;
        return this;
    }

    public List<String> getIds() {
        return ids;
    }

    public DescribeExperimentRunsRequest setIds(List<String> ids) {
        this.ids = ids;
        return this;
    }

    public String getBeginTimestamp() {
        return beginTimestamp;
    }

    public DescribeExperimentRunsRequest setBeginTimestamp(String beginTimestamp) {
        this.beginTimestamp = beginTimestamp;
        return this;
    }

    public String getEndTimestamp() {
        return endTimestamp;
    }

    public DescribeExperimentRunsRequest setEndTimestamp(String endTimestamp) {
        this.endTimestamp = endTimestamp;
        return this;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public DescribeExperimentRunsRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public String getOrder() {
        return order;
    }

    public DescribeExperimentRunsRequest setOrder(String order) {
        this.order = order;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public DescribeExperimentRunsRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeExperimentRunsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

}
