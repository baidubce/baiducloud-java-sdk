package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CreateAgentResponse extends BaseBceResponse {

    /**
    * 平台分配的资源 ID，ag- 前缀。
    */
    private String agentId;

    /**
    * Agent 名称。
    */
    private String agentName;

    /**
    * 配置版本号，服务端自增。
    */
    private Long version;

    /**
    * 内核类型。
    */
    private String harnessType;

    /**
    * Agent 状态：creating、created、failed、deleting。
    */
    private String status;

    public String getAgentId() {
        return agentId;
    }

    public CreateAgentResponse setAgentId(String agentId) {
        this.agentId = agentId;
        return this;
    }

    public String getAgentName() {
        return agentName;
    }

    public CreateAgentResponse setAgentName(String agentName) {
        this.agentName = agentName;
        return this;
    }

    public Long getVersion() {
        return version;
    }

    public CreateAgentResponse setVersion(Long version) {
        this.version = version;
        return this;
    }

    public String getHarnessType() {
        return harnessType;
    }

    public CreateAgentResponse setHarnessType(String harnessType) {
        this.harnessType = harnessType;
        return this;
    }

    public String getStatus() {
        return status;
    }

    public CreateAgentResponse setStatus(String status) {
        this.status = status;
        return this;
    }

    @Override
    public String toString() {
        return "CreateAgentResponse{" + "agentId=" + agentId + "\n" + "agentName=" + agentName + "\n" + "version=" + version + "\n" + "harnessType=" + harnessType + "\n"
                + "status=" + status + "\n" + "}";
    }

}
