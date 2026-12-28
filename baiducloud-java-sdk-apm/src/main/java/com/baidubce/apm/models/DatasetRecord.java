package com.baidubce.apm.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DatasetRecord {
    /**
     * 数据集记录 ID。
     */
    private String id;

    /**
     * 样本输入，支持字符串或 JSON 对象。
     */
    private Object input;

    /**
     * 期望输出，支持字符串或 JSON 对象。
     */
    private Object expectedOutput;

    /**
     * 自定义 JSON 对象，键为元数据字段名，值可为字符串、数字或布尔值。
     */
    private Object metadata;

    /**
     * 记录创建时间，UTC 时间。
     */
    private String timestamp;

    public DatasetRecord setId(String id) {
        this.id = id;
        return this;
    }

    public String getId() {
        return this.id;
    }

    public DatasetRecord setInput(Object input) {
        this.input = input;
        return this;
    }

    public Object getInput() {
        return this.input;
    }

    public DatasetRecord setExpectedOutput(Object expectedOutput) {
        this.expectedOutput = expectedOutput;
        return this;
    }

    public Object getExpectedOutput() {
        return this.expectedOutput;
    }

    public DatasetRecord setMetadata(Object metadata) {
        this.metadata = metadata;
        return this;
    }

    public Object getMetadata() {
        return this.metadata;
    }

    public DatasetRecord setTimestamp(String timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public String getTimestamp() {
        return this.timestamp;
    }

    @Override
    public String toString() {
        return "DatasetRecord{" + "id=" + id + "\n" + "input=" + input + "\n" + "expectedOutput=" + expectedOutput + "\n" + "metadata=" + metadata + "\n" + "timestamp="
                + timestamp + "\n" + "}";
    }

}