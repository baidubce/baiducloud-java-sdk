package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateAgentResponse extends BaseBceResponse {

    /**
    * 平台分配的资源 ID，ag- 前缀。更新时保持不变。
    */
    private String agentId;

    /**
    * Agent 名称。
    */
    private String agentName;

    /**
    * 配置版本号，本次更新后自增。
    */
    private Long version;

    /**
    * 内核类型。
    */
    private String harnessType;

    /**
    * Agent 状态，保持更新前的值。
    */
    private String status;

    public String getAgentId() {
        return agentId;
    }

    public UpdateAgentResponse setAgentId(String agentId) {
        this.agentId = agentId;
        return this;
    }

    public String getAgentName() {
        return agentName;
    }

    public UpdateAgentResponse setAgentName(String agentName) {
        this.agentName = agentName;
        return this;
    }

    public Long getVersion() {
        return version;
    }

    public UpdateAgentResponse setVersion(Long version) {
        this.version = version;
        return this;
    }

    public String getHarnessType() {
        return harnessType;
    }

    public UpdateAgentResponse setHarnessType(String harnessType) {
        this.harnessType = harnessType;
        return this;
    }

    public String getStatus() {
        return status;
    }

    public UpdateAgentResponse setStatus(String status) {
        this.status = status;
        return this;
    }

    @Override
    public String toString() {
        return "UpdateAgentResponse{" + "agentId=" + agentId + "\n" + "agentName=" + agentName + "\n" + "version=" + version + "\n" + "harnessType=" + harnessType + "\n"
                + "status=" + status + "\n" + "}";
    }

}
