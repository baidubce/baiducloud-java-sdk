package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.io.InputStream;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UploadFileRequest extends BaseBceRequest {

    /**
    * 上传的文件。必须是第一个 part，字段名固定为 file，文件名取该 part 的 filename。单文件不超过 100MB。
    */
    @JsonIgnore
    private InputStream agentworksFile;

    /**
    * 上传后的文件名（multipart part 的 filename），缺省为 "file"。
    */
    @JsonIgnore
    private String fileName;

    /**
    * multipart part 的 Content-Type，缺省按文件名推断。
    */
    @JsonIgnore
    private String contentType;

    public InputStream getAgentworksFile() {
        return agentworksFile;
    }

    public UploadFileRequest setAgentworksFile(InputStream agentworksFile) {
        this.agentworksFile = agentworksFile;
        return this;
    }

    public String getFileName() {
        return fileName;
    }

    public UploadFileRequest setFileName(String fileName) {
        this.fileName = fileName;
        return this;
    }

    public String getContentType() {
        return contentType;
    }

    public UploadFileRequest setContentType(String contentType) {
        this.contentType = contentType;
        return this;
    }

}
