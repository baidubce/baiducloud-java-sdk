package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateEvaluatorRequest extends BaseBceRequest {

    /**
    * 评估器 ID。
    */
    private String id;

    /**
    * 评估器名称，不传保留原名，传了按新名重新校验唯一性。
    */
    private String name;

    /**
    * 评估器描述，整体覆盖。
    */
    private String description;

    /**
    * 评估器标签（评估方向），最多16个，单个最多64个字符，重复项自动去重。本次提交会覆盖原配置。
    */
    private List<String> tags;

    /**
    * 评估方法，可选项为 LLM_AS_A_JUDGE - 使用LLM进行评估 AGENT_AS_A_JUDGE - 使用Agent进行评估 CODE_AS_A_JUDGE - 使用代码进行评估。
    */
    private String method;

    /**
    * 评估器支持粒度，不传保留原值，可选项为 TRACE - 单轮对话 SESSION - 多轮会话。
    */
    private List<String> granules;

    /**
    * judgement
    */
    private EvalJudgementRequest judgement;

    public String getId() {
        return id;
    }

    public UpdateEvaluatorRequest setId(String id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public UpdateEvaluatorRequest setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public UpdateEvaluatorRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public List<String> getTags() {
        return tags;
    }

    public UpdateEvaluatorRequest setTags(List<String> tags) {
        this.tags = tags;
        return this;
    }

    public String getMethod() {
        return method;
    }

    public UpdateEvaluatorRequest setMethod(String method) {
        this.method = method;
        return this;
    }

    public List<String> getGranules() {
        return granules;
    }

    public UpdateEvaluatorRequest setGranules(List<String> granules) {
        this.granules = granules;
        return this;
    }

    public EvalJudgementRequest getJudgement() {
        return judgement;
    }

    public UpdateEvaluatorRequest setJudgement(EvalJudgementRequest judgement) {
        this.judgement = judgement;
        return this;
    }

}
