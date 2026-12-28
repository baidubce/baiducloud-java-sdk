package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SaveAnnotationRequest extends BaseBceRequest {

    /**
    * 待标注的 Trace ID。
    */
    private String traceId;

    /**
    * 源 Trace 开始时间，UTC，精确到毫秒。从队列提交时取队列项的 startTime。
    */
    private String startTime;

    /**
    * 源 Trace 结束时间，不能早于开始时间。清空答案时也要传入两个时间。
    */
    private String endTime;

    /**
    * 从队列提交时传当前队列 ID，同时记录本队列项的完成人和提交时间。Trace 详情页提交时省略。
    */
    private String queueId;

    /**
    * 完整的评分项列表，同一 scoreConfigId 只能出现一次。保存时全量覆盖，未传的评分项会被清除。
    */
    private List<AnnotationAnswer> scores;

    public String getTraceId() {
        return traceId;
    }

    public SaveAnnotationRequest setTraceId(String traceId) {
        this.traceId = traceId;
        return this;
    }

    public String getStartTime() {
        return startTime;
    }

    public SaveAnnotationRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    public String getEndTime() {
        return endTime;
    }

    public SaveAnnotationRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    public String getQueueId() {
        return queueId;
    }

    public SaveAnnotationRequest setQueueId(String queueId) {
        this.queueId = queueId;
        return this;
    }

    public List<AnnotationAnswer> getScores() {
        return scores;
    }

    public SaveAnnotationRequest setScores(List<AnnotationAnswer> scores) {
        this.scores = scores;
        return this;
    }

}
