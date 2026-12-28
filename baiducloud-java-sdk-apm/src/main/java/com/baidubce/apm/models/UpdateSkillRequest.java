package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.io.InputStream;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateSkillRequest extends BaseBceRequest {

    /**
    * Skill ID。
    */
    private String id;

    /**
    * 新的 Skill 描述，整体覆盖原描述，不能为空，最多 1000 字节。
    */
    private String description;

    /**
    * Skill 的 ZIP 压缩包。文件分段的名称为 file，filename 必须以 .zip 结尾，扩展名不区分大小写。提交非空的原始文件内容，大小不超过 10 MiB。
    */
    @JsonIgnore
    private InputStream apmFile;

    /** Optional filename for the multipart file part. Defaults to skill.zip for anonymous streams. */
    @JsonIgnore
    private String fileName;

    public String getFileName() {
        return fileName;
    }

    public UpdateSkillRequest setFileName(String fileName) {
        this.fileName = fileName;
        return this;
    }

    public String getId() {
        return id;
    }

    public UpdateSkillRequest setId(String id) {
        this.id = id;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public UpdateSkillRequest setDescription(String description) {
        this.description = description;
        return this;
    }

    public InputStream getApmFile() {
        return apmFile;
    }

    public UpdateSkillRequest setApmFile(InputStream apmFile) {
        this.apmFile = apmFile;
        return this;
    }

}
