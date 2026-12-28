package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Annotators {
    /**
     * 标注人的 IAM 用户 ID，可用于筛选队列项。
     */
    private String annotator;

    /**
     * 标注人用户名，未获取到时省略。
     */
    private String annotatorName;

    public Annotators setAnnotator(String annotator) {
        this.annotator = annotator;
        return this;
    }

    public String getAnnotator() {
        return this.annotator;
    }

    public Annotators setAnnotatorName(String annotatorName) {
        this.annotatorName = annotatorName;
        return this;
    }

    public String getAnnotatorName() {
        return this.annotatorName;
    }

    @Override
    public String toString() {
        return "Annotators{" + "annotator=" + annotator + "\n" + "annotatorName=" + annotatorName + "\n" + "}";
    }

}