package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AnnotationQueueSummary {
    /**
     * 标注队列 ID。
     */
    private String queueId;

    /**
     * 队列名称。
     */
    private String name;

    /**
     * 向审核人展示的队列说明，未填写时为 null。
     */
    private String description;

    /**
     * 本队列的评分项配置 ID，数组顺序即表单顺序。
     */
    private List<String> scoreConfigIds;

    /**
     * 完成审核时必须填写的评分项 ID。
     */
    private List<String> requiredScoreConfigIds;

    /**
     * 展示判定理由输入框的评分项，须为 scoreConfigIds 的子集。
     */
    private List<String> reasonEnabledScoreConfigIds;

    /**
     * 要求填写判定理由的评分项 ID，必须是 reasonEnabledScoreConfigIds 的子集。
     */
    private List<String> reasonRequiredScoreConfigIds;

    /**
     * 本队列已标注的 Trace 数，按队列项状态 COMPLETED 统计。
     */
    private Integer completedCount;

    /**
     * 本队列待标注的 Trace 数，按队列项状态 PENDING 统计。
     */
    private Integer pendingCount;

    /**
     * 最近更新时间，使用 UTC 时间。
     */
    private String updatedTimestamp;

    public AnnotationQueueSummary setQueueId(String queueId) {
        this.queueId = queueId;
        return this;
    }

    public String getQueueId() {
        return this.queueId;
    }

    public AnnotationQueueSummary setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public AnnotationQueueSummary setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public AnnotationQueueSummary setScoreConfigIds(List<String> scoreConfigIds) {
        this.scoreConfigIds = scoreConfigIds;
        return this;
    }

    public List<String> getScoreConfigIds() {
        return this.scoreConfigIds;
    }

    public AnnotationQueueSummary setRequiredScoreConfigIds(List<String> requiredScoreConfigIds) {
        this.requiredScoreConfigIds = requiredScoreConfigIds;
        return this;
    }

    public List<String> getRequiredScoreConfigIds() {
        return this.requiredScoreConfigIds;
    }

    public AnnotationQueueSummary setReasonEnabledScoreConfigIds(List<String> reasonEnabledScoreConfigIds) {
        this.reasonEnabledScoreConfigIds = reasonEnabledScoreConfigIds;
        return this;
    }

    public List<String> getReasonEnabledScoreConfigIds() {
        return this.reasonEnabledScoreConfigIds;
    }

    public AnnotationQueueSummary setReasonRequiredScoreConfigIds(List<String> reasonRequiredScoreConfigIds) {
        this.reasonRequiredScoreConfigIds = reasonRequiredScoreConfigIds;
        return this;
    }

    public List<String> getReasonRequiredScoreConfigIds() {
        return this.reasonRequiredScoreConfigIds;
    }

    public AnnotationQueueSummary setCompletedCount(Integer completedCount) {
        this.completedCount = completedCount;
        return this;
    }

    public Integer getCompletedCount() {
        return this.completedCount;
    }

    public AnnotationQueueSummary setPendingCount(Integer pendingCount) {
        this.pendingCount = pendingCount;
        return this;
    }

    public Integer getPendingCount() {
        return this.pendingCount;
    }

    public AnnotationQueueSummary setUpdatedTimestamp(String updatedTimestamp) {
        this.updatedTimestamp = updatedTimestamp;
        return this;
    }

    public String getUpdatedTimestamp() {
        return this.updatedTimestamp;
    }

    @Override
    public String toString() {
        return "AnnotationQueueSummary{" + "queueId=" + queueId + "\n" + "name=" + name + "\n" + "description=" + description + "\n" + "scoreConfigIds=" + scoreConfigIds + "\n"
                + "requiredScoreConfigIds=" + requiredScoreConfigIds + "\n" + "reasonEnabledScoreConfigIds=" + reasonEnabledScoreConfigIds + "\n" + "reasonRequiredScoreConfigIds="
                + reasonRequiredScoreConfigIds + "\n" + "completedCount=" + completedCount + "\n" + "pendingCount=" + pendingCount + "\n" + "updatedTimestamp=" + updatedTimestamp
                + "\n" + "}";
    }

}