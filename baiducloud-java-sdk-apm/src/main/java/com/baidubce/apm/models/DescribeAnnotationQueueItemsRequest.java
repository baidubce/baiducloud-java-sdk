package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeAnnotationQueueItemsRequest extends BaseBceRequest {

    /**
    * 标注队列 ID。
    */
    private String queueId;

    /**
    * 筛选 PENDING 或 COMPLETED，省略查全部。
    */
    private String status;

    /**
    * 按 Trace ID 精确匹配。
    */
    private List<String> traceIds;

    /**
    * 标注人的 IAM 用户 ID，可用于筛选队列项。
    */
    private String annotator;

    /**
    * 按 BLS 分词匹配，Trace 的输入或输出任一命中即可。去掉首尾空白后为空则忽略。
    */
    private String inputOutputKeyword;

    /**
    * 综合评分下限，含此值。上下限取值均为 [0, 1]，可单独传。传任一端时，未计分的 Trace 不命中。
    */
    private Double minNormalizedScoreAvg;

    /**
    * 综合评分上限，含此值。两端都传时，上限不得小于下限。
    */
    private Double maxNormalizedScoreAvg;

    /**
    * 按本队列评分项及取值筛选，只匹配已完成项。各条件取交集，先筛选再分页。
    */
    private List<AnnotationScoreFilter> scoreFilters;

    /**
    * 默认 annotationTime，待标注在前，已完成项按本队列提交时间排序。也支持 updatedTimestamp、normalizedScoreAvg（无分项排最后）。
    */
    private String orderBy;

    /**
    * asc 升序，desc 降序，默认 desc。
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

    public String getQueueId() {
        return queueId;
    }

    public DescribeAnnotationQueueItemsRequest setQueueId(String queueId) {
        this.queueId = queueId;
        return this;
    }

    public String getStatus() {
        return status;
    }

    public DescribeAnnotationQueueItemsRequest setStatus(String status) {
        this.status = status;
        return this;
    }

    public List<String> getTraceIds() {
        return traceIds;
    }

    public DescribeAnnotationQueueItemsRequest setTraceIds(List<String> traceIds) {
        this.traceIds = traceIds;
        return this;
    }

    public String getAnnotator() {
        return annotator;
    }

    public DescribeAnnotationQueueItemsRequest setAnnotator(String annotator) {
        this.annotator = annotator;
        return this;
    }

    public String getInputOutputKeyword() {
        return inputOutputKeyword;
    }

    public DescribeAnnotationQueueItemsRequest setInputOutputKeyword(String inputOutputKeyword) {
        this.inputOutputKeyword = inputOutputKeyword;
        return this;
    }

    public Double getMinNormalizedScoreAvg() {
        return minNormalizedScoreAvg;
    }

    public DescribeAnnotationQueueItemsRequest setMinNormalizedScoreAvg(Double minNormalizedScoreAvg) {
        this.minNormalizedScoreAvg = minNormalizedScoreAvg;
        return this;
    }

    public Double getMaxNormalizedScoreAvg() {
        return maxNormalizedScoreAvg;
    }

    public DescribeAnnotationQueueItemsRequest setMaxNormalizedScoreAvg(Double maxNormalizedScoreAvg) {
        this.maxNormalizedScoreAvg = maxNormalizedScoreAvg;
        return this;
    }

    public List<AnnotationScoreFilter> getScoreFilters() {
        return scoreFilters;
    }

    public DescribeAnnotationQueueItemsRequest setScoreFilters(List<AnnotationScoreFilter> scoreFilters) {
        this.scoreFilters = scoreFilters;
        return this;
    }

    public String getOrderBy() {
        return orderBy;
    }

    public DescribeAnnotationQueueItemsRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public String getOrder() {
        return order;
    }

    public DescribeAnnotationQueueItemsRequest setOrder(String order) {
        this.order = order;
        return this;
    }

    public Integer getPageNo() {
        return pageNo;
    }

    public DescribeAnnotationQueueItemsRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public DescribeAnnotationQueueItemsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

}
