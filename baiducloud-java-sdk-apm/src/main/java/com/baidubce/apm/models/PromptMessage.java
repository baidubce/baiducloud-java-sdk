package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PromptMessage {
    /**
     * 消息角色，例如 system 或 user。
     */
    private String role;

    /**
     * 消息正文，使用 {{input}} 引用记录输入。
     */
    private String content;

    public PromptMessage setRole(String role) {
        this.role = role;
        return this;
    }

    public String getRole() {
        return this.role;
    }

    public PromptMessage setContent(String content) {
        this.content = content;
        return this;
    }

    public String getContent() {
        return this.content;
    }

    @Override
    public String toString() {
        return "PromptMessage{" + "role=" + role + "\n" + "content=" + content + "\n" + "}";
    }

}