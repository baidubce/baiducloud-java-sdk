package com.baidubce.agentworks.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.io.InputStream;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UploadFileRequest extends BaseBceRequest {

    /**
    * 上传的文件。必须是第一个 part，字段名固定为 file，文件名取该 part 的 filename。单文件不超过 100MB。
    */
    @JsonIgnore
    private InputStream agentworksFile;

    public InputStream getAgentworksFile() {
        return agentworksFile;
    }

    public UploadFileRequest setAgentworksFile(InputStream agentworksFile) {
        this.agentworksFile = agentworksFile;
        return this;
    }

}
