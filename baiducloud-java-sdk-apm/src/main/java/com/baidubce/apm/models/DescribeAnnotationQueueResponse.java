package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeAnnotationQueueResponse extends BaseBceResponse {

    /**
    * 请求是否成功。
    */
    private Boolean success;

    /**
    * 业务状态码。成功时为 OK。
    */
    private String code;

    /**
    * 错误说明，成功时可省略。
    */
    private String message;

    /**
    * 失败时返回的请求 ID。
    */
    private String requestId;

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
    * 该队列中待标注的 Trace 数（PENDING）。
    */
    private Integer pendingCount;

    /**
    * 该队列中已完成标注的 Trace 数（COMPLETED）。
    */
    private Integer completedCount;

    /**
    * 队列综合评分 = 有效数值评分的归一化分之和 / 有效数值评分条数 仅统计已完成的 Trace 在本队列绑定的数值项上的评分。每个已填数值项计 1 条，含 0 分。无有效数值评分时省略。
    */
    private Double normalizedScoreAvg;

    /**
    * 队列中各评分项的得分统计，按 scoreConfigIds 顺序返回，不受分页和筛选条件影响。
    */
    private List<AnnotationScoreStatistic> scoreConfigStatistics;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeAnnotationQueueResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeAnnotationQueueResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeAnnotationQueueResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeAnnotationQueueResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public String getQueueId() {
        return queueId;
    }

    public DescribeAnnotationQueueResponse setQueueId(String queueId) {
        this.queueId = queueId;
        return this;
    }

    public String getName() {
        return name;
    }

    public DescribeAnnotationQueueResponse setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public DescribeAnnotationQueueResponse setDescription(String description) {
        this.description = description;
        return this;
    }

    public List<String> getScoreConfigIds() {
        return scoreConfigIds;
    }

    public DescribeAnnotationQueueResponse setScoreConfigIds(List<String> scoreConfigIds) {
        this.scoreConfigIds = scoreConfigIds;
        return this;
    }

    public List<String> getRequiredScoreConfigIds() {
        return requiredScoreConfigIds;
    }

    public DescribeAnnotationQueueResponse setRequiredScoreConfigIds(List<String> requiredScoreConfigIds) {
        this.requiredScoreConfigIds = requiredScoreConfigIds;
        return this;
    }

    public List<String> getReasonEnabledScoreConfigIds() {
        return reasonEnabledScoreConfigIds;
    }

    public DescribeAnnotationQueueResponse setReasonEnabledScoreConfigIds(List<String> reasonEnabledScoreConfigIds) {
        this.reasonEnabledScoreConfigIds = reasonEnabledScoreConfigIds;
        return this;
    }

    public List<String> getReasonRequiredScoreConfigIds() {
        return reasonRequiredScoreConfigIds;
    }

    public DescribeAnnotationQueueResponse setReasonRequiredScoreConfigIds(List<String> reasonRequiredScoreConfigIds) {
        this.reasonRequiredScoreConfigIds = reasonRequiredScoreConfigIds;
        return this;
    }

    public Integer getPendingCount() {
        return pendingCount;
    }

    public DescribeAnnotationQueueResponse setPendingCount(Integer pendingCount) {
        this.pendingCount = pendingCount;
        return this;
    }

    public Integer getCompletedCount() {
        return completedCount;
    }

    public DescribeAnnotationQueueResponse setCompletedCount(Integer completedCount) {
        this.completedCount = completedCount;
        return this;
    }

    public Double getNormalizedScoreAvg() {
        return normalizedScoreAvg;
    }

    public DescribeAnnotationQueueResponse setNormalizedScoreAvg(Double normalizedScoreAvg) {
        this.normalizedScoreAvg = normalizedScoreAvg;
        return this;
    }

    public List<AnnotationScoreStatistic> getScoreConfigStatistics() {
        return scoreConfigStatistics;
    }

    public DescribeAnnotationQueueResponse setScoreConfigStatistics(List<AnnotationScoreStatistic> scoreConfigStatistics) {
        this.scoreConfigStatistics = scoreConfigStatistics;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeAnnotationQueueResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n"
                + "queueId=" + queueId + "\n" + "name=" + name + "\n" + "description=" + description + "\n" + "scoreConfigIds=" + scoreConfigIds + "\n" + "requiredScoreConfigIds="
                + requiredScoreConfigIds + "\n" + "reasonEnabledScoreConfigIds=" + reasonEnabledScoreConfigIds + "\n" + "reasonRequiredScoreConfigIds="
                + reasonRequiredScoreConfigIds + "\n" + "pendingCount=" + pendingCount + "\n" + "completedCount=" + completedCount + "\n" + "normalizedScoreAvg="
                + normalizedScoreAvg + "\n" + "scoreConfigStatistics=" + scoreConfigStatistics + "\n" + "}";
    }

}
