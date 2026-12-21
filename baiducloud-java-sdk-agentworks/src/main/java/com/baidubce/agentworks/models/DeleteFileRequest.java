package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeleteFileRequest extends BaseBceRequest {

    /**
    * 文件 ID。
    */
    private String fileId;

    public String getFileId() {
        return fileId;
    }

    public DeleteFileRequest setFileId(String fileId) {
        this.fileId = fileId;
        return this;
    }

}
