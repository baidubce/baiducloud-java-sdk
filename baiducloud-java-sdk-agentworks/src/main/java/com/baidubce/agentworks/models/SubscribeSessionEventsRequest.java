package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SubscribeSessionEventsRequest extends BaseBceRequest {

    /**
    * 会话 ID。
    */
    private String sessionId;

    /**
    * 用户输入，驱动一轮对话并流式返回。
    */
    private String text;

    /**
    * 仅用于恢复时重新注入的环境变量，RUNNING 时忽略。
    */
    private Map<String, String> envVars;

    /**
    * 随本轮消息附带的上传文件。
    */
    private List<String> fileIds;

    public String getSessionId() {
        return sessionId;
    }

    public SubscribeSessionEventsRequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    public String getText() {
        return text;
    }

    public SubscribeSessionEventsRequest setText(String text) {
        this.text = text;
        return this;
    }

    public Map<String, String> getEnvVars() {
        return envVars;
    }

    public SubscribeSessionEventsRequest setEnvVars(Map<String, String> envVars) {
        this.envVars = envVars;
        return this;
    }

    public List<String> getFileIds() {
        return fileIds;
    }

    public SubscribeSessionEventsRequest setFileIds(List<String> fileIds) {
        this.fileIds = fileIds;
        return this;
    }

}
