package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateAnnotationQueueRequest extends BaseBceRequest {

    /**
    * 标注队列 ID。以下字段至少传一项，省略时保留原值。
    */
    private String queueId;

    /**
    * 新的队列名称，1–20 个字符，仅支持汉字、英文字母、数字、短横线和下划线。同租户同实例内队列名称唯一，区分大小写。
    */
    private String name;

    /**
    * 新的队列说明，最多 200 个字符，null 或空串清除。
    */
    private String description;

    /**
    * 替换表单评分项及顺序。至少保留一个有效评分项，不能重复或传 []。
    */
    private List<String> scoreConfigIds;

    /**
    * 替换必填评分项，须为 scoreConfigIds 的子集。以下三个数组均可传 [] 清空。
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

    public String getQueueId() {
        return queueId;
    }

    public UpdateAnnotationQueueRequest setQueueId(String queueId) {
        this.queueId = queueId;
        return this;
    }

    public String getName() {
        return name;
    }

    public UpdateAnnotationQueueRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public UpdateAnnotationQueueRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public List<String> getScoreConfigIds() {
        return scoreConfigIds;
    }

    public UpdateAnnotationQueueRequest setScoreConfigIds(List<String> scoreConfigIds) {
        this.scoreConfigIds = scoreConfigIds;
        return this;
    }

    public List<String> getRequiredScoreConfigIds() {
        return requiredScoreConfigIds;
    }

    public UpdateAnnotationQueueRequest setRequiredScoreConfigIds(List<String> requiredScoreConfigIds) {
        this.requiredScoreConfigIds = requiredScoreConfigIds;
        return this;
    }

    public List<String> getReasonEnabledScoreConfigIds() {
        return reasonEnabledScoreConfigIds;
    }

    public UpdateAnnotationQueueRequest setReasonEnabledScoreConfigIds(List<String> reasonEnabledScoreConfigIds) {
        this.reasonEnabledScoreConfigIds = reasonEnabledScoreConfigIds;
        return this;
    }

    public List<String> getReasonRequiredScoreConfigIds() {
        return reasonRequiredScoreConfigIds;
    }

    public UpdateAnnotationQueueRequest setReasonRequiredScoreConfigIds(List<String> reasonRequiredScoreConfigIds) {
        this.reasonRequiredScoreConfigIds = reasonRequiredScoreConfigIds;
        return this;
    }

}
