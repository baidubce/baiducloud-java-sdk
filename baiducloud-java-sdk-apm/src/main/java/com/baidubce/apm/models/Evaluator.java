package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Evaluator {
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
     * 评估器支持粒度。
     */
    private List<String> granules;

    /**
     * judgement
     */
    private EvalJudgement judgement;

    public Evaluator setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public Evaluator setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public Evaluator setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getDescription() {
        return this.description;
    }

    public Evaluator setCreatedTimestamp(String createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
        return this;
    }

    public String getCreatedTimestamp() {
        return this.createdTimestamp;
    }

    public Evaluator setUpdatedTimestamp(String updatedTimestamp) {
        this.updatedTimestamp = updatedTimestamp;
        return this;
    }

    public String getUpdatedTimestamp() {
        return this.updatedTimestamp;
    }

    public Evaluator setSource(String source) {
        this.source = source;
        return this;
    }

    public String getSource() {
        return this.source;
    }

    public Evaluator setTags(List<String> tags) {
        this.tags = tags;
        return this;
    }

    public List<String> getTags() {
        return this.tags;
    }

    public Evaluator setMethod(String method) {
        this.method = method;
        return this;
    }

    public String getMethod() {
        return this.method;
    }

    public Evaluator setGranules(List<String> granules) {
        this.granules = granules;
        return this;
    }

    public List<String> getGranules() {
        return this.granules;
    }

    public Evaluator setJudgement(EvalJudgement judgement) {
        this.judgement = judgement;
        return this;
    }

    public EvalJudgement getJudgement() {
        return this.judgement;
    }

    @Override
    public String toString() {
        return "Evaluator{" + "id=" + id + "\n" + "name=" + name + "\n" + "description=" + description + "\n" + "createdTimestamp=" + createdTimestamp + "\n" + "updatedTimestamp="
                + updatedTimestamp + "\n" + "source=" + source + "\n" + "tags=" + tags + "\n" + "method=" + method + "\n" + "granules=" + granules + "\n" + "judgement="
                + judgement + "\n" + "}";
    }

}