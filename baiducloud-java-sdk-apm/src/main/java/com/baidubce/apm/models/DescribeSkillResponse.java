package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeSkillResponse extends BaseBceResponse {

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
    * Skill ID。
    */
    private String id;

    /**
    * skill名称。
    */
    private String name;

    /**
    * Skill 描述，最多 1000 字节，更新时整体覆盖。
    */
    private String description;

    /**
    * skill来源，可选项为 BUILTIN - 系统预置 CUSTOM - 用户自定义。
    */
    private String source;

    /**
    * 创建时间，使用 UTC 时间。
    */
    private String createdTimestamp;

    /**
    * 最近更新时间，使用 UTC 时间。
    */
    private String updatedTimestamp;

    /**
    * 被评估器挂载的数量，仅对自定义skill统计，内置skill恒为0。
    */
    private Integer refEvaluatorCount;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeSkillResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeSkillResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeSkillResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeSkillResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public String getId() {
        return id;
    }

    public DescribeSkillResponse setId(String id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public DescribeSkillResponse setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public DescribeSkillResponse setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getSource() {
        return source;
    }

    public DescribeSkillResponse setSource(String source) {
        this.source = source;
        return this;
    }

    public String getCreatedTimestamp() {
        return createdTimestamp;
    }

    public DescribeSkillResponse setCreatedTimestamp(String createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
        return this;
    }

    public String getUpdatedTimestamp() {
        return updatedTimestamp;
    }

    public DescribeSkillResponse setUpdatedTimestamp(String updatedTimestamp) {
        this.updatedTimestamp = updatedTimestamp;
        return this;
    }

    public Integer getRefEvaluatorCount() {
        return refEvaluatorCount;
    }

    public DescribeSkillResponse setRefEvaluatorCount(Integer refEvaluatorCount) {
        this.refEvaluatorCount = refEvaluatorCount;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeSkillResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n" + "id=" + id + "\n"
                + "name=" + name + "\n" + "description=" + description + "\n" + "source=" + source + "\n" + "createdTimestamp=" + createdTimestamp + "\n" + "updatedTimestamp="
                + updatedTimestamp + "\n" + "refEvaluatorCount=" + refEvaluatorCount + "\n" + "}";
    }

}
