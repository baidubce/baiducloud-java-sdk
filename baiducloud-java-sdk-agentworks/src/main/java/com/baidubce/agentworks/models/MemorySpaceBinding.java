package com.baidubce.agentworks.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class MemorySpaceBinding {
    /**
     * 空间资源 ID（ms- 前缀），不得在同一份 Agent 定义中重复。
     */
    private String memorySpaceId;

    /**
     * 取值 read_write（默认）或 read_only；其他取值返回 400。
     */
    private String accessMode;

    public MemorySpaceBinding setMemorySpaceId(String memorySpaceId) {
        this.memorySpaceId = memorySpaceId;
        return this;
    }

    public String getMemorySpaceId() {
        return this.memorySpaceId;
    }

    public MemorySpaceBinding setAccessMode(String accessMode) {
        this.accessMode = accessMode;
        return this;
    }

    public String getAccessMode() {
        return this.accessMode;
    }

    @Override
    public String toString() {
        return "MemorySpaceBinding{" + "memorySpaceId=" + memorySpaceId + "\n" + "accessMode=" + accessMode + "\n" + "}";
    }

}