package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeAgentMetricDataRequest extends BaseBceRequest {

    /**
    * 查询开始时间，使用 UTC 时间。评估指标按被评估数据的时间分桶，回溯任务应覆盖回溯数据的时间范围。
    */
    private String beginDatetime;

    /**
    * 结束时间，UTC时间。
    */
    private String endDatetime;

    /**
    * 查询的指标，同一请求只能查询同一数据源的指标，可选项为 pipline_output_bytes - 数据集加工输出字节数之和 eval_normalized_score_avg - 成功NUMBER结果的归一化得分均值，取值[0, 1] eval_score_value_count - 成功BOOLEAN /
    * ENUM结果按单个取值统计出现次数，必须单独请求。
    */
    private List<Metric> metrics;

    /**
    * 各条件取交集。评估指标须以 = 指定 evaluationRunId。均分指标的 scoreType 只能是 NUMBER，取值计数指标须指定 BOOLEAN 或 ENUM。加工量可按 pipelineId 筛选。
    */
    private List<Filter> filters;

    /**
    * 加工量支持 pipelineId，平均分支持 evaluatorId，按值计数须包含 scoreValue，还可加入 evaluatorId。
    */
    private List<String> groupBy;

    /**
    * 时间桶宽度，单位为秒。省略或传0时整个时间范围聚合为一个点。
    */
    private Integer periodSeconds;

    /**
    * 排序字段，取值为本次请求中的指标名。
    */
    private String orderBy;

    /**
    * 排序方向，可选项为 asc - 升序 desc - 降序（默认）。
    */
    private String order;

    /**
    * 返回数量限制。
    */
    private Integer limit;

    public String getBeginDatetime() {
        return beginDatetime;
    }

    public DescribeAgentMetricDataRequest setBeginDatetime(String beginDatetime) {
        this.beginDatetime = beginDatetime;
        return this;
    }

    public String getEndDatetime() {
        return endDatetime;
    }

    public DescribeAgentMetricDataRequest setEndDatetime(String endDatetime) {
        this.endDatetime = endDatetime;
        return this;
    }

    public List<Metric> getMetrics() {
        return metrics;
    }

    public DescribeAgentMetricDataRequest setMetrics(List<Metric> metrics) {
        this.metrics = metrics;
        return this;
    }

    public List<Filter> getFilters() {
        return filters;
    }

    public DescribeAgentMetricDataRequest setFilters(List<Filter> filters) {
        this.filters = filters;
        return this;
    }

    public List<String> getGroupBy() {
        return groupBy;
    }

    public DescribeAgentMetricDataRequest setGroupBy(List<String> groupBy) {
        this.groupBy = groupBy;
        return this;
    }

    public Integer getPeriodSeconds() {
        return periodSeconds;
    }

    public DescribeAgentMetricDataRequest setPeriodSeconds(Integer periodSeconds) {
        this.periodSeconds = periodSeconds;
        return this;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public DescribeAgentMetricDataRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public String getOrder() {
        return order;
    }

    public DescribeAgentMetricDataRequest setOrder(String order) {
        this.order = order;
        return this;
    }

    public Integer getLimit() {
        return limit;
    }

    public DescribeAgentMetricDataRequest setLimit(Integer limit) {
        this.limit = limit;
        return this;
    }

}
