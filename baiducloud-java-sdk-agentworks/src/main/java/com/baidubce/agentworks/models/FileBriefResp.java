package com.baidubce.agentworks.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class FileBriefResp {
    /**
     * 文件 ID。
     */
    private String fileId;

    /**
     * 文件名。
     */
    private String name;

    /**
     * Agent 产物在沙箱内的路径。上传文件此字段为空。
     */
    private String path;

    /**
     * agent_output 或 user_upload。
     */
    private String source;

    /**
     * MIME 类型。
     */
    private String mimeType;

    /**
     * 文件大小。
     */
    private Long sizeBytes;

    /**
     * 所属 Agent。上传文件此字段为空。
     */
    private String agentId;

    /**
     * 所属会话。上传文件此字段为空。
     */
    private String sessionId;

    /**
     * 创建时间，RFC3339 UTC。
     */
    private String createTime;

    /**
     * 更新时间，RFC3339 UTC。
     */
    private String updateTime;

    public FileBriefResp setFileId(String fileId) {
        this.fileId = fileId;
        return this;
    }

    public String getFileId() {
        return this.fileId;
    }

    public FileBriefResp setName(String name) {
        this.name = name;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public FileBriefResp setPath(String path) {
        this.path = path;
        return this;
    }

    public String getPath() {
        return this.path;
    }

    public FileBriefResp setSource(String source) {
        this.source = source;
        return this;
    }

    public String getSource() {
        return this.source;
    }

    public FileBriefResp setMimeType(String mimeType) {
        this.mimeType = mimeType;
        return this;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public FileBriefResp setSizeBytes(Long sizeBytes) {
        this.sizeBytes = sizeBytes;
        return this;
    }

    public Long getSizeBytes() {
        return this.sizeBytes;
    }

    public FileBriefResp setAgentId(String agentId) {
        this.agentId = agentId;
        return this;
    }

    public String getAgentId() {
        return this.agentId;
    }

    public FileBriefResp setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public FileBriefResp setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public FileBriefResp setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }

    public String getUpdateTime() {
        return this.updateTime;
    }

    @Override
    public String toString() {
        return "FileBriefResp{" + "fileId=" + fileId + "\n" + "name=" + name + "\n" + "path=" + path + "\n" + "source=" + source + "\n" + "mimeType=" + mimeType + "\n"
                + "sizeBytes=" + sizeBytes + "\n" + "agentId=" + agentId + "\n" + "sessionId=" + sessionId + "\n" + "createTime=" + createTime + "\n" + "updateTime=" + updateTime
                + "\n" + "}";
    }

}