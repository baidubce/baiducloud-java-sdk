package com.baidubce.apm.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DescribeEvaluatorResponse extends BaseBceResponse {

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
    * 评估器 ID。
    */
    private String id;

    /**
    * 评估器名称。
    */
    private String name;

    /**
    * 评估器描述。
    */
    private String description;

    /**
    * 创建时间，使用 UTC 时间。
    */
    private String createdTimestamp;

    /**
    * 最近更新时间，使用 UTC 时间。
    */
    private String updatedTimestamp;

    /**
    * 来源。BUILTIN 表示预置，CUSTOM 表示自定义。
    */
    private String source;

    /**
    * 评估器标签。
    */
    private List<String> tags;

    /**
    * 评估方法，LLM_AS_A_JUDGE 表示模型评估，AGENT_AS_A_JUDGE 表示智能体评估，CODE_AS_A_JUDGE 表示代码评估。
    */
    private String method;

    /**
    * 评估器支持粒度，可选项为 TRACE - 单轮对话 SESSION - 多轮会话。
    */
    private List<String> granules;

    /**
    * judgement
    */
    private EvalJudgement judgement;

    public Boolean getSuccess() {
        return success;
    }

    public DescribeEvaluatorResponse setSuccess(Boolean success) {
        this.success = success;
        return this;
    }

    public String getCode() {
        return code;
    }

    public DescribeEvaluatorResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public DescribeEvaluatorResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getRequestId() {
        return requestId;
    }

    public DescribeEvaluatorResponse setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }

    public String getId() {
        return id;
    }

    public DescribeEvaluatorResponse setId(String id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public DescribeEvaluatorResponse setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public DescribeEvaluatorResponse setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getCreatedTimestamp() {
        return createdTimestamp;
    }

    public DescribeEvaluatorResponse setCreatedTimestamp(String createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
        return this;
    }

    public String getUpdatedTimestamp() {
        return updatedTimestamp;
    }

    public DescribeEvaluatorResponse setUpdatedTimestamp(String updatedTimestamp) {
        this.updatedTimestamp = updatedTimestamp;
        return this;
    }

    public String getSource() {
        return source;
    }

    public DescribeEvaluatorResponse setSource(String source) {
        this.source = source;
        return this;
    }

    public List<String> getTags() {
        return tags;
    }

    public DescribeEvaluatorResponse setTags(List<String> tags) {
        this.tags = tags;
        return this;
    }

    public String getMethod() {
        return method;
    }

    public DescribeEvaluatorResponse setMethod(String method) {
        this.method = method;
        return this;
    }

    public List<String> getGranules() {
        return granules;
    }

    public DescribeEvaluatorResponse setGranules(List<String> granules) {
        this.granules = granules;
        return this;
    }

    public EvalJudgement getJudgement() {
        return judgement;
    }

    public DescribeEvaluatorResponse setJudgement(EvalJudgement judgement) {
        this.judgement = judgement;
        return this;
    }

    @Override
    public String toString() {
        return "DescribeEvaluatorResponse{" + "success=" + success + "\n" + "code=" + code + "\n" + "message=" + message + "\n" + "requestId=" + requestId + "\n" + "id=" + id
                + "\n" + "name=" + name + "\n" + "description=" + description + "\n" + "createdTimestamp=" + createdTimestamp + "\n" + "updatedTimestamp=" + updatedTimestamp
                + "\n" + "source=" + source + "\n" + "tags=" + tags + "\n" + "method=" + method + "\n" + "granules=" + granules + "\n" + "judgement=" + judgement + "\n" + "}";
    }

}
