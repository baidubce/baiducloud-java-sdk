package com.baidubce.cfc.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CodeStorage {
    /**
     * 函数代码包的临时下载地址。
     */
    @JsonProperty("Location")
    private String location;

    /**
     * 代码仓库类型，未指定时为空字符串。
     */
    @JsonProperty("RepositoryType")
    private String repositoryType;

    public CodeStorage setLocation(String location) {
        this.location = location;
        return this;
    }

    public String getLocation() {
        return this.location;
    }

    public CodeStorage setRepositoryType(String repositoryType) {
        this.repositoryType = repositoryType;
        return this;
    }

    public String getRepositoryType() {
        return this.repositoryType;
    }

    @Override
    public String toString() {
        return "CodeStorage{" + "location=" + location + "\n" + "repositoryType=" + repositoryType + "\n" + "}";
    }

}