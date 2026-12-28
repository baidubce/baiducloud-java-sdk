package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AnnotationQueueItem {
    /**
     * 首次入队时由服务端生成的队列项 ID。
     */
    private String itemId;

    /**
     * 标注对象类型，取 TRACE。
     */
    private String objectType;

    /**
     * 源对象 ID，TRACE 对应 Trace ID。
     */
    private String objectId;

    /**
     * 源 Trace 的输入，与 DescribeLLMTraces 的 input 一致。源 Trace 已过期时返回 null。
     */
    private Object input;

    /**
     * 源 Trace 的输出，与 DescribeLLMTraces 的 output 一致。源 Trace 已过期时返回 null。
     */
    private Object output;

    /**
     * 待办状态，PENDING 待处理，COMPLETED 已完成。
     */
    private String status;

    /**
     * 本队列已填写的评分项，按 scoreConfigId 对应表头。待标注时为 []，编辑前需另查 Trace 完整答案。
     */
    private List<AnnotationAnswer> scores;

    /**
     * 本条 Trace 的综合评分。对本队列已填数值项按 (value - min) / (max - min) 归一化后取平均 按当前范围计算，超范围的历史分值按最近端点计算。0 分参与统计，无有效数值时省略。
     */
    private Double normalizedScoreAvg;

    /**
     * 标注人的 IAM 用户 ID，可用于筛选队列项。
     */
    private String annotator;

    /**
     * 标注人用户名，未获取到时省略。
     */
    private String annotatorName;

    /**
     * 该项最后修改时间，UTC。
     */
    private String annotationTime;

    /**
     * 最近更新时间，使用 UTC 时间。
     */
    private String updatedTimestamp;

    /**
     * 源 Trace 的开始时间，UTC。
     */
    private String startTime;

    /**
     * 源 Trace 的结束时间，UTC。
     */
    private String endTime;

    public AnnotationQueueItem setItemId(String itemId) {
        this.itemId = itemId;
        return this;
    }

    public String getItemId() {
        return this.itemId;
    }

    public AnnotationQueueItem setObjectType(String objectType) {
        this.objectType = objectType;
        return this;
    }

    public String getObjectType() {
        return this.objectType;
    }

    public AnnotationQueueItem setObjectId(String objectId) {
        this.objectId = objectId;
        return this;
    }

    public String getObjectId() {
        return this.objectId;
    }

    public AnnotationQueueItem setInput(Object input) {
        this.input = input;
        return this;
    }

    public Object getInput() {
        return this.input;
    }

    public AnnotationQueueItem setOutput(Object output) {
        this.output = output;
        return this;
    }

    public Object getOutput() {
        return this.output;
    }

    public AnnotationQueueItem setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getStatus() {
        return this.status;
    }

    public AnnotationQueueItem setScores(List<AnnotationAnswer> scores) {
        this.scores = scores;
        return this;
    }

    public List<AnnotationAnswer> getScores() {
        return this.scores;
    }

    public AnnotationQueueItem setNormalizedScoreAvg(Double normalizedScoreAvg) {
        this.normalizedScoreAvg = normalizedScoreAvg;
        return this;
    }

    public Double getNormalizedScoreAvg() {
        return this.normalizedScoreAvg;
    }

    public AnnotationQueueItem setAnnotator(String annotator) {
        this.annotator = annotator;
        return this;
    }

    public String getAnnotator() {
        return this.annotator;
    }

    public AnnotationQueueItem setAnnotatorName(String annotatorName) {
        this.annotatorName = annotatorName;
        return this;
    }

    public String getAnnotatorName() {
        return this.annotatorName;
    }

    public AnnotationQueueItem setAnnotationTime(String annotationTime) {
        this.annotationTime = annotationTime;
        return this;
    }

    public String getAnnotationTime() {
        return this.annotationTime;
    }

    public AnnotationQueueItem setUpdatedTimestamp(String updatedTimestamp) {
        this.updatedTimestamp = updatedTimestamp;
        return this;
    }

    public String getUpdatedTimestamp() {
        return this.updatedTimestamp;
    }

    public AnnotationQueueItem setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public AnnotationQueueItem setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    public String getEndTime() {
        return this.endTime;
    }

    @Override
    public String toString() {
        return "AnnotationQueueItem{" + "itemId=" + itemId + "\n" + "objectType=" + objectType + "\n" + "objectId=" + objectId + "\n" + "input=" + input + "\n" + "output="
                + output + "\n" + "status=" + status + "\n" + "scores=" + scores + "\n" + "normalizedScoreAvg=" + normalizedScoreAvg + "\n" + "annotator=" + annotator + "\n"
                + "annotatorName=" + annotatorName + "\n" + "annotationTime=" + annotationTime + "\n" + "updatedTimestamp=" + updatedTimestamp + "\n" + "startTime=" + startTime
                + "\n" + "endTime=" + endTime + "\n" + "}";
    }

}