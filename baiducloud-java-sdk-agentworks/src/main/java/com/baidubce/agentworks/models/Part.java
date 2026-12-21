package com.baidubce.agentworks.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Part {
    /**
     * 片段类型：step-start、reasoning、text、step-finish。
     */
    private String type;

    /**
     * 片段内容。step-start 与 step-finish 为空串。
     */
    private String text;

    public Part setType(String type) {
        this.type = type;
        return this;
    }

    public String getType() {
        return this.type;
    }

    public Part setText(String text) {
        this.text = text;
        return this;
    }

    public String getText() {
        return this.text;
    }

    @Override
    public String toString() {
        return "Part{" + "type=" + type + "\n" + "text=" + text + "\n" + "}";
    }

}