package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeEvaluationResultsRequest extends BaseBceRequest {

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
    * 得分取值列表，按数组元素转小写后整值匹配，忽略顺序，命中任一即可，最多10个 用于查看得分分布（5.2）中某一项对应的结果，如["true"]、["不完整"]。
    */
    private List<String> scoreValues;

    /**
    * 评估状态，可选项为 SUCCESS - 成功 FAILED - 失败。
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
    * 归一化得分区间，闭区间，取值[0, 1]，可只传一端 按单条评估结果的normalizedScore筛选。传了区间时只返回state=SUCCESS且scoreType=NUMBER的结果。
    */
    private Double minNormalizedScore;

    /**
    * 归一化得分上限，包含边界，取值范围为 0 到 1。
    */
    private Double maxNormalizedScore;

    /**
    * 每页数量，取值[1, 100]，默认值为20。
    */
    private Integer limit;

    /**
    * 翻页游标，首次请求可省略，后续请求原样传入上一页的 nextMarker。
    */
    private String marker;

    public String getEvaluationRunId() {
        return evaluationRunId;
    }

    public DescribeEvaluationResultsRequest setEvaluationRunId(String evaluationRunId) {
        this.evaluationRunId = evaluationRunId;
        return this;
    }

    public String getService() {
        return service;
    }

    public DescribeEvaluationResultsRequest setService(String service) {
        this.service = service;
        return this;
    }

    public String getEvaluatorName() {
        return evaluatorName;
    }

    public DescribeEvaluationResultsRequest setEvaluatorName(String evaluatorName) {
        this.evaluatorName = evaluatorName;
        return this;
    }

    public String getSessionId() {
        return sessionId;
    }

    public DescribeEvaluationResultsRequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    public String getTraceId() {
        return traceId;
    }

    public DescribeEvaluationResultsRequest setTraceId(String traceId) {
        this.traceId = traceId;
        return this;
    }

    public String getDatasetRecordId() {
        return datasetRecordId;
    }

    public DescribeEvaluationResultsRequest setDatasetRecordId(String datasetRecordId) {
        this.datasetRecordId = datasetRecordId;
        return this;
    }

    public String getDataInput() {
        return dataInput;
    }

    public DescribeEvaluationResultsRequest setDataInput(String dataInput) {
        this.dataInput = dataInput;
        return this;
    }

    public List<String> getScoreValues() {
        return scoreValues;
    }

    public DescribeEvaluationResultsRequest setScoreValues(List<String> scoreValues) {
        this.scoreValues = scoreValues;
        return this;
    }

    public String getState() {
        return state;
    }

    public DescribeEvaluationResultsRequest setState(String state) {
        this.state = state;
        return this;
    }

    public Long getBeginTimestamp() {
        return beginTimestamp;
    }

    public DescribeEvaluationResultsRequest setBeginTimestamp(Long beginTimestamp) {
        this.beginTimestamp = beginTimestamp;
        return this;
    }

    public Long getEndTimestamp() {
        return endTimestamp;
    }

    public DescribeEvaluationResultsRequest setEndTimestamp(Long endTimestamp) {
        this.endTimestamp = endTimestamp;
        return this;
    }

    public Double getMinNormalizedScore() {
        return minNormalizedScore;
    }

    public DescribeEvaluationResultsRequest setMinNormalizedScore(Double minNormalizedScore) {
        this.minNormalizedScore = minNormalizedScore;
        return this;
    }

    public Double getMaxNormalizedScore() {
        return maxNormalizedScore;
    }

    public DescribeEvaluationResultsRequest setMaxNormalizedScore(Double maxNormalizedScore) {
        this.maxNormalizedScore = maxNormalizedScore;
        return this;
    }

    public Integer getLimit() {
        return limit;
    }

    public DescribeEvaluationResultsRequest setLimit(Integer limit) {
        this.limit = limit;
        return this;
    }

    public String getMarker() {
        return marker;
    }

    public DescribeEvaluationResultsRequest setMarker(String marker) {
        this.marker = marker;
        return this;
    }

}
