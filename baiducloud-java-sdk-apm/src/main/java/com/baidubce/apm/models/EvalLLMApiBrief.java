package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class EvalLLMApiBrief {
    /**
     * 评估模型服务 ID。
     */
    private String id;

    /**
     * 评估模型服务名称。
     */
    private String name;

    /**
     * 来源。BUILTIN 表示预置，CUSTOM 表示自定义。
     */
    private String source;

    public EvalLLMApiBrief setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public EvalLLMApiBrief setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public EvalLLMApiBrief setSource(String source) {
        this.source = source;
        return this;
    }

    public String getSource() {
        return this.source;
    }

    @Override
    public String toString() {
        return "EvalLLMApiBrief{" + "id=" + id + "\n" + "name=" + name + "\n" + "source=" + source + "\n" + "}";
    }

}