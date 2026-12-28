package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AnnotationAnswer {
    /**
     * 评分项配置 ID。
     */
    private String scoreConfigId;

    /**
     * 评分类型。enum 为枚举，number 为数值，boolean 为布尔，text 为文本。
     */
    private String dataType;

    /**
     * 评分值。boolean 使用布尔值，number 使用数值，text 使用字符串，enum 单选使用字符串，多选使用字符串数组。
     */
    private Object value;

    /**
     * 该项的判定理由，未填写时省略。
     */
    private String reason;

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
     * 来源队列 ID，供跳转。直接从 Trace 详情修改时省略队列字段。
     */
    private String queueId;

    /**
     * 修改时的来源队列名称。
     */
    private String queueName;

    public AnnotationAnswer setScoreConfigId(String scoreConfigId) {
        this.scoreConfigId = scoreConfigId;
        return this;
    }

    public String getScoreConfigId() {
        return this.scoreConfigId;
    }

    public AnnotationAnswer setDataType(String dataType) {
        this.dataType = dataType;
        return this;
    }

    public String getDataType() {
        return this.dataType;
    }

    public AnnotationAnswer setValue(Object value) {
        this.value = value;
        return this;
    }

    public Object getValue() {
        return this.value;
    }

    public AnnotationAnswer setReason(String reason) {
        this.reason = reason;
        return this;
    }

    public String getReason() {
        return this.reason;
    }

    public AnnotationAnswer setAnnotator(String annotator) {
        this.annotator = annotator;
        return this;
    }

    public String getAnnotator() {
        return this.annotator;
    }

    public AnnotationAnswer setAnnotatorName(String annotatorName) {
        this.annotatorName = annotatorName;
        return this;
    }

    public String getAnnotatorName() {
        return this.annotatorName;
    }

    public AnnotationAnswer setAnnotationTime(String annotationTime) {
        this.annotationTime = annotationTime;
        return this;
    }

    public String getAnnotationTime() {
        return this.annotationTime;
    }

    public AnnotationAnswer setQueueId(String queueId) {
        this.queueId = queueId;
        return this;
    }

    public String getQueueId() {
        return this.queueId;
    }

    public AnnotationAnswer setQueueName(String queueName) {
        this.queueName = queueName;
        return this;
    }

    public String getQueueName() {
        return this.queueName;
    }

    @Override
    public String toString() {
        return "AnnotationAnswer{" + "scoreConfigId=" + scoreConfigId + "\n" + "dataType=" + dataType + "\n" + "value=" + value + "\n" + "reason=" + reason + "\n" + "annotator="
                + annotator + "\n" + "annotatorName=" + annotatorName + "\n" + "annotationTime=" + annotationTime + "\n" + "queueId=" + queueId + "\n" + "queueName=" + queueName
                + "\n" + "}";
    }

}