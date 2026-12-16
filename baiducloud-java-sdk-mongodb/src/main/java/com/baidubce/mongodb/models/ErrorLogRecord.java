package com.baidubce.mongodb.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorLogRecord {
    /**
     * 日志发生时间，ISO 8601 格式。
     */
    private String operationTime;

    /**
     * 错误日志分类（如 NETWORK、STORAGE 等）。
     */
    private String category;

    /**
     * 错误日志内容。
     */
    private String content;

    /**
     * 连接信息（如客户端 IP:Port）。
     */
    private String connInfo;

    public ErrorLogRecord setOperationTime(String operationTime) {
        this.operationTime = operationTime;
        return this;
    }

    public String getOperationTime() {
        return this.operationTime;
    }

    public ErrorLogRecord setCategory(String category) {
        this.category = category;
        return this;
    }

    public String getCategory() {
        return this.category;
    }

    public ErrorLogRecord setContent(String content) {
        this.content = content;
        return this;
    }

    public String getContent() {
        return this.content;
    }

    public ErrorLogRecord setConnInfo(String connInfo) {
        this.connInfo = connInfo;
        return this;
    }

    public String getConnInfo() {
        return this.connInfo;
    }

    @Override
    public String toString() {
        return "ErrorLogRecord{" + "operationTime=" + operationTime + "\n" + "category=" + category + "\n" + "content=" + content + "\n" + "connInfo=" + connInfo + "\n" + "}";
    }

}