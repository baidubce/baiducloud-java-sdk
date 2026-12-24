package com.baidubce.aihc.models;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class BOSConfig {
    /**
     * 必填。BOS源路径，格式为bucket/path
     */
    private String sourcePath;

    /**
     * secret
     */
    private SecretRef secret;

    /**
     * 选填。BOSFS版本，v1或v2，与资源池安装的版本一致
     */
    private String version;

    /**
     * 选填。Bucket所在地域
     */
    private String region;

    /**
     * 选填。缓存大小上限，单位MB
     */
    private Integer cacheLimitSize;

    public BOSConfig setSourcePath(String sourcePath) {
        this.sourcePath = sourcePath;
        return this;
    }

    public String getSourcePath() {
        return this.sourcePath;
    }

    public BOSConfig setSecret(SecretRef secret) {
        this.secret = secret;
        return this;
    }

    public SecretRef getSecret() {
        return this.secret;
    }

    public BOSConfig setVersion(String version) {
        this.version = version;
        return this;
    }

    public String getVersion() {
        return this.version;
    }

    public BOSConfig setRegion(String region) {
        this.region = region;
        return this;
    }

    public String getRegion() {
        return this.region;
    }

    public BOSConfig setCacheLimitSize(Integer cacheLimitSize) {
        this.cacheLimitSize = cacheLimitSize;
        return this;
    }

    public Integer getCacheLimitSize() {
        return this.cacheLimitSize;
    }

    @Override
    public String toString() {
        return "BOSConfig{" + "sourcePath=" + sourcePath + "\n" + "secret=" + secret + "\n" + "version=" + version + "\n" + "region=" + region + "\n" + "cacheLimitSize="
                + cacheLimitSize + "\n" + "}";
    }

}