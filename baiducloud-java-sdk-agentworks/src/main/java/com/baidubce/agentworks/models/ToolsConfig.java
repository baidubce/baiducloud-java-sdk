package com.baidubce.agentworks.models;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ToolsConfig {
    /**
     * 放行的抽象工具名，取值见下方「抽象工具」。未识别取值返回 400 InvalidArgument。
     */
    private List<String> builtin;

    /**
     * 强制拒绝的工具名，优先级高于 builtin，取值同 builtin。同一工具同时出现在 builtin 与 deny 中返回 400。
     */
    private List<String> deny;

    /**
     * 
     */
    private Map<String, String> bash;

    public ToolsConfig setBuiltin(List<String> builtin) {
        this.builtin = builtin;
        return this;
    }

    public List<String> getBuiltin() {
        return this.builtin;
    }

    public ToolsConfig setDeny(List<String> deny) {
        this.deny = deny;
        return this;
    }

    public List<String> getDeny() {
        return this.deny;
    }

    public ToolsConfig setBash(Map<String, String> bash) {
        this.bash = bash;
        return this;
    }

    public Map<String, String> getBash() {
        return this.bash;
    }

    @Override
    public String toString() {
        return "ToolsConfig{" + "builtin=" + builtin + "\n" + "deny=" + deny + "\n" + "bash=" + bash + "\n" + "}";
    }

}