package com.baidubce.aihc.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExecAction {
    /**
     * 必填。在容器中执行指定命令，如果执行成功后退出码为0则健康检查成功
     */
    private List<String> command;

    public ExecAction setCommand(List<String> command) {
        this.command = command;
        return this;
    }

    public List<String> getCommand() {
        return this.command;
    }

    @Override
    public String toString() {
        return "ExecAction{" + "command=" + command + "\n" + "}";
    }

}