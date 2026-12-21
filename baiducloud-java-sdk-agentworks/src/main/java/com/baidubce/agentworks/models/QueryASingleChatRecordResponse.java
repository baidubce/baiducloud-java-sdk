package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QueryASingleChatRecordResponse extends BaseBceResponse {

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
    * 完整内容。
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
    * tool_call 的结果，或 turn_end 的结果。
    */
    private String status;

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

    public String getMessageId() {
        return messageId;
    }

    public QueryASingleChatRecordResponse setMessageId(String messageId) {
        this.messageId = messageId;
        return this;
    }

    public String getTurnId() {
        return turnId;
    }

    public QueryASingleChatRecordResponse setTurnId(String turnId) {
        this.turnId = turnId;
        return this;
    }

    public String getKind() {
        return kind;
    }

    public QueryASingleChatRecordResponse setKind(String kind) {
        this.kind = kind;
        return this;
    }

    public String getContent() {
        return content;
    }

    public QueryASingleChatRecordResponse setContent(String content) {
        this.content = content;
        return this;
    }

    public String getToolName() {
        return toolName;
    }

    public QueryASingleChatRecordResponse setToolName(String toolName) {
        this.toolName = toolName;
        return this;
    }

    public String getToolCallId() {
        return toolCallId;
    }

    public QueryASingleChatRecordResponse setToolCallId(String toolCallId) {
        this.toolCallId = toolCallId;
        return this;
    }

    public String getToolInput() {
        return toolInput;
    }

    public QueryASingleChatRecordResponse setToolInput(String toolInput) {
        this.toolInput = toolInput;
        return this;
    }

    public String getStatus() {
        return status;
    }

    public QueryASingleChatRecordResponse setStatus(String status) {
        this.status = status;
        return this;
    }

    public Long getContentBytes() {
        return contentBytes;
    }

    public QueryASingleChatRecordResponse setContentBytes(Long contentBytes) {
        this.contentBytes = contentBytes;
        return this;
    }

    public Usage getUsage() {
        return usage;
    }

    public QueryASingleChatRecordResponse setUsage(Usage usage) {
        this.usage = usage;
        return this;
    }

    public String getOccurredAt() {
        return occurredAt;
    }

    public QueryASingleChatRecordResponse setOccurredAt(String occurredAt) {
        this.occurredAt = occurredAt;
        return this;
    }

    @Override
    public String toString() {
        return "QueryASingleChatRecordResponse{" + "messageId=" + messageId + "\n" + "turnId=" + turnId + "\n" + "kind=" + kind + "\n" + "content=" + content + "\n" + "toolName="
                + toolName + "\n" + "toolCallId=" + toolCallId + "\n" + "toolInput=" + toolInput + "\n" + "status=" + status + "\n" + "contentBytes=" + contentBytes + "\n"
                + "usage=" + usage + "\n" + "occurredAt=" + occurredAt + "\n" + "}";
    }

}
