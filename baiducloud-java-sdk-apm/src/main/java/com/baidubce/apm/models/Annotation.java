package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Annotation {
    /**
     * 最近一次保存时提交的源 Trace 起止时间，UTC，精确到毫秒。
     */
    private String startTime;

    /**
     * 结束时间，使用 UTC 时间。
     */
    private String endTime;

    /**
     * 按最后修改时间倒序排列的评分项，同一评分项只保留一个当前答案。
     */
    private List<AnnotationAnswer> scores;

    /**
     * 标注人的 IAM 用户 ID，可用于筛选队列项。
     */
    private String annotator;

    /**
     * 标注人用户名，未获取到时省略。
     */
    private String annotatorName;

    /**
     * UTC，精确到毫秒。无 queueId 时来源为 Trace 详情页。
     */
    private String annotationTime;

    public Annotation setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public Annotation setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public Annotation setScores(List<AnnotationAnswer> scores) {
        this.scores = scores;
        return this;
    }

    public List<AnnotationAnswer> getScores() {
        return this.scores;
    }

    public Annotation setAnnotator(String annotator) {
        this.annotator = annotator;
        return this;
    }

    public String getAnnotator() {
        return this.annotator;
    }

    public Annotation setAnnotatorName(String annotatorName) {
        this.annotatorName = annotatorName;
        return this;
    }

    public String getAnnotatorName() {
        return this.annotatorName;
    }

    public Annotation setAnnotationTime(String annotationTime) {
        this.annotationTime = annotationTime;
        return this;
    }

    public String getAnnotationTime() {
        return this.annotationTime;
    }

    @Override
    public String toString() {
        return "Annotation{" + "startTime=" + startTime + "\n" + "endTime=" + endTime + "\n" + "scores=" + scores + "\n" + "annotator=" + annotator + "\n" + "annotatorName="
                + annotatorName + "\n" + "annotationTime=" + annotationTime + "\n" + "}";
    }

}