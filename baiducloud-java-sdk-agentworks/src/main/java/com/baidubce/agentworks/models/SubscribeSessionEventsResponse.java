package com.baidubce.agentworks.models;

import com.baidubce.model.AbstractBceStreamResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SubscribeSessionEventsResponse extends AbstractBceStreamResponse {

    /**
    * 本轮响应 ID，形如 chatcmpl-&lt;hex&gt;，一轮内固定。
    */
    private String id;

    /**
    * 恒为 chat.completion.chunk。
    */
    @JsonProperty("object")
    private String agentworksObject;

    /**
    * Unix 秒级时间戳，一轮内固定。
    */
    private Long created;

    /**
    * 模型名，前几帧可能为空，以最后见到的非空值为准。
    */
    private String model;

    /**
    * 恒为 1 个元素。
    */
    private List<Object> choices;

    /**
    * 恒为 0。
    */
    @JsonProperty("choices[].index")
    private Integer choicesIndex;

    /**
    * 本帧增量，末帧为 { }。
    */
    @JsonProperty("choices[].delta")
    private Object choicesDelta;

    /**
    * 仅首帧出现，值为 assistant。
    */
    @JsonProperty("choices[].delta.role")
    private String choicesDeltaRole;

    /**
    * 思考过程的增量片段，仅思考型模型有。
    */
    @JsonProperty("choices[].delta.reasoning_content")
    private String choicesDeltaReasoningContent;

    /**
    * 最终回答的增量片段。
    */
    @JsonProperty("choices[].delta.content")
    private String choicesDeltaContent;

    /**
    * 中间帧为 null，正常末帧为 stop。
    */
    @JsonProperty("choices[].finish_reason")
    private String choicesFinishReason;

    /**
    * usage
    */
    private Usage usage;

    public String getId() {
        return id;
    }

    public SubscribeSessionEventsResponse setId(String id) {
        this.id = id;
        return this;
    }

    public String getAgentworksObject() {
        return agentworksObject;
    }

    public SubscribeSessionEventsResponse setAgentworksObject(String agentworksObject) {
        this.agentworksObject = agentworksObject;
        return this;
    }

    public Long getCreated() {
        return created;
    }

    public SubscribeSessionEventsResponse setCreated(Long created) {
        this.created = created;
        return this;
    }

    public String getModel() {
        return model;
    }

    public SubscribeSessionEventsResponse setModel(String model) {
        this.model = model;
        return this;
    }

    public List<Object> getChoices() {
        return choices;
    }

    public SubscribeSessionEventsResponse setChoices(List<Object> choices) {
        this.choices = choices;
        return this;
    }

    public Integer getChoicesIndex() {
        return choicesIndex;
    }

    public SubscribeSessionEventsResponse setChoicesIndex(Integer choicesIndex) {
        this.choicesIndex = choicesIndex;
        return this;
    }

    public Object getChoicesDelta() {
        return choicesDelta;
    }

    public SubscribeSessionEventsResponse setChoicesDelta(Object choicesDelta) {
        this.choicesDelta = choicesDelta;
        return this;
    }

    public String getChoicesDeltaRole() {
        return choicesDeltaRole;
    }

    public SubscribeSessionEventsResponse setChoicesDeltaRole(String choicesDeltaRole) {
        this.choicesDeltaRole = choicesDeltaRole;
        return this;
    }

    public String getChoicesDeltaReasoningContent() {
        return choicesDeltaReasoningContent;
    }

    public SubscribeSessionEventsResponse setChoicesDeltaReasoningContent(String choicesDeltaReasoningContent) {
        this.choicesDeltaReasoningContent = choicesDeltaReasoningContent;
        return this;
    }

    public String getChoicesDeltaContent() {
        return choicesDeltaContent;
    }

    public SubscribeSessionEventsResponse setChoicesDeltaContent(String choicesDeltaContent) {
        this.choicesDeltaContent = choicesDeltaContent;
        return this;
    }

    public String getChoicesFinishReason() {
        return choicesFinishReason;
    }

    public SubscribeSessionEventsResponse setChoicesFinishReason(String choicesFinishReason) {
        this.choicesFinishReason = choicesFinishReason;
        return this;
    }

    public Usage getUsage() {
        return usage;
    }

    public SubscribeSessionEventsResponse setUsage(Usage usage) {
        this.usage = usage;
        return this;
    }

    @Override
    public String toString() {
        return "SubscribeSessionEventsResponse{" + "id=" + id + "\n" + "agentworksObject=" + agentworksObject + "\n" + "created=" + created + "\n" + "model=" + model + "\n"
                + "choices=" + choices + "\n" + "choicesIndex=" + choicesIndex + "\n" + "choicesDelta=" + choicesDelta + "\n" + "choicesDeltaRole=" + choicesDeltaRole + "\n"
                + "choicesDeltaReasoningContent=" + choicesDeltaReasoningContent + "\n" + "choicesDeltaContent=" + choicesDeltaContent + "\n" + "choicesFinishReason="
                + choicesFinishReason + "\n" + "usage=" + usage + "\n" + "}";
    }

}
