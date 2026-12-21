package com.baidubce.agentworks.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class McpLocalResp {
    /**
     * 启动命令。
     */
    private String command;

    /**
     * 命令参数数组。
     */
    private List<String> args;

    /**
     * 环境变量列表，结构见 McpKVResp。
     */
    private List<McpKVResp> env;

    public McpLocalResp setCommand(String command) {
        this.command = command;
        return this;
    }

    public String getCommand() {
        return this.command;
    }

    public McpLocalResp setArgs(List<String> args) {
        this.args = args;
        return this;
    }

    public List<String> getArgs() {
        return this.args;
    }

    public McpLocalResp setEnv(List<McpKVResp> env) {
        this.env = env;
        return this;
    }

    public List<McpKVResp> getEnv() {
        return this.env;
    }

    @Override
    public String toString() {
        return "McpLocalResp{" + "command=" + command + "\n" + "args=" + args + "\n" + "env=" + env + "\n" + "}";
    }

}