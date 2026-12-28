package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvalRunBrief {
    /**
     * 当前运行的评估任务 ID。
     */
    private String id;

    /**
     * 当前运行的评估任务名称。
     */
    private String name;

    /**
     * CONTINUOUS / BACKFILL。
     */
    private String mode;

    /**
     * 仅返回RUNNING任务。
     */
    private String state;

    /**
     * 任务选择的判定模型。
     */
    private String llmApiId;

    /**
     * llmApi
     */
    private EvalLLMApiBrief llmApi;

    /**
     * 创建时间，使用 UTC 时间。
     */
    private String createdTimestamp;

    /**
     * 启动时间，UTC。
     */
    private String beginTimestamp;

    public EvalRunBrief setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public EvalRunBrief setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public EvalRunBrief setMode(String mode) {
        this.mode = mode;
        return this;
    }

    public String getMode() {
        return this.mode;
    }

    public EvalRunBrief setState(String state) {
        this.state = state;
        return this;
    }

    public String getState() {
        return this.state;
    }

    public EvalRunBrief setLlmApiId(String llmApiId) {
        this.llmApiId = llmApiId;
        return this;
    }

    public String getLlmApiId() {
        return this.llmApiId;
    }

    public EvalRunBrief setLlmApi(EvalLLMApiBrief llmApi) {
        this.llmApi = llmApi;
        return this;
    }

    public EvalLLMApiBrief getLlmApi() {
        return this.llmApi;
    }

    public EvalRunBrief setCreatedTimestamp(String createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
        return this;
    }

    public String getCreatedTimestamp() {
        return this.createdTimestamp;
    }

    public EvalRunBrief setBeginTimestamp(String beginTimestamp) {
        this.beginTimestamp = beginTimestamp;
        return this;
    }

    public String getBeginTimestamp() {
        return this.beginTimestamp;
    }

    @Override
    public String toString() {
        return "EvalRunBrief{" + "id=" + id + "\n" + "name=" + name + "\n" + "mode=" + mode + "\n" + "state=" + state + "\n" + "llmApiId=" + llmApiId + "\n" + "llmApi=" + llmApi
                + "\n" + "createdTimestamp=" + createdTimestamp + "\n" + "beginTimestamp=" + beginTimestamp + "\n" + "}";
    }

}