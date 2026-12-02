package com.baidubce.bls.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class LogRecordInfo {
    /**
     * 日志行 ID，格式为 `@timestamp-@shard_id-@id`；仅当日志集支持日志修改（`enableModify`）时返回
     */
    @JsonProperty("@rowId")
    private String atRowId;

    /**
     * 日志时间（毫秒时间戳）
     */
    private Long timestamp;

    /**
     * 日志流名称
     */
    private String stream;

    /**
     * 标签列表
     */
    private List<Tag> tags;

    /**
     * 日志在分片内的偏移量
     */
    private Long offset;

    /**
     * 日志原文
     */
    private String message;

    public LogRecordInfo setAtRowId(String atRowId) {
        this.atRowId = atRowId;
        return this;
    }

    public String getAtRowId() {
        return this.atRowId;
    }

    public LogRecordInfo setTimestamp(Long timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public Long getTimestamp() {
        return this.timestamp;
    }

    public LogRecordInfo setStream(String stream) {
        this.stream = stream;
        return this;
    }

    public String getStream() {
        return this.stream;
    }

    public LogRecordInfo setTags(List<Tag> tags) {
        this.tags = tags;
        return this;
    }

    public List<Tag> getTags() {
        return this.tags;
    }

    public LogRecordInfo setOffset(Long offset) {
        this.offset = offset;
        return this;
    }

    public Long getOffset() {
        return this.offset;
    }

    public LogRecordInfo setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getMessage() {
        return this.message;
    }

    @Override
    public String toString() {
        return "LogRecordInfo{" + "atRowId=" + atRowId + "\n" + "timestamp=" + timestamp + "\n" + "stream=" + stream + "\n" + "tags=" + tags + "\n" + "offset=" + offset + "\n"
                + "message=" + message + "\n" + "}";
    }

}