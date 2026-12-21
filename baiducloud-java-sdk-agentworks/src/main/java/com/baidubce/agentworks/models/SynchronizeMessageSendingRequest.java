package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SynchronizeMessageSendingRequest extends BaseBceRequest {

    /**
    * 会话 ID。
    */
    private String sessionId;

    /**
    * 用户输入，不能为空。
    */
    private String text;

    /**
    * 仅用于唤醒时重新注入的环境变量，RUNNING 时忽略。
    */
    private Map<String, String> envVars;

    /**
    * 随本条消息附带的上传文件，发给 Agent 前挂进 /workspace/inputs/。会话内挂载文件合计最多 20 个。
    */
    private List<String> fileIds;

    public String getSessionId() {
        return sessionId;
    }

    public SynchronizeMessageSendingRequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    public String getText() {
        return text;
    }

    public SynchronizeMessageSendingRequest setText(String text) {
        this.text = text;
        return this;
    }

    public Map<String, String> getEnvVars() {
        return envVars;
    }

    public SynchronizeMessageSendingRequest setEnvVars(Map<String, String> envVars) {
        this.envVars = envVars;
        return this;
    }

    public List<String> getFileIds() {
        return fileIds;
    }

    public SynchronizeMessageSendingRequest setFileIds(List<String> fileIds) {
        this.fileIds = fileIds;
        return this;
    }

}
