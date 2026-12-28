package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateAnnotationQueueRequest extends BaseBceRequest {

    /**
    * 队列名称，1–20 个字符，仅支持汉字、英文字母、数字、短横线和下划线。同租户同实例内队列名称唯一，区分大小写。
    */
    private String name;

    /**
    * 队列说明，最多 200 个字符，null 或空字符串表示未填写。
    */
    private String description;

    /**
    * 至少绑定一个当前实例的有效评分项。ID 不得重复，数组顺序即表单顺序。
    */
    private List<String> scoreConfigIds;

    /**
    * 完成审核时必须填写的评分项，默认 []。
    */
    private List<String> requiredScoreConfigIds;

    /**
    * 展示判定理由输入框的评分项，须为 scoreConfigIds 的子集，默认 []。
    */
    private List<String> reasonEnabledScoreConfigIds;

    /**
    * 要求填写判定理由的评分项 ID，必须是 reasonEnabledScoreConfigIds 的子集。
    */
    private List<String> reasonRequiredScoreConfigIds;

    public String getName() {
        return name;
    }

    public CreateAnnotationQueueRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateAnnotationQueueRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public List<String> getScoreConfigIds() {
        return scoreConfigIds;
    }

    public CreateAnnotationQueueRequest setScoreConfigIds(List<String> scoreConfigIds) {
        this.scoreConfigIds = scoreConfigIds;
        return this;
    }

    public List<String> getRequiredScoreConfigIds() {
        return requiredScoreConfigIds;
    }

    public CreateAnnotationQueueRequest setRequiredScoreConfigIds(List<String> requiredScoreConfigIds) {
        this.requiredScoreConfigIds = requiredScoreConfigIds;
        return this;
    }

    public List<String> getReasonEnabledScoreConfigIds() {
        return reasonEnabledScoreConfigIds;
    }

    public CreateAnnotationQueueRequest setReasonEnabledScoreConfigIds(List<String> reasonEnabledScoreConfigIds) {
        this.reasonEnabledScoreConfigIds = reasonEnabledScoreConfigIds;
        return this;
    }

    public List<String> getReasonRequiredScoreConfigIds() {
        return reasonRequiredScoreConfigIds;
    }

    public CreateAnnotationQueueRequest setReasonRequiredScoreConfigIds(List<String> reasonRequiredScoreConfigIds) {
        this.reasonRequiredScoreConfigIds = reasonRequiredScoreConfigIds;
        return this;
    }

}
