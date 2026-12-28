package com.baidubce.apm.models;

import com.baidubce.common.BaseBceRequest;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateSkillRequest extends BaseBceRequest {

    /**
    * Skill ID。
    */
    private String id;

    /**
    * Skill 描述，最多 1000 字节，更新时整体覆盖。
    */
    private String description;

    /**
    * Skill 压缩包，上传 ZIP 二进制文件，最大 10 MB，文件扩展名不区分大小写。此字段为文件二进制内容。
    */
    @JsonProperty("file")
    private String apmFile;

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

    public String getApmFile() {
        return apmFile;
    }

    public UpdateSkillRequest setApmFile(String apmFile) {
        this.apmFile = apmFile;
        return this;
    }

}
