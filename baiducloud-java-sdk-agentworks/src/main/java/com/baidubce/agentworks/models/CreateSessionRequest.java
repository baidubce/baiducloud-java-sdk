package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceRequest;
import java.util.List;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateSessionRequest extends BaseBceRequest {

    /**
    * Agent Def 名称。
    */
    private String agentName;

    /**
    * 注入 Harness 运行环境的自定义环境变量，键和值均为字符串，格式如 {"FOO": "bar"}。主要用于给 Agent 的 setupScript 读取。与平台注入的模型凭据键冲突时以平台凭据为准。不落库。
    */
    private Map<String, String> envVars;

    /**
    * 挂载到本会话的上传文件 ID，沙箱内放在 /workspace/inputs/&lt;文件名&gt;。最多 20 个，合计不超过 1GiB，文件须为用户上传且属于调用方。
    */
    private List<String> fileIds;

    public String getAgentName() {
        return agentName;
    }

    public CreateSessionRequest setAgentName(String agentName) {
        this.agentName = agentName;
        return this;
    }

    public Map<String, String> getEnvVars() {
        return envVars;
    }

    public CreateSessionRequest setEnvVars(Map<String, String> envVars) {
        this.envVars = envVars;
        return this;
    }

    public List<String> getFileIds() {
        return fileIds;
    }

    public CreateSessionRequest setFileIds(List<String> fileIds) {
        this.fileIds = fileIds;
        return this;
    }

}
