package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceResponse;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UploadFileResponse extends BaseBceResponse {

    /**
    * 文件 ID，用于建会话时挂载或作为对话附件。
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
    * user_upload。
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
    * 所属 Agent，上传文件此字段为空。
    */
    private String agentId;

    /**
    * 所属会话，上传文件此字段为空。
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

    public String getFileId() {
        return fileId;
    }

    public UploadFileResponse setFileId(String fileId) {
        this.fileId = fileId;
        return this;
    }

    public String getName() {
        return name;
    }

    public UploadFileResponse setName(String name) {
        this.name = name;
        return this;
    }

    public String getPath() {
        return path;
    }

    public UploadFileResponse setPath(String path) {
        this.path = path;
        return this;
    }

    public String getSource() {
        return source;
    }

    public UploadFileResponse setSource(String source) {
        this.source = source;
        return this;
    }

    public String getMimeType() {
        return mimeType;
    }

    public UploadFileResponse setMimeType(String mimeType) {
        this.mimeType = mimeType;
        return this;
    }

    public Long getSizeBytes() {
        return sizeBytes;
    }

    public UploadFileResponse setSizeBytes(Long sizeBytes) {
        this.sizeBytes = sizeBytes;
        return this;
    }

    public String getAgentId() {
        return agentId;
    }

    public UploadFileResponse setAgentId(String agentId) {
        this.agentId = agentId;
        return this;
    }

    public String getSessionId() {
        return sessionId;
    }

    public UploadFileResponse setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    public String getCreateTime() {
        return createTime;
    }

    public UploadFileResponse setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public UploadFileResponse setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }

    @Override
    public String toString() {
        return "UploadFileResponse{" + "fileId=" + fileId + "\n" + "name=" + name + "\n" + "path=" + path + "\n" + "source=" + source + "\n" + "mimeType=" + mimeType + "\n"
                + "sizeBytes=" + sizeBytes + "\n" + "agentId=" + agentId + "\n" + "sessionId=" + sessionId + "\n" + "createTime=" + createTime + "\n" + "updateTime=" + updateTime
                + "\n" + "}";
    }

}
