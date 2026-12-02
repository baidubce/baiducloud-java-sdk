package com.baidubce.bls.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DebugOutput {
    /**
     * 输入的样例日志原文
     */
    private String input;

    /**
     * 加工后的日志，JSON 对象字符串。日志被丢弃或执行出错时为空串
     */
    private String output;

    /**
     * 该条日志是否被丢弃，例如命中 `e_drop` 或 `e_output` 时为 true
     */
    private Boolean dropped;

    /**
     * 该条日志的错误。输入不是合法 JSON 时为 `invalid JSON input: {原因}`，执行失败时为 `dsl execution error: {原因}`；正常时为空串
     */
    private String error;

    public DebugOutput setInput(String input) {
        this.input = input;
        return this;
    }

    public String getInput() {
        return this.input;
    }

    public DebugOutput setOutput(String output) {
        this.output = output;
        return this;
    }

    public String getOutput() {
        return this.output;
    }

    public DebugOutput setDropped(Boolean dropped) {
        this.dropped = dropped;
        return this;
    }

    public Boolean getDropped() {
        return this.dropped;
    }

    public DebugOutput setError(String error) {
        this.error = error;
        return this;
    }

    public String getError() {
        return this.error;
    }

    @Override
    public String toString() {
        return "DebugOutput{" + "input=" + input + "\n" + "output=" + output + "\n" + "dropped=" + dropped + "\n" + "error=" + error + "\n" + "}";
    }

}