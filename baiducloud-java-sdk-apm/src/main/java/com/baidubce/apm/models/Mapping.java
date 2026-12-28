package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class Mapping {
    /**
     * 输入映射，至少指定一个源字段。
     */
    private List<String> input;

    /**
     * 期望输出所用的源字段列表。
     */
    private List<String> expectedOutput;

    /**
     * 写入元数据的源字段列表。
     */
    private List<String> metadata;

    public Mapping setInput(List<String> input) {
        this.input = input;
        return this;
    }

    public List<String> getInput() {
        return this.input;
    }

    public Mapping setExpectedOutput(List<String> expectedOutput) {
        this.expectedOutput = expectedOutput;
        return this;
    }

    public List<String> getExpectedOutput() {
        return this.expectedOutput;
    }

    public Mapping setMetadata(List<String> metadata) {
        this.metadata = metadata;
        return this;
    }

    public List<String> getMetadata() {
        return this.metadata;
    }

    @Override
    public String toString() {
        return "Mapping{" + "input=" + input + "\n" + "expectedOutput=" + expectedOutput + "\n" + "metadata=" + metadata + "\n" + "}";
    }

}