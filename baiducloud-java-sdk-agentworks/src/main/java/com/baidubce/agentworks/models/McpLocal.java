package com.baidubce.agentworks.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class McpLocal {
    /**
     * 启动命令，如 npx、uvx。
     */
    private String command;

    /**
     * 命令参数数组。
     */
    private List<String> args;

    /**
     * 环境变量列表，结构见 KeyValue。值加密存储，只返回脱敏值。
     */
    private List<KeyValue> env;

    public McpLocal setCommand(String command) {
        this.command = command;
        return this;
    }

    public String getCommand() {
        return this.command;
    }

    public McpLocal setArgs(List<String> args) {
        this.args = args;
        return this;
    }

    public List<String> getArgs() {
        return this.args;
    }

    public McpLocal setEnv(List<KeyValue> env) {
        this.env = env;
        return this;
    }

    public List<KeyValue> getEnv() {
        return this.env;
    }

    @Override
    public String toString() {
        return "McpLocal{" + "command=" + command + "\n" + "args=" + args + "\n" + "env=" + env + "\n" + "}";
    }

}