package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeEvaluationRunsRequest extends BaseBceRequest {

    /**
    * 按评估策略ID过滤。不传时查询当前用户默认APM实例下所有任务。
    */
    private String evaluationStrategyId;

    /**
    * 按任务自身名称搜索，部分匹配。
    */
    private String name;

    /**
    * 按任务状态过滤，选填为RUNNING / COMPLETED / FAILED / TERMINATED。
    */
    private String state;

    /**
    * 按任务引用的LLM API过滤，多值之间为或，最多16个，重复项去重。
    */
    private List<String> llmApiIds;

    /**
    * 按运行模式筛选，可选项为 CONTINUOUS - 持续评估 BACKFILL - 评估历史数据。
    */
    private String mode;

    /**
    * 排序字段，可选项为 createdTimestamp - 创建时间（默认）。
    */
    private String orderBy;

    /**
    * 排序方向为选填，可选项为 asc - 升序 desc - 降序（默认）。
    */
    private String order;

    /**
    * 页码，从1开始计数，默认值为1。
    */
    private Integer pageNo;

    /**
    * 每页数量，取值[1, 100]，默认值为10。
    */
    private Integer pageSize;

    public String getEvaluationStrategyId() {
        return evaluationStrategyId;
    }

    public DescribeEvaluationRunsRequest setEvaluationStrategyId(String evaluationStrategyId) {
        this.evaluationStrategyId = evaluationStrategyId;
        return this;
    }

    public String getName() {
        return name;
    }

    public DescribeEvaluationRunsRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getState() {
        return state;
    }

    public DescribeEvaluationRunsRequest setState(String state) {
        this.state = state;
        return this;
    }

    public List<String> getLlmApiIds() {
        return llmApiIds;
    }

    public DescribeEvaluationRunsRequest setLlmApiIds(List<String> llmApiIds) {
        this.llmApiIds = llmApiIds;
        return this;
    }

    public String getMode() {
        return mode;
    }

    public DescribeEvaluationRunsRequest setMode(String mode) {
        this.mode = mode;
        return this;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public DescribeEvaluationRunsRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public String getOrder() {
        return order;
    }

    public DescribeEvaluationRunsRequest setOrder(String order) {
        this.order = order;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public DescribeEvaluationRunsRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeEvaluationRunsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

}
