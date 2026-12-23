package com.baidubce.kms.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/** 通用凭据的版本信息。 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GenericSecretInfo {

    /**
     * 通用凭据版本。
     */
    @JsonProperty("version")
    private String version;

    /**
     * {@code Current}（当前）、{@code Previous}（上一版本）或 {@code -}（其他）。
     */
    @JsonProperty("status")
    private String status;

    /**
     * 该版本的创建时间。
     */
    @JsonProperty("createTime")
    private String createTime;

    public String getVersion() {
        return version;
    }

    public GenericSecretInfo setVersion(String version) {
        this.version = version;
        return this;
    }

    public String getStatus() {
        return status;
    }

    public GenericSecretInfo setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getCreateTime() {
        return createTime;
    }

    public GenericSecretInfo setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
}
