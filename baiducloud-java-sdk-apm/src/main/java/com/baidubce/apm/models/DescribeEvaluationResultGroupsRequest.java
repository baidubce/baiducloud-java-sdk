package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeEvaluationResultGroupsRequest extends BaseBceRequest {

    /**
    * 评估任务ID，仅查询此任务内的结果。
    */
    private String evaluationRunId;

    /**
    * 以下筛选条件均为选填，按整串精确匹配，多个条件之间为「且」 评估对象，即被评估的应用名。
    */
    private String service;

    /**
    * 评估器名称。
    */
    private String evaluatorName;

    /**
    * 目标会话ID。
    */
    private String sessionId;

    /**
    * 目标链路ID。
    */
    private String traceId;

    /**
    * 数据集记录ID，数据来源为数据集时可用，按单个ID精确匹配。
    */
    private String datasetRecordId;

    /**
    * 被评估数据的输入。
    */
    private String dataInput;

    /**
    * BOOLEAN / ENUM 得分取值列表，转小写后按完整元素匹配，命中任一即可，最多10个 与state一样作用于内层evaluationResults，过滤后无结果的数据不出现在外层列表中。
    */
    private List<String> scoreValues;

    /**
    * 评估状态，作用于内层evaluationResults，过滤后无结果的数据不出现在外层列表中，可选项为 SUCCESS - 成功 FAILED - 失败。
    */
    private String state;

    /**
    * 开始时间，Unix 毫秒时间戳。
    */
    private Long beginTimestamp;

    /**
    * 结束时间，Unix 毫秒时间戳。
    */
    private Long endTimestamp;

    /**
    * 单条归一化得分区间，闭区间，取值[0, 1]，可只传一端 聚合前筛选成功的NUMBER明细。和scoreValues同时传时，两类得分条件任一命中即可。
    */
    private Double minNormalizedScore;

    /**
    * 归一化得分上限，包含边界，取值范围为 0 到 1。
    */
    private Double maxNormalizedScore;

    /**
    * 综合评分区间，闭区间，取值[0, 1]，可只传一端 按分组后的normalizedScoreAvg筛选外层数据，均分仅计聚合前筛选后保留的成功NUMBER明细。 传了区间时，组内没有这类评估的数据不出现在外层列表中（即使传min=0）。
    */
    private Double minNormalizedScoreAvg;

    /**
    * 归一化平均分上限，包含边界，取值范围为 0 到 1。
    */
    private Double maxNormalizedScoreAvg;

    /**
    * 分页作用于外层数据 页码，从1开始计数，默认值为1。
    */
    private Integer pageNo;

    /**
    * 每页数量，取值[1, 100]，默认值为20。
    */
    private Integer pageSize;

    public String getEvaluationRunId() {
        return evaluationRunId;
    }

    public DescribeEvaluationResultGroupsRequest setEvaluationRunId(String evaluationRunId) {
        this.evaluationRunId = evaluationRunId;
        return this;
    }

    public String getService() {
        return service;
    }

    public DescribeEvaluationResultGroupsRequest setService(String service) {
        this.service = service;
        return this;
    }

    public String getEvaluatorName() {
        return evaluatorName;
    }

    public DescribeEvaluationResultGroupsRequest setEvaluatorName(String evaluatorName) {
        this.evaluatorName = evaluatorName;
        return this;
    }

    public String getSessionId() {
        return sessionId;
    }

    public DescribeEvaluationResultGroupsRequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    public String getTraceId() {
        return traceId;
    }

    public DescribeEvaluationResultGroupsRequest setTraceId(String traceId) {
        this.traceId = traceId;
        return this;
    }

    public String getDatasetRecordId() {
        return datasetRecordId;
    }

    public DescribeEvaluationResultGroupsRequest setDatasetRecordId(String datasetRecordId) {
        this.datasetRecordId = datasetRecordId;
        return this;
    }

    public String getDataInput() {
        return dataInput;
    }

    public DescribeEvaluationResultGroupsRequest setDataInput(String dataInput) {
        this.dataInput = dataInput;
        return this;
    }

    public List<String> getScoreValues() {
        return scoreValues;
    }

    public DescribeEvaluationResultGroupsRequest setScoreValues(List<String> scoreValues) {
        this.scoreValues = scoreValues;
        return this;
    }

    public String getState() {
        return state;
    }

    public DescribeEvaluationResultGroupsRequest setState(String state) {
        this.state = state;
        return this;
    }

    public Long getBeginTimestamp() {
        return beginTimestamp;
    }

    public DescribeEvaluationResultGroupsRequest setBeginTimestamp(Long beginTimestamp) {
        this.beginTimestamp = beginTimestamp;
        return this;
    }

    public Long getEndTimestamp() {
        return endTimestamp;
    }

    public DescribeEvaluationResultGroupsRequest setEndTimestamp(Long endTimestamp) {
        this.endTimestamp = endTimestamp;
        return this;
    }

    public Double getMinNormalizedScore() {
        return minNormalizedScore;
    }

    public DescribeEvaluationResultGroupsRequest setMinNormalizedScore(Double minNormalizedScore) {
        this.minNormalizedScore = minNormalizedScore;
        return this;
    }

    public Double getMaxNormalizedScore() {
        return maxNormalizedScore;
    }

    public DescribeEvaluationResultGroupsRequest setMaxNormalizedScore(Double maxNormalizedScore) {
        this.maxNormalizedScore = maxNormalizedScore;
        return this;
    }

    public Double getMinNormalizedScoreAvg() {
        return minNormalizedScoreAvg;
    }

    public DescribeEvaluationResultGroupsRequest setMinNormalizedScoreAvg(Double minNormalizedScoreAvg) {
        this.minNormalizedScoreAvg = minNormalizedScoreAvg;
        return this;
    }

    public Double getMaxNormalizedScoreAvg() {
        return maxNormalizedScoreAvg;
    }

    public DescribeEvaluationResultGroupsRequest setMaxNormalizedScoreAvg(Double maxNormalizedScoreAvg) {
        this.maxNormalizedScoreAvg = maxNormalizedScoreAvg;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public DescribeEvaluationResultGroupsRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeEvaluationResultGroupsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

}
