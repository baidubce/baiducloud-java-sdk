package com.baidubce.agentworks.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MessageResp {
    /**
     * 记录 ID。
     */
    private String messageId;

    /**
     * 所属轮次 ID，同一轮记录共用。
     */
    private String turnId;

    /**
     * 记录类型：user、text、reasoning、tool_call、turn_end。
     */
    private String kind;

    /**
     * 内容。列表接口中 truncated 为 true 时只是预览。
     */
    private String content;

    /**
     * 工具名，仅 tool_call 返回。
     */
    private String toolName;

    /**
     * 工具调用 ID，仅 tool_call 返回。
     */
    private String toolCallId;

    /**
     * 工具参数 JSON 字符串，仅 tool_call 返回。
     */
    private String toolInput;

    /**
     * tool_call 的结果：completed、error、interrupted；turn_end 的结果：completed、interrupted、record_incomplete。
     */
    private String status;

    /**
     * true 表示内容被截断，完整内容用「查询单条聊天记录」获取。
     */
    private Boolean truncated;

    /**
     * 完整内容的字节数。
     */
    private Long contentBytes;

    /**
     * usage
     */
    private Usage usage;

    /**
     * 发生时间，RFC3339 UTC。
     */
    private String occurredAt;

    public MessageResp setMessageId(String messageId) {
        this.messageId = messageId;
        return this;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public MessageResp setTurnId(String turnId) {
        this.turnId = turnId;
        return this;
    }

    public String getTurnId() {
        return this.turnId;
    }

    public MessageResp setKind(String kind) {
        this.kind = kind;
        return this;
    }

    public String getKind() {
        return this.kind;
    }

    public MessageResp setContent(String content) {
        this.content = content;
        return this;
    }

    public String getContent() {
        return this.content;
    }

    public MessageResp setToolName(String toolName) {
        this.toolName = toolName;
        return this;
    }

    public String getToolName() {
        return this.toolName;
    }

    public MessageResp setToolCallId(String toolCallId) {
        this.toolCallId = toolCallId;
        return this;
    }

    public String getToolCallId() {
        return this.toolCallId;
    }

    public MessageResp setToolInput(String toolInput) {
        this.toolInput = toolInput;
        return this;
    }

    public String getToolInput() {
        return this.toolInput;
    }

    public MessageResp setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getStatus() {
        return this.status;
    }

    public MessageResp setTruncated(Boolean truncated) {
        this.truncated = truncated;
        return this;
    }

    public Boolean getTruncated() {
        return this.truncated;
    }

    public MessageResp setContentBytes(Long contentBytes) {
        this.contentBytes = contentBytes;
        return this;
    }

    public Long getContentBytes() {
        return this.contentBytes;
    }

    public MessageResp setUsage(Usage usage) {
        this.usage = usage;
        return this;
    }

    public Usage getUsage() {
        return this.usage;
    }

    public MessageResp setOccurredAt(String occurredAt) {
        this.occurredAt = occurredAt;
        return this;
    }

    public String getOccurredAt() {
        return this.occurredAt;
    }

    @Override
    public String toString() {
        return "MessageResp{" + "messageId=" + messageId + "\n" + "turnId=" + turnId + "\n" + "kind=" + kind + "\n" + "content=" + content + "\n" + "toolName=" + toolName + "\n"
                + "toolCallId=" + toolCallId + "\n" + "toolInput=" + toolInput + "\n" + "status=" + status + "\n" + "truncated=" + truncated + "\n" + "contentBytes="
                + contentBytes + "\n" + "usage=" + usage + "\n" + "occurredAt=" + occurredAt + "\n" + "}";
    }

}